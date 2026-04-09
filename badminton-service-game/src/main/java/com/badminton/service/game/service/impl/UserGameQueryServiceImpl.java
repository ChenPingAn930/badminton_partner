package com.badminton.service.game.service.impl;

import com.badminton.common.core.dto.UserDTO;
import com.badminton.common.core.result.PageResult;
import com.badminton.common.security.util.UserQueryUtil;
import com.badminton.service.game.domain.dto.MyJoinedGamesQueryDTO;
import com.badminton.service.game.domain.dto.MyPublishedGamesQueryDTO;
import com.badminton.service.game.domain.vo.GameInviteVO;
import com.badminton.service.game.entity.GameInvite;
import com.badminton.service.game.mapper.GameMapper;
import com.badminton.service.game.mapper.GameParticipantMapper;
import com.badminton.service.game.service.UserGameQueryService;
import com.badminton.common.core.feign.UserFeignClient;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户约球查询服务实现
 */
@Slf4j
@Service
public class UserGameQueryServiceImpl implements UserGameQueryService {
    
    @Autowired
    private GameMapper gameMapper;
    @Autowired
    private UserFeignClient userFeignClient;
    @Autowired
    private UserQueryUtil userQueryUtil;
    @Autowired
    private GameParticipantMapper gameParticipantMapper;
    /**
     * 查询我发布的约球列表
     */
    @Override
    public PageResult<GameInviteVO> findMyPublishedGames(String token, MyPublishedGamesQueryDTO queryDTO) {
        log.info("开始查询我发布的约球列表，查询条件：{}", queryDTO);
        
        // ✅ 从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        
        // 2. 设置默认分页参数
        int pageNum = queryDTO.getPageNum() != null ? queryDTO.getPageNum() : 1;
        int pageSize = queryDTO.getPageSize() != null ? queryDTO.getPageSize() : 10;
        
        // 3. 创建分页对象
        Page<GameInvite> page = new Page<>(pageNum, pageSize);
        
        // 4. 构建动态查询条件
        LambdaQueryWrapper<GameInvite> wrapper = new LambdaQueryWrapper<>();
        
        // 4.1 发布者 ID 条件：必须是当前用户发布的
        wrapper.eq(GameInvite::getPublisherId, user.getId());
        log.info("添加发布者 ID 条件：publisherId = {}", user.getId());
        
        // 4.2 状态条件：如果指定了状态，则按状态筛选
        if (queryDTO.getStatus() != null) {
            wrapper.eq(GameInvite::getStatus, queryDTO.getStatus());
            log.info("添加状态条件：status = {}", queryDTO.getStatus());
        }
        
        // 5. 设置排序：按创建时间倒序，最新的在前面
        wrapper.orderByDesc(GameInvite::getCreatedAt);
        
        // 6. 执行分页查询
        Page<GameInvite> resultPage = gameMapper.selectPage(page, wrapper);
        log.info("我发布的约球列表查询完成，总记录数：{}, 当前页：{}, 每页大小：{}", 
                resultPage.getTotal(), resultPage.getCurrent(), resultPage.getSize());
        
        // 7. 转换为 VO 列表，并填充发布者信息
        List<GameInviteVO> voList = resultPage.getRecords().stream()
                .map(invite -> {
                    GameInviteVO vo = convertToVO(invite);
                    
                    // 填充发布者信息（通过 Feign）
                    UserDTO publisher = userFeignClient.getUserById(invite.getPublisherId());
                    if (publisher != null) {
                        vo.setPublisherNickname(publisher.getNickname());
                        vo.setPublisherAvatarUrl(publisher.getAvatarUrl());
                        vo.setPublisherLevel(publisher.getBadmintonLevel());
                    }
                    
                    return vo;
                })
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
     * 查询我加入的约球
     */
    @Override
    public PageResult<GameInviteVO> findMyJoinedGames(String token, MyJoinedGamesQueryDTO queryDTO) {
        log.info("开始查询我加入的约球列表，查询条件：{}", queryDTO);
            
        // ✅ 从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
            
        // 2. 设置默认分页参数
        int pageNum = queryDTO.getPageNum() != null ? queryDTO.getPageNum() : 1;
        int pageSize = queryDTO.getPageSize() != null ? queryDTO.getPageSize() : 10;
            
        // 3. 计算偏移量
        int offset = (pageNum - 1) * pageSize;
            
        // 4. 查询总数
        Long total = gameMapper.countJoinedGamesByUserId(user.getId(), queryDTO.getStatus()).longValue();
            
        // 5. 如果总数为 0，直接返回空结果
        if (total == 0) {
            log.info("用户未加入任何符合条件的约球");
            return PageResult.build(List.of(), 0L, pageNum, pageSize);
        }
            
        // 6. 查询当前页数据（使用 JOIN 联合查询）
        List<GameInvite> inviteList = gameMapper.selectJoinedGamesByUserId(offset,
                pageSize,
                user.getId(),
                queryDTO.getStatus()
        );
            
        log.info("我加入的约球列表查询完成，总记录数：{}, 当前页：{}, 每页大小：{}",
                total, pageNum, pageSize);
            
        // 7. 转换为 VO 列表，并填充发布者信息
        List<GameInviteVO> voList = inviteList.stream()
                .map(invite -> {
                    GameInviteVO vo = convertToVO(invite);
                    // 填充发布者信息（通过 Feign）
                    UserDTO publisher = userFeignClient.getUserById(invite.getPublisherId());
                    if (publisher != null) {
                        vo.setPublisherNickname(publisher.getNickname());
                        vo.setPublisherAvatarUrl(publisher.getAvatarUrl());
                        vo.setPublisherLevel(publisher.getBadmintonLevel());
                    }
                        
                    return vo;
                })
                .collect(Collectors.toList());
            
        // 8. 构建分页结果返回
        return PageResult.build(
                voList,
                total,
                pageNum,
                pageSize
        );
    }
    
    /**
     * 将 GameInvite 转换为 GameInviteVO
     */
    private GameInviteVO convertToVO(GameInvite invite) {
        GameInviteVO vo = new GameInviteVO();
        BeanUtils.copyProperties(invite, vo);
        
        // 单独处理 coverMedia 字段
        if (invite.getCoverMedia() != null && 
            StringUtils.isNotBlank(invite.getCoverMedia().toString())) {
            vo.setCoverMedia((List<String>) invite.getCoverMedia());
        } else {
            vo.setCoverMedia(List.of());
        }
        
        return vo;
    }
}
