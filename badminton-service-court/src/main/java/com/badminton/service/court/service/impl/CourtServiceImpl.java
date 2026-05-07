package com.badminton.service.court.service.impl;

import com.badminton.common.core.dto.CourtBookingDTO;
import com.badminton.common.core.dto.UserDTO;
import com.badminton.common.core.feign.OrderFeignClient;
import com.badminton.common.core.result.Result;
import com.badminton.common.security.jwt.JwtUtil;
import com.badminton.common.security.util.UserQueryUtil;
import com.badminton.service.court.domain.vo.*;
import com.badminton.service.court.entity.CourtCourt;
import com.badminton.service.court.mapper.CourtCourtMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.badminton.common.core.result.PageResult;
import com.badminton.service.court.domain.dto.CourtQueryDTO;
import com.badminton.service.court.entity.Court;
import com.badminton.service.court.mapper.CourtMapper;
import com.badminton.service.court.service.CourtService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 球馆服务实现类
 */
@Slf4j
@Service
public class CourtServiceImpl implements CourtService {
    
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    @Autowired
    private CourtMapper courtMapper;
    
    @Autowired
    private CourtCourtMapper courtCourtMapper;

    @Autowired
    private UserQueryUtil userQueryUtil;
    
    @Autowired
    private OrderFeignClient orderFeignClient;
    /**
     * 列表查询
     * 
     * 缓存策略：
     * - 只缓存不带搜索词的列表（高频访问）
     * - 缓存 Key 包含：城市编号 + 分页参数
     * - 空结果不缓存
     */
    @Cacheable(
        cacheNames = "court:list", 
        key = "'city:' + (#courtQueryDTO.citycode != null ? #courtQueryDTO.citycode : 'all') + ':page:' + (#courtQueryDTO.pageNum != null ? #courtQueryDTO.pageNum : 1) + ':size:' + (#courtQueryDTO.pageSize != null ? #courtQueryDTO.pageSize : 10)",
        unless = "#result.total == 0"  // 空结果不缓存
    )
    public PageResult<CourtVO> list(CourtQueryDTO courtQueryDTO) {
        log.info("开始查询球馆列表，查询条件：{}", courtQueryDTO);
        //判空
        if (courtQueryDTO == null) {
            throw new RuntimeException("参数错误");
        }
        // 1. 设置默认分页参数
        int pageNum = courtQueryDTO.getPageNum() != null ? courtQueryDTO.getPageNum() : 1;
        int pageSize = courtQueryDTO.getPageSize() != null ? courtQueryDTO.getPageSize() : 10;
        
        // 2. 创建分页对象
        Page<Court> page = new Page<>(pageNum, pageSize);
        
        // 3. 构建动态查询条件
        LambdaQueryWrapper<Court> wrapper = new LambdaQueryWrapper<>();
        
        // 3.1 城市编号条件
        wrapper.eq(StringUtils.hasText(courtQueryDTO.getCitycode()), 
                   Court::getCityCode, courtQueryDTO.getCitycode());
        
        // 3.2 球馆名称模糊查询
        wrapper.like(StringUtils.hasText(courtQueryDTO.getName()), 
                    Court::getName, courtQueryDTO.getName());
        
        // 4. 设置排序：按创建时间倒序，最新的在前面
        wrapper.orderByDesc(Court::getCreatedAt);
        
        // 5. 执行分页查询
        Page<Court> resultPage = courtMapper.selectPage(page, wrapper);
        
        // 6. 判断是否查询到数据
        if (resultPage.getTotal() == 0) {
            log.info("未查询到符合条件的球馆数据，查询条件：{}", courtQueryDTO);
            return PageResult.build(List.of(), 0L, pageNum, pageSize);
        }
        
        // 7. 记录查询结果
        log.info("球馆列表查询完成，总记录数：{}, 当前页：{}, 每页大小：{}", 
                resultPage.getTotal(), resultPage.getCurrent(), resultPage.getSize());
        
        // 8. 转换为 VO 列表
        List<CourtVO> voList = resultPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        
        // 7. 构建分页结果返回
        return PageResult.build(
                voList,
                resultPage.getTotal(),
                (int) resultPage.getCurrent(),
                (int) resultPage.getSize()
        );
    }
    
