package com.badminton.service.game.service.impl;

import com.badminton.common.core.domain.dto.QueryDTO;
import com.badminton.common.core.domain.vo.UserSimpleVO;
import com.badminton.common.core.result.PageResult;
import com.badminton.common.security.jwt.JwtUtil;
import com.badminton.service.game.domain.dto.PublishCommentDTO;
import com.badminton.service.game.domain.vo.GameCommentVo;
import com.badminton.service.game.entity.GameComment;
import com.badminton.service.game.entity.GameInvite;
import com.badminton.service.game.mapper.GameCommentMapper;
import com.badminton.service.game.mapper.GameMapper;
import com.badminton.service.game.service.GameCommentService;
import com.badminton.common.security.jwt.JwtUtil;
import com.badminton.service.notification.service.GameNotificationService;
import com.badminton.service.notification.service.impl.GameNotificationServiceimpl;
import com.badminton.common.database.entity.User;
import com.badminton.common.database.mapper.UserMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
@Slf4j
@Service
public class GameCommentServiceimpl implements GameCommentService {
    @Autowired
    private GameCommentMapper gameCommentMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private GameMapper gameMapper;
    @Autowired
    private GameNotificationServiceimpl gameNotificationServiceimpl;
    /**
     * 获取评论列表
     *
     * @param inviteId 约球 ID
     * @param queryDTO 查询条件
     * @return 评论列表
     */
    public PageResult<GameCommentVo> list(Long inviteId, QueryDTO queryDTO) {
        log.info("开始查询评论列表，约球 ID：{}，查询条件：{}", inviteId, queryDTO);
        // 1. 设置默认分页参数
        int pageNum = queryDTO.getPageNum() != null ? queryDTO.getPageNum() : 1;
        int pageSize = queryDTO.getPageSize() != null ? queryDTO.getPageSize() : 10;
        // 2. 创建分页对象
        Page<GameComment> page = new Page<>(pageNum, pageSize);
        // 3. 构建查询条件：根据 inviteId 过滤
        LambdaQueryWrapper<GameComment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(GameComment::getInviteId, inviteId);
        // 4. 设置排序：按创建时间倒序，最新的在前面
        wrapper.orderByDesc(GameComment::getCreatedAt);
        // 5. 执行分页查询
        Page<GameComment> resultPage = gameCommentMapper.selectPage(page, wrapper);
        log.info("评论列表查询完成，总记录数：{}, 当前页：{}, 每页大小：{}",
        resultPage.getTotal(), resultPage.getCurrent(), resultPage.getSize());
        // 6. 转换为 VO 列表：遍历评论，获取每个评论的用户信息
        List<GameCommentVo> voList = new ArrayList<>();
        for (GameComment comment : resultPage.getRecords()) {
            GameCommentVo vo = new GameCommentVo();
            // 使用 BeanUtils 复制属性
            BeanUtils.copyProperties(comment, vo);
            // 根据 user_id 查询用户信息并封装
            User user = userMapper.selectById(comment.getUserId());
            if (user != null) {
                UserSimpleVO userSimpleVO = new UserSimpleVO();
                BeanUtils.copyProperties(user, userSimpleVO);
                vo.setUser(userSimpleVO);
            }
            // 如果有回复的用户 ID，也查询其信息
            if (comment.getReplyToUserId() != null) {
                User replyToUser = userMapper.selectById(comment.getReplyToUserId());
                if (replyToUser != null) {
                    UserSimpleVO replyToUserVO = new UserSimpleVO();
                    BeanUtils.copyProperties(replyToUser, replyToUserVO);
                    vo.setReplyToUser(replyToUserVO);
                }
            }
            // 初始化点赞相关字段（暂时为默认值）
            vo.setIsLiked(false);
            vo.setLikeCount(0);
            voList.add(vo);
        }
        // 7. 构建分页结果返回
        return PageResult.build(voList, resultPage.getTotal(),
                (int) resultPage.getCurrent(),
                (int) resultPage.getSize()
        );
    }

    /**
     * 发表评论
     *
     * @param publishCommentDTO 发表评论的参数
     * @param token
     * @return 评论 ID
     */
    @Transactional(rollbackFor = Exception.class)
    public Integer publish(PublishCommentDTO publishCommentDTO, String token) {
        log.info("开始发表评论，参数：{}", publishCommentDTO);
        //1. 校验必填参数是否为空
        if (publishCommentDTO.getInviteId() == null || publishCommentDTO.getContent() == null) {
            throw new RuntimeException("参数错误");
        }
        //1.1 如果没有父级评论，则设置父级评论 ID为 0
        //2. 获取用户唯一标识
        String userkey = jwtUtil.getUserKeyFromToken(token);
        if (StringUtils.isBlank(userkey)) {
            throw new RuntimeException("用户未登录");
        }
        //2.1 获取用户 ID，使用用户唯一标识查询用户
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>().eq(User::getUserKey, userkey));
        if (user == null) {
            log.info("用户不存在，用户唯一标识：{}", userkey);
            throw new RuntimeException("用户不存在");
        }
        //3. 构建评论对象
        GameComment comment = new GameComment();
        BeanUtils.copyProperties(publishCommentDTO, comment);
        comment.setUserId(user.getId());
//        comment.setCreatedAt(new Date());
//        comment.setUpdatedAt(new Date());
        //4. 保存评论，以事务的形式，并且使用行锁
        try {
            // 第一步：锁定约球记录（悲观锁）
            gameCommentMapper.lockInviteById(publishCommentDTO.getInviteId());
            
            // 第二步：插入评论记录
            gameCommentMapper.insertComment(comment);
        } catch (Exception e) {
            log.error("评论保存失败，异常信息：{}", e.getMessage(), e);
            throw new RuntimeException("评论保存失败：" + e.getMessage());
        }
        
        // 检查评论 ID 是否成功生成
        if (comment.getId() == null) {
            log.error("评论保存失败，评论 ID 未生成");
            throw new RuntimeException("评论保存失败");
        }
        //推送评论
        //1.获取约球信息,拿到评论者的id
        GameInvite invite = gameMapper.selectById(publishCommentDTO.getInviteId());
        //3.推送消息通知
        gameNotificationServiceimpl.pushNotification(invite.getPublisherId(), 3, "收到一条评论", publishCommentDTO.getContent(), comment.getId(), "COMMENT");
        log.info("评论保存成功，评论 ID：{}", comment.getId());
        //5. 返回是否保存成功（返回评论 ID）
        return comment.getId().intValue();
    }
}
