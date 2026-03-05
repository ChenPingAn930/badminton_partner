package com.badminton.service.game.service.impl;

import com.badminton.common.core.exception.BusinessException;
import com.badminton.common.security.jwt.JwtUtil;
import com.badminton.service.game.domain.dto.PublishInviteDTO;
import com.badminton.service.game.entity.GameParticipant;
import com.badminton.service.game.mapper.GameParticipantMapper;
import com.badminton.service.notification.service.impl.GameNotificationServiceimpl;
import com.badminton.service.user.entity.User;
import com.badminton.service.user.mapper.UserMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.badminton.common.core.result.PageResult;
import com.badminton.common.core.util.CityCodeUtil;
import com.badminton.common.core.util.RegionInfo;
import com.badminton.service.game.domain.dto.GameInviteListQueryDTO;
import com.badminton.service.game.domain.vo.GameInviteVO;
import com.badminton.service.game.entity.GameInvite;
import com.badminton.service.game.mapper.GameMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class GameServiceimpl implements com.badminton.service.game.service.GameService {

    @Autowired
    private GameMapper gameMapper;

    @Autowired
    private GameParticipantMapper gameParticipantMapper;
    
    @Autowired
    private CityCodeUtil cityCodeUtil;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private GameNotificationServiceimpl gameNotificationService;


    /**
     * 获取约球列表（动态分页查询）
     * 支持条件：等级、日期范围、城市
     *
     * @param gameInviteListQueryDTO 查询条件
     * @return 分页结果
     */
    public PageResult<GameInviteVO> list(GameInviteListQueryDTO gameInviteListQueryDTO) {
        log.info("开始查询约球列表，查询条件：{}", gameInviteListQueryDTO);
        
        // 1. 设置默认分页参数
        int pageNum = gameInviteListQueryDTO.getPageNum() != null ? gameInviteListQueryDTO.getPageNum() : 1;
        int pageSize = gameInviteListQueryDTO.getPageSize() != null ? gameInviteListQueryDTO.getPageSize() : 10;
        
        // 2. 创建分页对象
        Page<GameInvite> page = new Page<>(pageNum, pageSize);
        
        // 3. 构建动态查询条件
        LambdaQueryWrapper<GameInvite> wrapper = new LambdaQueryWrapper<>();
        
        // 3.1 等级条件：大于等于最低等级要求
        if (gameInviteListQueryDTO.getMinLevel() != null) {
            wrapper.ge(GameInvite::getMinLevel, gameInviteListQueryDTO.getMinLevel());
            log.debug("添加等级条件：minLevel >= {}", gameInviteListQueryDTO.getMinLevel());
        }
        
        // 3.2 城市条件处理：将城市编号转换为省市区三级行政单位，使用 AND 条件精确匹配
        if (StringUtils.isNotBlank(gameInviteListQueryDTO.getCity())) {
            String cityCode = gameInviteListQueryDTO.getCity();
            RegionInfo regionInfo = cityCodeUtil.getRegionByCityCode(cityCode);
            
            if (regionInfo != null) {
                // 使用 AND 条件进行层级匹配，避免 OR 条件可能出现的错误匹配
                // 例如："四川省重庆市涪陵区" 这样的错误数据
                wrapper.eq(GameInvite::getProvince, regionInfo.getProvince())
                       .eq(GameInvite::getCity, regionInfo.getCity())
                       .eq(GameInvite::getDistrict, regionInfo.getDistrict());
                
                log.info("添加城市条件：province={} AND city={} AND district={}", 
                        regionInfo.getProvince(), regionInfo.getCity(), regionInfo.getDistrict());
            } else {
                log.warn("城市编号 {} 未找到对应的行政区划信息", cityCode);
            }
        }
        
        // 3.3 日期时间条件处理：智能计算起始和结束时间
        LocalDate startDate = gameInviteListQueryDTO.getStartDate();
        LocalDate endDate = gameInviteListQueryDTO.getEndDate();
        
        if (startDate != null && endDate != null) {
            // 判断开始日期是否为今天
            boolean isStartToday = startDate.isEqual(LocalDate.now());
            // 判断结束日期是否为今天
            boolean isEndToday = endDate.isEqual(LocalDate.now());
            
            if (isStartToday) {
                // 如果开始日期是今天，使用当前时刻作为开始时间
                LocalDateTime startDateTime = LocalDateTime.of(startDate, LocalTime.now());
                wrapper.ge(GameInvite::getGameDate, startDateTime);
                log.debug("开始日期为今天，设置起始时间为：{}", startDateTime);
            } else {
                // 如果开始日期是未来某天，使用当天的 00:00:00 作为开始时间
                LocalDateTime startDateTime = LocalDateTime.of(startDate, LocalTime.MIN);
                wrapper.ge(GameInvite::getGameDate, startDateTime);
                log.debug("开始日期为未来日期，设置起始时间为：{}", startDateTime);
            }
            
            if (isEndToday) {
                // 如果结束日期是今天，使用当前时刻作为结束时间
                LocalDateTime endDateTime = LocalDateTime.of(endDate, LocalTime.now());
                wrapper.le(GameInvite::getGameDate, endDateTime);
                log.debug("结束日期为今天，设置结束时间为：{}", endDateTime);
            } else {
                // 如果结束日期是未来某天，使用当天的 23:59:59.999 作为结束时间
                LocalDateTime endDateTime = LocalDateTime.of(endDate, LocalTime.MAX);
                wrapper.le(GameInvite::getGameDate, endDateTime);
                log.debug("结束日期为未来日期，设置结束时间为：{}", endDateTime);
            }
        }
        
        // 4. 设置排序：按创建时间倒序，最新的在前面
        wrapper.orderByDesc(GameInvite::getCreatedAt);
        
        // 5. 执行分页查询
        Page<GameInvite> resultPage = gameMapper.selectPage(page, wrapper);
        
        log.info("约球列表查询完成，总记录数：{}, 当前页：{}, 每页大小：{}", 
                resultPage.getTotal(), resultPage.getCurrent(), resultPage.getSize());
        
        // 6. 转换为 VO 列表（使用 lambda 表达式直接转换）
        List<GameInviteVO> voList = resultPage.getRecords().stream()
                .map(item -> {
                    GameInviteVO vo = new GameInviteVO();
                    BeanUtils.copyProperties(item, vo);
                    // 单独处理 coverMedia 字段（String 转 List<String>）
                    if (item.getCoverMedia() != null && StringUtils.isNotBlank(item.getCoverMedia().toString())) {
                        vo.setCoverMedia((List<String>) item.getCoverMedia());
                    } else {
                        vo.setCoverMedia(List.of());
                    }
                    return vo;
                })
                .collect(Collectors.toList());
        
        // 7. 构建分页结果返回
        return PageResult.build(
                voList,
                resultPage.getTotal(),
                (int) resultPage.getCurrent(),
                (int) resultPage.getSize()
        );
    }

    /*
        约球详情
     */
    public GameInviteVO detail(String token, Long inviteId) {
        log.info("获取约球详情");
        //1. 获取约球详细信息
        GameInvite gameInvite = gameMapper.selectById(inviteId);
        if (gameInvite == null) {
            throw new BusinessException("邀请不存在");
        }
        //2. 获取发布者信息
        User user = userMapper.selectById(gameInvite.getPublisherId());
        //3. 构建 VO
        GameInviteVO gameInviteVO = new GameInviteVO();
        BeanUtils.copyProperties(gameInvite, gameInviteVO);
        //设置发布者信息
        //昵称
        gameInviteVO.setPublisherNickname(user.getNickname());
        //头像
        gameInviteVO.setPublisherAvatarUrl(user.getAvatarUrl());
        //等级
        gameInviteVO.setPublisherLevel(user.getBadmintonLevel());

        //4. TODO如果有球馆场地信息，则获取，暂时还没写到球馆相关内容，后续补全

        log.info("获取约球详情完成：{}", gameInvite);
        return gameInviteVO;
    }

    /*
        发布约球-这里其实可以使用对象之间的复制，但是因为字段有些冲突，所以这里使用手动复制
     */
    public Integer publish(String token, PublishInviteDTO publishInviteDTO) {
        log.info("发布约球");
        //1. 参数校验
        if (publishInviteDTO == null) {
            throw new BusinessException("参数错误");
        }
        if (StringUtils.isBlank(publishInviteDTO.getTitle())) {
            throw new BusinessException("标题不能为空");
        }
        if (StringUtils.isBlank(publishInviteDTO.getContent())) {
            throw new BusinessException("内容不能为空");
        }
        if (StringUtils.isBlank(publishInviteDTO.getGameDate())) {
            throw new BusinessException("日期不能为空");
        }
        if (StringUtils.isBlank(publishInviteDTO.getStartTime())) {
            throw new BusinessException("开始时间不能为空");
        }
        if (StringUtils.isBlank(publishInviteDTO.getEndTime())) {
            throw new BusinessException("结束时间不能为空");
        }
        //2.获取发布者信息 从 token 获取
        String userKey = jwtUtil.getUserKeyFromToken(token);
        log.info("发布者 userkey：{}", userKey);
                
        // 根据 user_key 查询用户（不能直接使用 selectById，因为 userKey 不是主键 ID）
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUserKey, userKey);
        User user = userMapper.selectOne(wrapper);
                
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        //3. 构建实体
        GameInvite gameInvite = new GameInvite();
        //设置发布者id
        gameInvite.setPublisherId(user.getId());
        //设置标题
        gameInvite.setTitle(publishInviteDTO.getTitle());
        //设置内容
        gameInvite.setContent(publishInviteDTO.getContent());
        //城市
        gameInvite.setProvince(user.getProvince());
        gameInvite.setCity(user.getCity());
        gameInvite.setDistrict(user.getDistrict());
        //设置城市码
        gameInvite.setCityCode((user.getCityCode()));
        //设置球馆id
        if (publishInviteDTO.getCourtId() == null){
            gameInvite.setCourtId(0L);
        }
        gameInvite.setCourtId(publishInviteDTO.getCourtId());
        //设置约球开始日期
        gameInvite.setGameDate(publishInviteDTO.getGameDate());
        //设置约球开始时间
        gameInvite.setStartTime(publishInviteDTO.getStartTime());
        //设置约球结束时间
        gameInvite.setEndTime(publishInviteDTO.getEndTime());
        //设置最小等级
        gameInvite.setMinLevel(publishInviteDTO.getMinLevel());
        //设置最大等级
        gameInvite.setMaxLevel(publishInviteDTO.getMaxLevel());
        //设置当前人数 默认为1
        gameInvite.setCurrentParticipants(1);
        //设置最大人数
        gameInvite.setMaxParticipants(publishInviteDTO.getMaxParticipants());
        //设置状态
        gameInvite.setStatus(1);
        //设置封面
        gameInvite.setCoverMedia(publishInviteDTO.getCoverMedia());
        //设置创建时间
        gameInvite.setCreatedAt(new Date());
        gameInvite.setUpdatedAt(new Date());
        int insert = gameMapper.insert(gameInvite);
        if (insert <= 0)
            throw new BusinessException("发布失败");
        return insert;
    }

    /*
        加入约球
     */
    @Transactional//事务
    public Integer join(String token, Long inviteId) {
        log.info("加入约球");
        //1.获取并且用户信息
        String userKey = jwtUtil.getUserKeyFromToken(token);
        log.info("用户 userkey：{}", userKey);
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>().eq(User::getUserKey, userKey));
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        //2.获取约球信息
        GameInvite gameInvite = gameMapper.selectById(inviteId);
        if (gameInvite == null) {
            throw new BusinessException("约球不存在");
        }
        //3.判断是否已经满员
        if (gameInvite.getCurrentParticipants() >= gameInvite.getMaxParticipants()) {
            throw new BusinessException("约球已满");
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date gameDate = null;
        try {
            // 第一步：将日期字符串解析为Date对象（核心步骤，替代原来的“强转”）
            gameDate = sdf.parse(gameInvite.getGameDate());
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        //4.判断是否已经过期
        if (gameDate.before(new Date())) {
            throw new BusinessException("约球已经过期");
        }
        //5.直接加入约球
        log.info("约球信息：current={}, max={}", gameInvite.getCurrentParticipants(), gameInvite.getMaxParticipants());
        
        // 检查是否已经参加过这个约球
        Long existingParticipant = gameParticipantMapper.selectCount(new LambdaQueryWrapper<GameParticipant>()
            .eq(GameParticipant::getInviteId, inviteId)
            .eq(GameParticipant::getUserId, user.getId()));
        
        log.info("检查重复参与：inviteId={}, userId={}, existingCount={}", inviteId, user.getId(), existingParticipant);
        
        if (existingParticipant > 0) {
            throw new BusinessException("您已经参加过这个约球了");
        }
        
        GameParticipant gameParticipant = new GameParticipant();
        gameParticipant.setInviteId(inviteId);
        gameParticipant.setUserId(user.getId());
        gameParticipant.setJoinTime(new Date());
        gameParticipant.setStatus(1);
        log.info("加入约球 gameParticipant：{}", gameParticipant);
        
        Integer affectedRows = gameMapper.join(inviteId, user.getId());
        
        // 记录操作结果（用于调试）
        // MyBatis 多语句执行时，如果第一条是 SELECT FOR UPDATE，可能返回 -1
        log.info("加入约球操作完成，受影响行数：{}", affectedRows);
        
        //通知发起者，用户加入了约球
        gameNotificationService.pushNotification(gameInvite.getPublisherId(), 2, "约球", "用户" + user.getNickname() + "已加入约球", inviteId, "game");
        return affectedRows;
    }

    /**
     * 取消约球
     */
    @Transactional  // 添加这个注解
    public Integer cancel(String token, Long inviteId) {
        log.info("取消约球");
        //1.获取发布者信息
        String userKey = jwtUtil.getUserKeyFromToken(token);
        log.info("用户 userkey：{}", userKey);
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>().eq(User::getUserKey, userKey));
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        //2.获取约球信息
        GameInvite gameInvite = gameMapper.selectById(inviteId);
        if (gameInvite == null) {
            throw new BusinessException("约球不存在");
        }
        //3.判断是否是发布者 只允许发布者取消
        if (!gameInvite.getPublisherId().equals(user.getId())) {
            throw new BusinessException("您不是发布者，不能取消");
        }
        // 判断约球是否已经开始，已开始的约球不能取消
        // gameDate 格式：'2026-11-04'，startTime 格式：'10:00'
        String dateTimeStr = gameInvite.getGameDate() + "T" + gameInvite.getStartTime();
        LocalDateTime gameDateTime = LocalDateTime.parse(dateTimeStr);
        if (gameDateTime.isBefore(LocalDateTime.now())) {
            throw new BusinessException("约球已开始，无法取消");
        }
        //4.取消约球 修改约球状态 1：正常 2：满员 3：取消 4：完成
        gameInvite.setStatus(3);
        log.info("开始取消约球，状态修改完成: ",gameInvite.getStatus());
        int update = gameMapper.updateById(gameInvite);
        if (update <= 0)
            throw new BusinessException("取消失败");
        log.info("约球{}已成功取消，状态已更新为 3", inviteId);
        //5.通知相关加入成员
        //5.1 获取加入的成员
        List<GameParticipant> gameParticipants = gameParticipantMapper.selectList(
            new LambdaQueryWrapper<GameParticipant>().eq(GameParticipant::getInviteId, inviteId)
        );
        
        // 如果没有参与者，直接返回（优化点：避免无意义的循环）
        if (gameParticipants == null || gameParticipants.isEmpty()) {
            log.info("约球{}没有参与者，无需发送通知", inviteId);
            return update;
        }
        //5.2 循环发送通知（带异常处理，确保某个用户推送失败不影响其他用户）
        log.info("开始通知{}位参与者", gameParticipants.size());
        for (GameParticipant gameParticipant : gameParticipants) {
            try {
                Long participantUserId = gameParticipant.getUserId();
                log.info("准备通知参与者 userId={}", participantUserId);
                gameNotificationService.pushNotification(
                        participantUserId,
                        2,
                        "约球取消",
                        "您加入的约球已被取消",
                        inviteId,
                        "GameInvite_cancel"
                );
                log.info("通知参与者 userId={} 成功", participantUserId);
            } catch (Exception e) {
                // 记录错误但不中断整个流程，继续通知其他用户
                log.error("通知参与者 userId={} 失败，原因：{}",
                        gameParticipant.getUserId(), e.getMessage(), e);
            }
        }
        //6.返回结果
        return update;
    }

    /*
     * 退出约球
     */
    @Transactional
    public Integer quit(String token, Long inviteId) {
        log.info("退出约球");
        //1.获取用户信息
        String userKey = jwtUtil.getUserKeyFromToken(token);
        log.info("用户 userkey：{}", userKey);
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>().eq(User::getUserKey, userKey));
        log.info("用户：{}", user.getNickname());
        //2.获取约球信息
        GameInvite gameInvite = gameMapper.selectById(inviteId);
        if (gameInvite == null) {
            throw new BusinessException("约球不存在");
        }
        //3.退出约球
        //3.1 删除加入的记录 要求是 1.在 game_participants 表中满足 userid=user.id 2.invite_id=inviteId 然后吧状态修改为 2
        LambdaQueryWrapper<GameParticipant> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(GameParticipant::getUserId, user.getId())
               .eq(GameParticipant::getInviteId, inviteId);
        GameParticipant participant = gameParticipantMapper.selectOne(wrapper);
        if (participant == null) {
            throw new BusinessException("您未参加该约球");
        }
        participant.setStatus(2); // 2 表示已退出
        int update = gameParticipantMapper.updateById(participant);
        
        // 3.2 修改约球人数 - 使用 FOR UPDATE 防止超卖
        gameInvite = gameMapper.selectById(inviteId); // 重新获取最新数据
        if (gameInvite.getCurrentParticipants() > 0) {
            gameInvite.setCurrentParticipants(gameInvite.getCurrentParticipants() - 1);
            int updateCount = gameMapper.updateById(gameInvite);
            if (updateCount <= 0) {
                throw new BusinessException("退出失败，人数更新失败");
            }
        }
        
        //4.通知发起者，用户退出了约球
        try {
            gameNotificationService.pushNotification(
                    gameInvite.getPublisherId(),
                    2,
                    "用户退出",
                    "用户" + user.getNickname() + "已退出约球",
                    inviteId,
                    "GameInvite_quit"
            );
            log.info("已通知发起者：用户{}退出约球", user.getNickname());
        } catch (Exception e) {
            log.error("通知发起者失败：{}", e.getMessage(), e);
            // 通知失败不影响主流程，继续执行
        }
        //5.返回结果
        return update;
    }
}
