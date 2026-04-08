package com.badminton.service.order.service.impl;

import com.badminton.common.core.feign.UserFeignClient;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.badminton.common.core.exception.BusinessException;
import com.badminton.common.database.entity.CourtBooking;
import com.badminton.common.database.entity.CourtBookingLock;
import com.badminton.common.core.dto.UserDTO;
import com.badminton.common.database.mapper.CourtBookingMapper;
import com.badminton.common.database.mapper.CourtBookingLockMapper;
import com.badminton.common.security.jwt.JwtUtil;
import com.badminton.service.order.domain.dto.PayOrderDTO;
import com.badminton.service.order.entity.Order;
import com.badminton.service.order.mapper.OrderMapper;
import com.badminton.service.order.service.OrderPayService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

/**
 * 订单支付服务实现
 */
@Slf4j
@Service
public class OrderPayServiceImpl implements OrderPayService {
    
    @Autowired
    private CourtBookingLockMapper courtBookingLockMapper;
    
    @Autowired
    private JwtUtil jwtUtil;
    
     @Autowired
    private UserFeignClient userFeignClient;
    
    @Autowired
    private CourtBookingMapper courtBookingMapper;
    
    @Autowired
    private OrderMapper orderMapper;
    
    /**
     * 支付订单
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer pay(String orderNo, PayOrderDTO payOrderDTO, String token) {
        //1. 校验参数是否为空
        if (StringUtils.isEmpty(orderNo) || payOrderDTO == null) {
            log.error("参数错误，订单号：{}，支付参数：{}", orderNo, payOrderDTO);
            throw new BusinessException("参数错误");
        }
        
        //2. 从 token 获取用户信息
        String userKey = jwtUtil.getUserKeyFromToken(token);
        if (StringUtils.isBlank(userKey)) {
            log.error("用户未登录，token: {}", token);
            throw new BusinessException("用户未登录");
        }
        
        //2.1 根据 userKey 查询用户
        LambdaQueryWrapper<UserDTO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserDTO::getUserKey, userKey);
        UserDTO user = userFeignClient.getUserByUserKey(userKey);
        if (user == null) {
            log.error("用户不存在，userKey: {}", userKey);
            throw new BusinessException("用户不存在");
        }
        
        //3. 查询锁单记录
        LambdaQueryWrapper<CourtBookingLock> lockWrapper = new LambdaQueryWrapper<>();
        lockWrapper.eq(CourtBookingLock::getOrderNo, orderNo);
        lockWrapper.eq(CourtBookingLock::getUserId, user.getId());
        CourtBookingLock lockOrder = courtBookingLockMapper.selectOne(lockWrapper);
        if (lockOrder == null) {
            log.error("订单不存在，订单号：{}", orderNo);
            throw new BusinessException("订单不存在");
        }
        
        //4. 修改支付状态为已支付，把 court_booking_locks 表的数据写进 court_bookings 预约表，orders 订单表
        lockOrder.setStatus(1); // 1:已支付
        
        //4.1 修改锁单状态为已支付
        int lockUpdateResult = courtBookingLockMapper.updateById(lockOrder);
        if (lockUpdateResult <= 0) {
            log.error("锁单状态更新失败，订单号：{}", orderNo);
            throw new BusinessException("支付失败");
        }
        
        //4.2 构建预约对象（使用 BeanUtils 复制属性）
        CourtBooking booking = new CourtBooking();
        BeanUtils.copyProperties(lockOrder, booking);
        // 清除 id，让数据库自动生成新主键
        booking.setId(null);
        // 设置预约状态（1:已预订）
        booking.setStatus(1);
        // 设置订单号
        booking.setOrderNo(orderNo);
        // 插入预约表
        int insertResult = courtBookingMapper.insert(booking);
        if (insertResult <= 0) {
            log.error("预约记录插入失败，订单号：{}", orderNo);
            throw new BusinessException("预约记录创建失败");
        }
        log.info("预约记录创建成功，订单号：{}, 预约记录 ID: {}", orderNo, booking.getId());
        
        //4.3 构建订单对象（使用 BeanUtils 复制属性）
        Order order = new Order();
        BeanUtils.copyProperties(lockOrder, order);
        // 清除 id，让数据库自动生成新主键
        order.setId(null);
        // 设置订单状态（1:已支付）
        order.setStatus(1);
        // 设置预约记录 ID
        order.setBookingId(booking.getId());
        // 设置订单时间
        order.setOrderTime(new Date());
        // 设置支付时间
        order.setPayTime(new Date());
        // 设置修改时间
        order.setUpdatedAt(new Date());
        // 插入订单表
        int orderInsertResult = orderMapper.insert(order);
        if (orderInsertResult <= 0) {
            log.error("订单记录插入失败，订单号：{}", orderNo);
            throw new BusinessException("订单记录创建失败");
        }
        log.info("订单记录创建成功，订单号：{}, 订单记录 ID: {}", orderNo, order.getId());
        
        //5. 返回支付结果
        return orderInsertResult;
    }
}
