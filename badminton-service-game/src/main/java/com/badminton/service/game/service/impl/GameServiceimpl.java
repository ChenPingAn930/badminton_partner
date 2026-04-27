package com.badminton.service.game.service.impl;

import com.badminton.common.core.dto.CourtDTO;
import com.badminton.common.core.dto.PushNotificationRequest;
import com.badminton.common.core.dto.UserDTO;
import com.badminton.common.core.exception.BusinessException;
import com.badminton.common.core.feign.CourtFeignClient;
import com.badminton.common.core.feign.GameNotificationFeignClient;
import com.badminton.common.core.feign.UserFeignClient;
import com.badminton.common.security.jwt.JwtUtil;
import com.badminton.common.security.util.UserQueryUtil;
import com.badminton.service.game.domain.dto.PublishInviteDTO;
import com.badminton.service.game.entity.GameParticipant;
import com.badminton.service.game.mapper.GameParticipantMapper;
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
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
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
    private CourtFeignClient courtFeignClient;

    @Autowired
    private UserFeignClient userFeignClient;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private GameNotificationFeignClient gameNotificationFeignClient;

    @Autowired
    private UserQueryUtil userQueryUtil;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private RedissonClient redisson;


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
        
        // 3. 处理城市条件：将城市编号转换为省市区
        String province = null;
        String city = null;
        String district = null;
        
        if (StringUtils.isNotBlank(gameInviteListQueryDTO.getCity())) {
            String cityCode = gameInviteListQueryDTO.getCity();
            RegionInfo regionInfo = cityCodeUtil.getRegionByCityCode(cityCode);
            
            if (regionInfo != null) {
                province = regionInfo.getProvince();
                city = regionInfo.getCity();
                district = regionInfo.getDistrict();
                log.info("转换城市代码：{} -> {}{}{}", cityCode, province, city, district);
            } else {
                log.warn("城市编号 {} 未找到对应的行政区划信息", cityCode);
            }
        }
        
        // 4. 执行查询（使用自定义 SQL，包含状态、日期和时间过滤）
        Page<GameInvite> resultPage = gameMapper.selectActiveGames(
            page,
            gameInviteListQueryDTO.getMinLevel(),
            province,
            city,
            district,
            gameInviteListQueryDTO.getStartDate(),
            gameInviteListQueryDTO.getEndDate(),
            LocalDate.now()
        );
        
        log.info("约球列表查询完成，总记录数：{}, 当前页：{}, 每页大小：{}", 
                resultPage.getTotal(), resultPage.getCurrent(), resultPage.getSize());
        
        // 6. 转换为 VO 列表（使用 lambda 表达式直接转换）
        List<GameInviteVO> voList = resultPage.getRecords().stream()
                .map(item -> {
                    GameInviteVO vo = new GameInviteVO();
                    BeanUtils.copyProperties(item, vo);
                    
                    // 填充发布者信息（通过 Feign 调用）
                    UserDTO publisher = userFeignClient.getUserById(item.getPublisherId());
                    if (publisher != null) {
                        vo.setPublisherNickname(publisher.getNickname());
                        vo.setPublisherAvatarUrl(publisher.getAvatarUrl());
                        vo.setPublisherLevel(publisher.getBadmintonLevel());
                    }
                    
                    // 填充场地信息
                    if (item.getCourtId() != null && item.getCourtId() > 0) {
                        CourtDTO court = courtFeignClient.getCourtById(item.getCourtId());
                        if (court != null) {
                            vo.setCourtName(court.getName());
                            vo.setCourtAddress(court.getAddress());
                        }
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
        //2. 获取发布者信息（通过 Feign 调用）
        UserDTO user = userFeignClient.getUserById(gameInvite.getPublisherId());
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

        //4. 填充场地信息
        if (gameInvite.getCourtId() != null && gameInvite.getCourtId() > 0) {
            CourtDTO court = courtFeignClient.getCourtById(gameInvite.getCourtId());
            if (court != null) {
                gameInviteVO.setCourtName(court.getName());
                gameInviteVO.setCourtAddress(court.getAddress());
            }
        }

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
        //✅ 从 UserContext 获取发布者信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        log.info("发布者昵称：{}", user.getNickname());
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
        
        // 将发布者加入到参与者表（发布者自动成为第一个参与者）
        GameParticipant publisherParticipant = new GameParticipant();
        publisherParticipant.setInviteId(gameInvite.getId());
        publisherParticipant.setUserId(user.getId());
        publisherParticipant.setJoinTime(new Date());
        publisherParticipant.setStatus(1);
        gameParticipantMapper.insert(publisherParticipant);
        
        log.info("发布约球成功，约球 ID：{}，发布者已自动加入", gameInvite.getId());
        return insert;
    }

    /*
        加入约球
     */
    @Transactional//事务
    public Integer join(String token, Long inviteId) {
        log.info("加入约球");
        //从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        log.info("用户昵称：{}", user.getNickname());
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
        //4.判断是否已经过期（比较日期时忽略时间，只比较年月日）
        LocalDate today = LocalDate.now(); // 直接获取当前日期（仅年月日）
        log.info("当前日期：{}", today);
        LocalDate gameLocalDate = gameDate.toInstant()
                .atZone(ZoneId.systemDefault()) // 转换为系统时区的 ZonedDateTime
                .toLocalDate(); // 提取年月日
        if (gameLocalDate.isBefore(today)) {
            log.info("约球日期:{},当前日期:{}", gameLocalDate, today);
            throw new BusinessException("约球已经过期");
        }
        
        //5. 判断是否满足等级要求
        Integer userLevel = user.getBadmintonLevel();
        if (userLevel != null) {
            // 检查用户等级是否在约球要求的范围内
            if (gameInvite.getMinLevel() != null && userLevel < gameInvite.getMinLevel()) {
                throw new BusinessException("您的等级未达到活动要求（最低等级：" + gameInvite.getMinLevel() + "）");
            }
            if (gameInvite.getMaxLevel() != null && userLevel > gameInvite.getMaxLevel()) {
                throw new BusinessException("您的等级超过活动要求（最高等级：" + gameInvite.getMaxLevel() + "）");
            }
        }
        // 检查当前用户是否真的是参与者（处理并发重复加入的情况）
        Long participantCount = gameParticipantMapper.selectCount(new LambdaQueryWrapper<GameParticipant>()
                .eq(GameParticipant::getInviteId, inviteId)
                .eq(GameParticipant::getUserId, user.getId())
                .eq(GameParticipant::getStatus, 1));

        if (participantCount > 0 && participantCount!=null) {
            throw new BusinessException("加入失败，您已经是参与者或无法加入");
        }

        //7. 执行插入操作（使用分布式锁防止并发）
        log.info("约球信息：current={}, max={}", gameInvite.getCurrentParticipants(), gameInvite.getMaxParticipants());
        // 创建锁对象，锁的key是约球ID
        RLock lock = redisson.getLock("game:join:" + inviteId);
        lock.lock(); // 获取锁
        Integer affectedRows;
        try {
            // 在锁保护下执行加入操作
            affectedRows = gameMapper.join(inviteId, user.getId());
            // 记录操作结果
            log.info("加入约球操作完成，受影响行数：{}", affectedRows);
            if (affectedRows <= 0) {
                throw new BusinessException("加入约球失败");
            }
            // 重新查询约球信息，确认是否真的加入成功
            GameInvite updatedInvite = gameMapper.selectById(inviteId);
            if (updatedInvite == null) {
                throw new BusinessException("约球不存在");
            }
            // 如果当前人数已经超过最大人数，说明在我们加入的瞬间满了
            if (updatedInvite.getCurrentParticipants() > updatedInvite.getMaxParticipants()) {
                throw new BusinessException("约球已满");
            }
        } finally {
            // 无论是否发生异常，都要释放锁
            lock.unlock();
            log.debug("释放约球加入锁，inviteId: {}", inviteId);
        }

        //8. 通知发起者，用户加入了约球（异步 MQ，不需要在锁内）
        try {
            PushNotificationRequest request = new PushNotificationRequest(
                gameInvite.getPublisherId(), 
                2, 
                "约球", 
                "用户" + user.getNickname() + "已加入约球", 
                inviteId, 
                "game"
            );
            rabbitTemplate.convertAndSend(
                "notification.exchange",
                "notification.game.join",
                request
            );
            log.info("已发送约球加入通知到MQ，inviteId={}, publisherId={}", inviteId, gameInvite.getPublisherId());
        } catch (Exception e) {
            log.error("发送约球加入通知到MQ失败，但不影响加入流程", e);
        }
        
        return affectedRows;
    }
    /**
     * 取消约球
     */
    @Transactional  // 添加这个注解
    public Integer cancel(String token, Long inviteId) {
        log.info("取消约球");
        //✅ 从 UserContext 获取发布者信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        //2.获取约球信息
        GameInvite gameInvite = gameMapper.selectById(inviteId);
        if (gameInvite == null) {
            throw new BusinessException("约球不存在");
        }
        //3.判断是否是发布者 只允许发布者取消
        if (!gameInvite.getPublisherId().equals(user.getId())) {
            throw new BusinessException("您不是发布者，不能取消");
        }
        //检查是否已取消（幂等性检查）
        if (gameInvite.getStatus() == 3) {
            throw new BusinessException("约球已取消，无需重复操作");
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
        
        //5. 处理参与者记录和人数
        //5.1 获取所有加入的成员
        List<GameParticipant> gameParticipants = gameParticipantMapper.selectList(
            new LambdaQueryWrapper<GameParticipant>().eq(GameParticipant::getInviteId, inviteId)
        );
        
        // 如果有参与者，删除所有参与记录并重置人数
        if (gameParticipants != null && !gameParticipants.isEmpty()) {
            log.info("约球{}有{}位参与者，开始清理参与记录", inviteId, gameParticipants.size());
            
            //5.2 删除所有参与记录
            gameParticipantMapper.delete(new LambdaQueryWrapper<GameParticipant>()
                .eq(GameParticipant::getInviteId, inviteId));
            
            //5.3 重置约球人数为 0（带行锁保护）
            gameMapper.resetParticipantCount(inviteId);
            
            log.info("约球{}的参与记录已清理，人数已重置为 0", inviteId);
        } else {
            log.info("约球{}没有参与者，无需清理参与记录", inviteId);
        }
        //6.通知相关加入成员（异步 MQ）
        log.info("开始通知{}位参与者", gameParticipants.size());
        for (GameParticipant gameParticipant : gameParticipants) {
            try {
                Long participantUserId = gameParticipant.getUserId();
                log.info("准备通知参与者 userId={}", participantUserId);
                PushNotificationRequest request = new PushNotificationRequest(
                    participantUserId,
                    2,
                    "约球取消",
                    "您加入的约球已被取消",
                    inviteId,
                    "GameInvite_cancel"
                );
                rabbitTemplate.convertAndSend(
                    "notification.exchange",
                    "notification.game.cancel",
                    request
                );
                log.info("已发送通知到MQ，participantUserId={}", participantUserId);
            } catch (Exception e) {
                // 记录错误但不中断整个流程，继续通知其他用户
                log.error("发送通知到MQ失败，participantUserId={}", 
                        gameParticipant.getUserId(), e);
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
        //✅ 从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        //2.获取约球信息
        GameInvite gameInvite = gameMapper.selectById(inviteId);
        if (gameInvite == null) {
            throw new BusinessException("约球不存在");
        }
        //3.退出约球
        //3.1 删除参与记录并减少人数（在事务和行锁保护下）
        Integer affectedRows = gameMapper.quit(inviteId, user.getId());
        if (affectedRows <= 0) {
            throw new BusinessException("退出失败，您未参加该约球或已退出");
        }
        
        //4.通知发起者，用户退出了约球（异步 MQ）
        try {
            PushNotificationRequest request = new PushNotificationRequest(
                gameInvite.getPublisherId(),
                2,
                "用户退出",
                "用户" + user.getNickname() + "已退出约球",
                inviteId,
                "GameInvite_quit"
            );
            rabbitTemplate.convertAndSend(
                "notification.exchange",
                "notification.game.quit",
                request
            );
            log.info("已发送退出通知到MQ，inviteId={}, publisherId={}", inviteId, gameInvite.getPublisherId());
        } catch (Exception e) {
            log.error("发送退出通知到MQ失败，但不影响退出流程", e);
        }
        //5.返回结果
        return affectedRows;
    }
}
