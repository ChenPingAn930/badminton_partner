package com.badminton.service.notification.service.impl;

import com.badminton.common.core.dto.UserDTO;
import com.badminton.common.core.feign.WebSocketFeignClient;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.badminton.common.core.exception.BusinessException;
import com.badminton.common.core.result.PageResult;
import com.badminton.common.security.util.UserQueryUtil;
import com.badminton.common.core.feign.UserFeignClient;
import com.badminton.service.notification.domain.dto.NotificationQueryDTO;
import com.badminton.service.notification.domain.vo.NotificationVO;
import com.badminton.service.notification.domain.vo.UnreadCountVO;
import com.badminton.service.notification.entity.Message;
import com.badminton.service.notification.mapper.MessageMapper;
import com.badminton.service.notification.service.GameNotificationService;
import com.badminton.common.core.domain.dto.UserOnlineStatusDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 通知服务实现类
 */
@Slf4j
@Service
public class GameNotificationServiceImpl implements GameNotificationService {
    
    @Autowired
    private MessageMapper messageMapper;
    
    @Autowired
    private UserQueryUtil userQueryUtil;
    
    @Autowired
    private UserFeignClient userFeignClient;
    
    @Autowired
    private WebSocketFeignClient webSocketFeignClient;
    /**
     * 获取消息列表
     */
    @Override
    public PageResult<NotificationVO> list(String token, NotificationQueryDTO queryDTO) {
        log.info("开始查询消息列表，查询条件：{}", queryDTO);
        
        // ✅ 从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        log.info("当前登录用户：userId={}, nickname={}", user.getId(), user.getNickname());
        
        // 2. 设置默认分页参数
        int pageNum = queryDTO.getPageNum() != null ? queryDTO.getPageNum() : 1;
        int pageSize = queryDTO.getPageSize() != null ? queryDTO.getPageSize() : 10;
        
        // 3. 创建分页对象
        Page<Message> page = new Page<>(pageNum, pageSize);
        
        // 4. 构建动态查询条件
        LambdaQueryWrapper<Message> wrapper = new LambdaQueryWrapper<>();
        
        // 4.1 用户 ID 条件：只查询当前用户的消息
        wrapper.eq(Message::getUserId, user.getId());
        log.info("添加用户 ID 条件：userId = {}", user.getId());
        
        // 4.2 消息类型条件：如果指定了类型，则按类型筛选
        if (queryDTO.getType() != null) {
            wrapper.eq(Message::getType, queryDTO.getType());
            log.info("添加消息类型条件：type = {}", queryDTO.getType());
        }
        
        // 4.3 是否已读条件：如果指定了已读状态，则按状态筛选
        if (queryDTO.getIsRead() != null) {
            wrapper.eq(Message::getIsRead, queryDTO.getIsRead());
            log.info("添加已读状态条件：isRead = {}", queryDTO.getIsRead());
        }
        
        // 5. 设置排序：按创建时间倒序，最新的消息在前面
        wrapper.orderByDesc(Message::getCreatedAt);
        
        // 6. 执行分页查询
        Page<Message> resultPage = messageMapper.selectPage(page, wrapper);
        log.info("查询到的记录数：{}", resultPage.getRecords().size());
        
        // 7. 转换为 VO 列表
        List<NotificationVO> voList = resultPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        
        // 8. 构建分页结果返回
        return PageResult.build(
                voList,
                resultPage.getTotal(),
                (int) resultPage.getCurrent(),
                (int) resultPage.getSize()
        );
    }
    
    /**
     * 将 Message 转换为 NotificationVO
     */
    private NotificationVO convertToVO(Message message) {
        NotificationVO vo = new NotificationVO();
        BeanUtils.copyProperties(message, vo);
        return vo;
    }

    // ===== 2. 完整的通用推送方法（修复参数+补全逻辑）=====
    /**
     * 通用推送方法（新手友好版）
     * @param userId 接收消息的用户ID
     * @param type 消息类型（1=系统通知 2=约球通知 3互动通知）
     * @param title 消息标题
     * @param content 消息内容
     * @param relatedId 关联业务ID（如约球ID）
     * @param relatedType 关联业务类型（如game_cancel）
     */
    @Cacheable(cacheNames = "notificationCache", key = "#userId")
    public void pushNotification(Long userId, Integer type, String title, String content, Long relatedId, String relatedType) {
        // 步骤 1：校验参数（新手必加，避免空指针）
        if (userId == null || type == null || title == null || content == null) {
            log.warn("推送参数不全！userId={}, title={}", userId, title);
            return;
        }

        // 步骤 2：写入消息表（离线用户后续拉取）
        Message message = new Message();
        message.setUserId(userId);
        message.setType(type);
        message.setTitle(title);
        message.setContent(content);
        message.setRelatedId(relatedId);
        message.setRelatedType(relatedType);
        message.setIsRead(0); // 0=未读
        try {
            messageMapper.insert(message); // 调用 Mapper 插入消息
            log.info("用户{}的消息已写入数据库：{}", userId, title);
        } catch (Exception e) {
            // 新手容错：打印错误，不中断程序
            log.error("写入消息表失败！用户ID={}，原因：{}", userId, e.getMessage(), e);
            return;
        }

        // 步骤 3：查询用户在线状态（通过 Feign 远程调用）
        UserOnlineStatusDTO statusDTO = null;
        try {
            statusDTO = userFeignClient.getOnlineStatus(userId);
        } catch (Exception e) {
            log.error("查询用户{}在线状态失败（可能是user服务未启动）：{}", userId, e.getMessage());
            // 查询失败不影响消息入库，直接返回
            return;
        }

        // 步骤 4：在线则推 WS，离线则跳过（消息已存库）
        if (statusDTO != null && statusDTO.getOnlineStatus() != null && statusDTO.getOnlineStatus() == 1) {
            try {
                webSocketFeignClient.sendMessageToUser(userId, content);
                log.info("用户{}在线，已推送实时消息：{}", userId, content);
            } catch (Exception e) {
                log.error("WebSocket推送失败：userId={}, 原因：{}", userId, e.getMessage());
                // WebSocket推送失败不影响主流程
            }
        } else {
            log.info("用户{}离线或状态未知，消息已存库（上线后拉取）", userId);
        }
    }
    
