package com.badminton.service.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.DataAccessException;
import com.badminton.common.core.result.Result;
import com.badminton.common.core.util.SnowflakeIdGenerator;
import com.badminton.common.database.entity.CourtBookingLock;
import com.badminton.common.database.entity.User;
import com.badminton.common.database.mapper.CourtBookingLockMapper;
import com.badminton.common.database.mapper.UserMapper;
import com.badminton.common.security.jwt.JwtUtil;
import com.badminton.service.court.entity.Court;
import com.badminton.service.court.mapper.CourtMapper;
import com.badminton.service.order.domain.dto.CreateOrderDTO;
import com.badminton.service.order.domain.vo.CreateOrderResponseVO;
import com.badminton.service.order.service.CerateOderService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

@Slf4j
@Service
public class CerateOderServiceimpl implements CerateOderService {
    
    @Autowired
    private CourtBookingLockMapper courtBookingLockMapper;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private CourtMapper courtMapper;
    
    /**
     * 创建订单
     *
     * @param createOrderDTO 创建订单请求参数
     * @param token 用户登录令牌
     * @return 订单响应信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
   public CreateOrderResponseVO create(CreateOrderDTO createOrderDTO, String token) {
        log.info("开始创建订单，参数：{}", createOrderDTO);
        
        // 1. 判空
        if (createOrderDTO == null || token == null) {
            throw new RuntimeException("参数错误");
        }
        
        // 2. 从 token 获取用户信息
        String userKey = jwtUtil.getUserKeyFromToken(token);
        if (StringUtils.isBlank(userKey)) {
            throw new RuntimeException("用户未登录");
        }
        
        // 2.1 根据 userKey 查询用户
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUserKey, userKey);
        User user = userMapper.selectOne(wrapper);
        if (user == null) {
            log.error("用户不存在，userKey: {}", userKey);
            throw new RuntimeException("用户不存在");
        }
        
        // 2.2 判断数据库在同一时间是否有锁单（检查场地是否已被预订）
        LambdaQueryWrapper<CourtBookingLock> lockWrapper = new LambdaQueryWrapper<>();
        lockWrapper.eq(CourtBookingLock::getCourtCourtId, createOrderDTO.getCourtCourtId())
                    .eq(CourtBookingLock::getBookingDate, createOrderDTO.getBookingDate())
                    .eq(CourtBookingLock::getStartTime, createOrderDTO.getStartTime())
                    .in(CourtBookingLock::getStatus, 0, 1); // 状态 0:待支付 或 1:已支付
        
        Long existingLockCount = courtBookingLockMapper.selectCount(lockWrapper);
        if (existingLockCount > 0) {
            log.warn("该时间段场地已被锁定，场地 ID: {}, 日期：{}, 时间：{}-{}",
                    createOrderDTO.getCourtCourtId(), 
                    createOrderDTO.getBookingDate(),
                    createOrderDTO.getStartTime(),
                    createOrderDTO.getEndTime());
            throw new RuntimeException("该时间段场地已被预订");
        }
        
        // 2.3 根据球馆 ID 查询球馆价格
        Court court = courtMapper.selectById(createOrderDTO.getCourtId());
        if (court == null) {
            log.error("球馆不存在，球馆 ID: {}", createOrderDTO.getCourtId());
            throw new RuntimeException("球馆不存在");
        }
        BigDecimal pricePerHour = court.getPricePerHour();
        if (pricePerHour == null) {
            log.error("球馆价格为空，球馆 ID: {}", createOrderDTO.getCourtId());
            throw new RuntimeException("球馆价格配置错误");
        }
        log.info("球馆价格：{}元/小时", pricePerHour);
        
        // 3. 创建锁单记录
        SnowflakeIdGenerator generator = SnowflakeIdGenerator.getInstance();
        long orderNumber = generator.nextId();
        log.info("生成的订单编号：{}", orderNumber);
        
        // 3.1 计算订单总价
        BigDecimal totalPrice = calculateTotalPrice(
            createOrderDTO.getStartTime(), 
            createOrderDTO.getEndTime(), 
            pricePerHour
        );
        log.info("订单总价：{}元", totalPrice);
        
        // 3.2 计算过期时间（30 分钟后）
        Date now = new Date();
        Date expireTime = new Date(now.getTime() + 30 * 60 * 1000); // 30 分钟
        
        // 3.3 构建锁单对象（使用 BeanUtils 复制属性）
        CourtBookingLock lock = new CourtBookingLock();
        BeanUtils.copyProperties(createOrderDTO, lock);
        lock.setOrderNo(String.valueOf(orderNumber));
        lock.setUserId(user.getId());
        lock.setTotalPrice(totalPrice);
        lock.setStatus(0); // 状态 0：待支付
        lock.setLockTime(now);
        lock.setExpireTime(expireTime);
        lock.setCreatedAt(now); // 设置创建时间
        
        // 3.4 写入数据库（唯一索引会防止并发重复插入）
        try {
            int insertResult = courtBookingLockMapper.insert(lock);
            if (insertResult <= 0) {
                log.error("锁单插入失败，锁单数据：{}", lock);
                throw new RuntimeException("创建订单失败");
            }
        } catch (DuplicateKeyException e) {
            // 捕获数据库唯一索引冲突（高并发下的最后一道防线）
            log.warn("场地已被他人抢先锁定（并发冲突），场地 ID: {}, 日期：{}, 时间：{}-{}",
                    createOrderDTO.getCourtCourtId(),
                    createOrderDTO.getBookingDate(),
                    createOrderDTO.getStartTime(),
                    createOrderDTO.getEndTime());
            throw new RuntimeException("该时间段场地已被他人抢先锁定，请重新选择");
        } catch (DataAccessException e) {
            // 其他数据库访问异常
            log.error("数据库操作异常，场地 ID: {}, 错误信息：{}",
                    createOrderDTO.getCourtCourtId(), e.getMessage(), e);
            throw new RuntimeException("创建订单失败，请稍后重试");
        }

        log.info("锁单创建成功，锁单 ID: {}, 订单号：{}", lock.getId(), lock.getOrderNo());
        
        // 4. 构建响应 VO
        CreateOrderResponseVO responseVO = new CreateOrderResponseVO();
        responseVO.setOrderNo(lock.getOrderNo());
        responseVO.setTotalPrice(lock.getTotalPrice().doubleValue());
        responseVO.setPayTimeout(calculatePayTimeout());
        
        log.info("订单响应数据：{}", responseVO);
        
        return responseVO;
    }
    
    /**
     * 计算支付截止时间（30 分钟后）
     * @return 支付截止时间字符串
     */
    private String calculatePayTimeout() {
        Date now = new Date();
        Date payTimeout = new Date(now.getTime() + 30 * 60 * 1000); // 30 分钟
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(payTimeout);
    }
    
