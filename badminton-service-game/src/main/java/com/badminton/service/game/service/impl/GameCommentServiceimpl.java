package com.badminton.service.game.service.impl;

import com.badminton.common.core.domain.dto.QueryDTO;
import com.badminton.common.core.domain.vo.UserSimpleVO;
import com.badminton.common.core.result.PageResult;
import com.badminton.common.security.jwt.JwtUtil;
import com.badminton.common.security.util.UserQueryUtil;
import com.badminton.service.game.domain.dto.PublishCommentDTO;
import com.badminton.service.game.domain.vo.GameCommentVo;
import com.badminton.service.game.entity.GameComment;
import com.badminton.service.game.entity.GameInvite;
import com.badminton.service.game.mapper.GameCommentMapper;
import com.badminton.service.game.mapper.GameMapper;
import com.badminton.service.game.service.GameCommentService;
import com.badminton.common.security.jwt.JwtUtil;
import com.badminton.common.database.entity.User;
import com.badminton.common.database.mapper.UserMapper;
import com.badminton.service.notification.service.impl.GameNotificationServiceImpl;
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
    private UserQueryUtil userQueryUtil;
    @Autowired
    private GameMapper gameMapper;
    @Autowired
    private GameNotificationServiceImpl gameNotificationServiceimpl;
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
        //1.1 如果没有父级评论，则设置父级评论 ID 为 0
        //2. 获取用户唯一标识（使用工具类简化）
        User user = userQueryUtil.getUserByToken(token);
        
        //3. 构建评论对象
        GameComment comment = new GameComment();
        BeanUtils.copyProperties(publishCommentDTO, comment);
        comment.setUserId(user.getId());

        GameComment parentComment = gameCommentMapper.selectById(publishCommentDTO.getParentId());
        //4. 处理回复逻辑：如果有父级评论，需要设置 replyToUserId
        if (publishCommentDTO.getParentId() != null && publishCommentDTO.getParentId() > 0) {
            // 查询父级评论
            if (parentComment == null) {
                throw new RuntimeException("父级评论不存在");
            }
            // 设置回复的用户 ID 为父级评论的用户 ID
            comment.setReplyToUserId(parentComment.getUserId());
            log.info("回复评论：parentId={}, replyToUserId={}", 
                    publishCommentDTO.getParentId(), parentComment.getUserId());
        } else {
            // 一级评论，设置 parentId 为 0
            comment.setParentId(0L);
        }
        
//        comment.setCreatedAt(new Date());
//        comment.setUpdatedAt(new Date());
        
        //5. 保存评论，以事务的形式，并且使用行锁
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
                
        //6. 推送消息通知（根据评论类型决定推送给谁）
        Long targetUserId = null; // 接收消息的用户 ID
        String title = null;
                
        if (comment.getReplyToUserId() != null) {
            // 二级评论：推送给被回复的人
            targetUserId = comment.getReplyToUserId();
            title = "您的评论收到回复";
            log.info("二级评论：推送给被回复者 userId={}", targetUserId);
        } else {
            // 一级评论：推送给约球发布者
            GameInvite invite = gameMapper.selectById(publishCommentDTO.getInviteId());
            if (invite != null) {
                targetUserId = invite.getPublisherId();
                title = "您的约球收到一条评论";
                log.info("一级评论：推送给约球发布者 userId={}", targetUserId);
            }
        }
                
        // 执行推送
        if (targetUserId != null) {
            gameNotificationServiceimpl.pushNotification(
                    targetUserId, 
                    3,  // 互动通知
                    title, 
                    publishCommentDTO.getContent(), 
                    comment.getId(), 
                    "COMMENT"
            );
        }
                
        log.info("评论保存成功，评论 ID：{}", comment.getId());
        //7. 返回是否保存成功（返回评论 ID）
        return comment.getId().intValue();
    }
}