    /**
     * 获取球馆详情
     * 
     * 缓存策略：
     * - 单个对象，缓存成本低
     * - 高频访问，缓存收益高
     */
    @Override
    @Cacheable(cacheNames = "court", key = "'id:' + #courtId", unless = "#result == null")
    public CourtVO detail(Long courtId) {
        log.info("开始查询球馆详情，球馆 ID: {}", courtId);
        
        // 1. 根据 ID 查询球馆
        Court court = courtMapper.selectById(courtId);
        
        // 2. 判断是否查询到数据
        if (court == null) {
            log.warn("未找到球馆，球馆 ID: {}", courtId);
            return null;
        }
        
        // 3. 记录查询结果
        log.info("球馆详情查询完成，球馆 ID: {}, 球馆名称：{},城市代码：{}", courtId, court.getName(), court.getCityCode());
        
        // 4. 转换为 VO 并返回
        return convertToVO(court);
    }

    /**
     * 获取场地列表
     * 
     * 缓存策略：
     * - 高频访问接口，强烈建议缓存
     * - 缓存 Key：球馆ID + 日期（同一球馆同一天的数据相同）
     * - 注意：创建/取消订单后需要清除对应日期的缓存
     *
     * @param token
     * @param courtId 球馆 ID
     * @param date    日期
     * @return 场地可用时间列表
     */
    // 0-可用 1-维护中
    final Integer status = 1;
    @Cacheable(
        cacheNames = "court:availability", 
        key = "'court:' + #courtId + ':date:' + #date",
        unless = "#result == null"
    )
    public CourtBookingVO availability(String token, Long courtId, String date) {
        log.info("开始获取场地列表，球馆 ID: {}, 日期：{}", courtId, date);
        if (courtId == null || date == null)
            throw new RuntimeException("参数错误");
        //✅ 从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        //1. 查询场地列表
        LambdaQueryWrapper<CourtCourt> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(CourtCourt::getCourtId, courtId);
        queryWrapper.eq(CourtCourt::getStatus, status);
        List<CourtCourt> courtCourts = courtCourtMapper.selectList(queryWrapper);
        //2. 生成空的时间格（默认可预约）
        //2.1 从数据库拿到这个球馆的 JSON 格式的营业时间，然后解析
        Court court = courtMapper.selectById(courtId);
        log.info("营业时间 JSON：{}", court.getBusinessHours());
        
        //2.2 使用 Jackson 解析 JSON 格式的营业时间
        String businessHoursJson = court.getBusinessHours();
        if (businessHoursJson == null || businessHoursJson.trim().isEmpty()) {
            log.warn("球馆{}的营业时间为空", courtId);
            throw new RuntimeException("营业时间配置为空");
        }
        
        String openTime;
        String closeTime;
        try {
            JsonNode jsonNode = objectMapper.readTree(businessHoursJson);
            // 支持 open/close 或 start/end 两种字段
            openTime = jsonNode.has("open") ? jsonNode.get("open").asText() : jsonNode.get("start").asText();
            closeTime = jsonNode.has("close") ? jsonNode.get("close").asText() : jsonNode.get("end").asText();
        } catch (Exception e) {
            log.error("营业时间 JSON 解析失败：{}", businessHoursJson, e);
            throw new RuntimeException("营业时间格式错误");
        }
        
        if (openTime == null || closeTime == null || openTime.isEmpty() || closeTime.isEmpty()) {
            log.error("营业时间格式错误：{}", businessHoursJson);
            throw new RuntimeException("营业时间格式错误");
        }
        
        log.info("营业时间：{} - {}", openTime, closeTime);
        //初始化开始时间
        int endHour=0;
        //初始化结束时间
        int startHour=0;
        //创建时间格列表
        List<CourtDetailVO> courtDetailVOList = new ArrayList<>();
        // 外层循环：遍历每个场地
        for (CourtCourt courtCourt : courtCourts) {
            List<TimeSlotVO> timeSlots = new ArrayList<>();
            // 使用解析后的营业时间
            String[] split = openTime.split(":");
            startHour = Integer.parseInt(split[0]);
            split = closeTime.split(":");
            endHour = Integer.parseInt(split[0]);
            
            log.info("开始时间：{}", openTime);
            log.info("结束时间：{}", closeTime);
            
            // 内层循环：按小时生成时间格
            for (int i = startHour; i < endHour; i++) {
                TimeSlotVO timeSlot = new TimeSlotVO();
                timeSlot.setStartTime(String.format("%02d:00", i));
                timeSlot.setEndTime(String.format("%02d:00", i + 1));
                //剩下的时间格 → 白色（可预约）
                timeSlot.setStatus(0);
                timeSlots.add(timeSlot);
            }
            
            // 为每个场地创建 CourtDetailVO 对象
            CourtDetailVO courtDetailVO = new CourtDetailVO();
            // 设置场地 ID、场地编号等信息
            courtDetailVO.setId(courtCourt.getId());
            courtDetailVO.setCourtNumber(courtCourt.getCourtNumber());
            courtDetailVO.setStatus(courtCourt.getStatus());
            // 将 timeSlots 设置给 CourtDetailVO
            courtDetailVO.setTimeSlots(timeSlots);
            // 将 CourtDetailVO 添加到 courtDetailVOList
            courtDetailVOList.add(courtDetailVO);

            // 4. 把已预约场地写入该场地的时间表，替换对应的时间块对象 我的订单 → 绿色 - 别人的订单 → 红色
            // 3. 通过 Feign 调用 Order 服务查询场地预约表（status = 1）
            log.info("开始通过 Feign 查询场地预约，场地 ID: {}, 日期: {}", courtCourt.getId(), date);
            
            Result<List<CourtBookingDTO>> result = orderFeignClient.getBookingsByCourtCourt(
                courtCourt.getId(),
                date,
                1  // status = 1 表示已预订
            );
            
            if (result == null || result.getData() == null) {
                log.warn("远程调用 Order 服务失败或返回空数据");
                continue;
            }
            
            List<CourtBookingDTO> courtBookings = result.getData();
            log.info("通过 Feign 查询到 {} 条预约记录", courtBookings.size());
            
            // 3.3 这里拿到了预约数据，应该根据时间块的开始时间和结束时间，将时间块对象替换成对应的状态
            for (CourtBookingDTO courtBooking : courtBookings) {
                // 统一时间格式：去掉秒部分，只保留 HH:mm
                String bookingStartTime = courtBooking.getStartTime().substring(0, 5);
                String bookingEndTime = courtBooking.getEndTime().substring(0, 5);
                log.info("🔍 处理预约记录：场地 ID={}, 日期={}, 时间={} - {}, 用户 ID={}", 
                    courtBooking.getCourtCourtId(), courtBooking.getBookingDate(), 
                    bookingStartTime, bookingEndTime, courtBooking.getUserId());
                
                for (TimeSlotVO timeSlot : timeSlots) {
                    //3.4 获取时间块的开始时间和结束时间
                    String startTime = timeSlot.getStartTime();
                    String endTime = timeSlot.getEndTime();
                    log.debug("⏰ 检查时间槽：{} - {}, 预约时间：{} - {}", 
                        startTime, endTime, bookingStartTime, bookingEndTime);
                    
                    //3.5 替换时间块对象（使用统一后的时间格式比较）
                    if (startTime.compareTo(bookingStartTime) >= 0 && 
                        startTime.compareTo(bookingEndTime) < 0){
                        // 3.6 判断是否为自己的预约
                        if (courtBooking.getUserId().equals(user.getId())){
                            timeSlot.setStatus(2);  // 绿色 - 我的订单
                            log.info("✅ 标记时间槽 [{}] 为我的预约（状态 2）", startTime + "-" + endTime);
                        } else {
                            timeSlot.setStatus(1);  // 红色 - 别人的订单
                            log.info("✅ 标记时间槽 [{}] 为他人预约（状态 1）", startTime + "-" + endTime);
                        }
                    }
                }
            }
            log.info("courtDetailVOList：{}", courtDetailVOList);
        }
                
        // 5. 构建并返回 CourtBookingVO 对象
        CourtBookingVO courtBookingVO = new CourtBookingVO();
        // 设置球馆 ID
        courtBookingVO.setCourtId(courtId);
        // 设置球馆名称
        courtBookingVO.setCourtName(court.getName());
        // 设置预订日期
        courtBookingVO.setBookingDate(date);
        // 设置营业时间
        BusinessHoursVO businessHoursVO = new BusinessHoursVO();
        businessHoursVO.setStart(openTime);
        businessHoursVO.setEnd(closeTime);
        courtBookingVO.setBusinessHours(businessHoursVO);
        // 设置球场列表（包含每个场地的时间槽信息）
        courtBookingVO.setCourts(courtDetailVOList);
        log.info("courtBookingVO：{}", courtBookingVO);
        return courtBookingVO;
    }

    /**
     * 将 Court 转换为 CourtVO
     */
    private CourtVO convertToVO(Court court) {
        CourtVO vo = new CourtVO();
        BeanUtils.copyProperties(court, vo);
        // BeanUtils 会自动映射 cityCode -> cityCode，无需手动处理
        vo.setDistrict(court.getDistrict());
        return vo;
    }
}