    /**
     * 计算订单总价
     * 
     * @param startTime 开始时间 (HH:mm)
     * @param endTime 结束时间 (HH:mm)
     * @param pricePerHour 每小时价格
     * @return 订单总价
     */
    private BigDecimal calculateTotalPrice(String startTime, String endTime, BigDecimal pricePerHour) {
        try {
            // 解析时间字符串
            String[] startParts = startTime.split(":");
            String[] endParts = endTime.split(":");
            
            int startHour = Integer.parseInt(startParts[0]);
            int startMinute = Integer.parseInt(startParts[1]);
            int endHour = Integer.parseInt(endParts[0]);
            int endMinute = Integer.parseInt(endParts[1]);
            
            // 计算总分钟数
            int startTotalMinutes = startHour * 60 + startMinute;
            int endTotalMinutes = endHour * 60 + endMinute;
            
            // 计算时长（小时数），保留两位小数
            double durationMinutes = endTotalMinutes - startTotalMinutes;
            double durationHours = durationMinutes / 60.0;
            
            log.info("订单时长：{}分钟 ({}小时)", durationMinutes, durationHours);
            
            // 计算总价 = 单价 × 时长
            BigDecimal total = pricePerHour.multiply(BigDecimal.valueOf(durationHours));
            
            // 保留两位小数
            return total.setScale(2, BigDecimal.ROUND_HALF_UP);
        } catch (Exception e) {
            log.error("订单价格计算失败，开始时间：{}, 结束时间：{}, 单价：{}", startTime, endTime, pricePerHour, e);
            throw new RuntimeException("订单价格计算失败：" + e.getMessage());
        }
    }
}
