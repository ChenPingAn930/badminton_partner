package com.badminton.service.order.service.impl;

import com.badminton.common.security.util.UserQueryUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.badminton.common.core.exception.BusinessException;
import com.badminton.common.database.entity.CourtBooking;
import com.badminton.common.database.entity.CourtBookingLock;
import com.badminton.common.core.dto.UserDTO;
import com.badminton.common.database.mapper.CourtBookingMapper;
import com.badminton.common.database.mapper.CourtBookingLockMapper;
import com.badminton.service.order.domain.vo.CancelOrderResponseVO;
import com.badminton.service.order.entity.Order;
import com.badminton.service.order.mapper.OrderMapper;
import com.badminton.service.order.service.OrderCancelService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

/**
 * 订单取消服务实现
 */
@Slf4j
@Service
public class OrderCancelServiceImpl implements OrderCancelService {
    
    @Autowired
    private CourtBookingLockMapper courtBookingLockMapper;

    @Autowired
    private UserQueryUtil userQueryUtil;
    
    @Autowired
    private CourtBookingMapper courtBookingMapper;
    
    @Autowired
    private OrderMapper orderMapper;
    
    /**
     * 取消订单
     *
     * @param orderNo 订单号
     * @param token 用户登录令牌
     * @return 取消订单响应信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public CancelOrderResponseVO cancel(String orderNo, String token) {
        log.info("开始取消订单，订单号：{}", orderNo);
        
        //1. 校验参数是否为空
        if (StringUtils.isEmpty(orderNo)) {
            log.error("参数错误，订单号：{}", orderNo);
            throw new BusinessException("订单号不能为空");
        }
        
        //✅ 从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        
        //3. 查询锁单记录
        LambdaQueryWrapper<CourtBookingLock> lockWrapper = new LambdaQueryWrapper<>();
        lockWrapper.eq(CourtBookingLock::getOrderNo, orderNo);
        lockWrapper.eq(CourtBookingLock::getUserId, user.getId());
        CourtBookingLock lockOrder = courtBookingLockMapper.selectOne(lockWrapper);
        if (lockOrder == null) {
            log.error("订单不存在，订单号：{}", orderNo);
            throw new BusinessException("订单不存在");
        }
        
        //4. 检查订单状态，只有预约中的记录才能取消
        if ( 2 == lockOrder.getStatus()) {
            log.error("订单状态不允许取消，订单号：{}, 当前状态：{}", orderNo, lockOrder.getStatus());
            throw new BusinessException("订单状态不允许取消");
        }
        
        //5. 修改锁单状态为已取消（2）
        lockOrder.setStatus(2);
        int lockUpdateResult = courtBookingLockMapper.updateById(lockOrder);
        if (lockUpdateResult <= 0) {
            log.error("锁单状态更新失败，订单号：{}", orderNo);
            throw new BusinessException("取消订单失败");
        }
        log.info("锁单状态已更新，订单号：{}, 新状态：{}", orderNo, lockOrder.getStatus());
        
        //6. 查询并修改预约表状态（如果存在）
        // 使用订单号关联的预约记录，确保唯一性
        LambdaQueryWrapper<CourtBooking> bookingWrapper = new LambdaQueryWrapper<>();
        bookingWrapper.eq(CourtBooking::getOrderNo, orderNo);
        CourtBooking booking = courtBookingMapper.selectOne(bookingWrapper);
        if (booking != null) {
            booking.setStatus(2); // 2:已取消
            int bookingUpdateResult = courtBookingMapper.updateById(booking);
            if (bookingUpdateResult <= 0) {
                log.error("预约记录状态更新失败，订单号：{}", orderNo);
                throw new BusinessException("取消订单失败");
            }
            log.info("预约记录状态已更新，订单号：{}, 新状态：{}", orderNo, booking.getStatus());
        } else {
            log.info("未找到对应的预约记录，订单号：{}", orderNo);
        }
        
        //7. 查询并修改订单表状态（如果存在）
        LambdaQueryWrapper<Order> orderWrapper = new LambdaQueryWrapper<>();
        orderWrapper.eq(Order::getOrderNo, orderNo);
        orderWrapper.eq(Order::getUserId, user.getId());
        Order order = orderMapper.selectOne(orderWrapper);
        if (order != null) {
            order.setStatus(3); // 3:已取消
            order.setCancelTime(new Date());
            int orderUpdateResult = orderMapper.updateById(order);
            if (orderUpdateResult <= 0) {
                log.error("订单记录状态更新失败，订单号：{}", orderNo);
                throw new BusinessException("取消订单失败");
            }
            log.info("订单记录状态已更新，订单号：{}, 新状态：{}", orderNo, order.getStatus());
        } else {
            log.info("未找到对应的订单记录，订单号：{}", orderNo);
        }
        
        //8. 构建响应 VO
        CancelOrderResponseVO responseVO = new CancelOrderResponseVO();
        responseVO.setOrderNo(orderNo);
        responseVO.setStatus(3);
        
        log.info("订单取消成功，订单号：{}", orderNo);
        return responseVO;
    }
}