    /**
     * 获取未读消息数量
     */
    @Override
    public UnreadCountVO getUnreadCount(String token) {
        // ✅ 从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        log.info("查询未读消息数量，userId={}", user.getId());
        
        // 2. 构建查询条件：查询当前用户的未读消息
        LambdaQueryWrapper<Message> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Message::getUserId, user.getId())
               .eq(Message::getIsRead, 0); // 0=未读
        
        // 3. 统计未读消息数量
        long unreadCount = messageMapper.selectCount(wrapper);
        log.info("用户{}的未读消息数量：{}", user.getId(), unreadCount);
        
        // 4. 构建返回结果
        UnreadCountVO result = new UnreadCountVO();
        result.setUnreadCount(unreadCount);
        return result;
    }
    
    /**
     * 标记消息为已读
     *
     * @return
     */
    @Override
    public Integer markAsRead(String token, Long messageId) {
        // ✅ 从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        log.info("标记消息为已读，userId={}, messageId={}", user.getId(), messageId);
        
        // 2. 校验消息是否存在且属于当前用户
        Message message = messageMapper.selectById(messageId);
        if (message == null) {
            log.warn("消息不存在，messageId={}", messageId);
            throw new BusinessException("消息不存在");
        }
        
        if (!message.getUserId().equals(user.getId())) {
            log.warn("消息不属于当前用户，userId={}, messageId={}", user.getId(), messageId);
            throw new BusinessException("无权操作此消息");
        }
        
        // 3. 如果已经是已读，直接返回
        if (message.getIsRead() == 1) {
            log.info("消息已是已读状态，messageId={}", messageId);
            return null;
        }
        
        // 4. 更新消息为已读状态
        message.setIsRead(1); // 1=已读
        int updated = messageMapper.updateById(message);
        log.info("标记消息已读，userId={}, messageId={}, affectedRows={}", user.getId(), messageId, updated);
        
        if (updated == 0) {
            log.error("更新消息状态失败，messageId={}", messageId);
            throw new BusinessException("更新失败");
        }
        return updated;
    }
    
    /**
     * 标记所有消息为已读
     *
     * @return
     */
    @Override
    public Integer markAllAsRead(String token) {
        // ✅ 从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        log.info("标记所有消息为已读，userId={}", user.getId());
        
        // 2. 构建更新条件：更新当前用户的所有未读消息
        LambdaUpdateWrapper<Message> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Message::getUserId, user.getId())
                    .eq(Message::getIsRead, 0)  // 只更新未读的消息
                    .set(Message::getIsRead, 1); // 设置为已读
        
        // 3. 执行批量更新，这里不需要填写实体，因为更新的字段已经指定了
        int updated = messageMapper.update(null, updateWrapper);
        log.info("标记所有消息已读，userId={}, 影响行数={}", user.getId(), updated);
        return updated;
    }
    
    /**
     * 删除消息
     *
     * @return
     */
    @Override
    public Integer deleteMessage(String token, Long messageId) {
        // ✅ 从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        log.info("删除消息，userId={}, messageId={}", user.getId(), messageId);
        
        // 2. 校验消息是否存在且属于当前用户
        Message message = messageMapper.selectById(messageId);
        if (message == null) {
            log.warn("消息不存在，messageId={}", messageId);
            throw new BusinessException("消息不存在");
        }
        
        if (!message.getUserId().equals(user.getId())) {
            log.warn("消息不属于当前用户，userId={}, messageId={}", user.getId(), messageId);
            throw new BusinessException("无权操作此消息");
        }
        
        // 3. 执行删除
        int deleted = messageMapper.deleteById(messageId);
        log.info("删除消息成功，userId={}, messageId={}, affectedRows={}", user.getId(), messageId, deleted);
        
        if (deleted == 0) {
            log.error("删除消息失败，messageId={}", messageId);
            throw new BusinessException("删除失败");
        }
        return deleted;
    }
}
