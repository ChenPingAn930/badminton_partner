package com.badminton.service.order.service.impl;

import com.badminton.common.core.result.PageResult;
import com.badminton.common.core.dto.UserDTO;
import com.badminton.service.order.entity.CourtBookingLock;
import com.badminton.common.security.jwt.JwtUtil;
import com.badminton.common.security.util.UserQueryUtil;
import com.badminton.common.core.feign.CourtFeignClient;
import com.badminton.common.core.dto.CourtDTO;
import com.badminton.common.core.dto.CourtCourtDTO;
import com.badminton.service.order.mapper.CourtBookingLockMapper;
import com.badminton.service.order.domain.dto.OrderListQueryDTO;
import com.badminton.service.order.domain.vo.OrderDetailVO;
import com.badminton.service.order.domain.vo.OrderItemVO;
import com.badminton.service.order.entity.Order;
import com.badminton.service.order.mapper.OrderMapper;
import com.badminton.service.order.service.OrderQueryService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * 订单查询服务实现类
 */
@Slf4j
@Service
public class OrderQueryServiceImpl implements OrderQueryService {
    
    @Autowired
    private OrderMapper orderMapper;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private CourtBookingLockMapper courtBookingLockMapper;
    
    @Autowired
    private UserQueryUtil userQueryUtil;
    
    @Autowired
    private CourtFeignClient courtFeignClient;
    
    /**
     * 获取订单列表（分页）
     *
     * @param token 用户令牌
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    @Override
    public PageResult<OrderItemVO> list(String token, OrderListQueryDTO queryDTO) {
        log.info("开始查询订单列表，查询条件：{}", queryDTO);
        
        // ✅ 从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
        
        // 2. 设置默认分页参数
        int pageNum = queryDTO.getPageNum() != null ? queryDTO.getPageNum() : 1;
        int pageSize = queryDTO.getPageSize() != null ? queryDTO.getPageSize() : 10;
        
        // 3. 构建 VO 列表
        List<OrderItemVO> voList = new ArrayList<>();
        
        // 4. 根据 status 参数决定查询哪些表
        Integer status = queryDTO.getStatus();
        
        if (status == null) {
            // === 不传 status：查询所有状态的订单（多表查询） ===
            log.info("未传入 status 参数，查询所有状态的订单");
            
            // 4.1 查询待支付订单（从锁单表）
            LambdaQueryWrapper<CourtBookingLock> lockWrapper = new LambdaQueryWrapper<>();
            lockWrapper.eq(CourtBookingLock::getUserId, user.getId())
//                      .eq(CourtBookingLock::getStatus, 0); // 状态 0:待支付
                    .in(CourtBookingLock::getStatus, 0, 2); // 0:待支付 2:已取消
            List<CourtBookingLock> locks = courtBookingLockMapper.selectList(lockWrapper);
            log.info("查询到 {} 条待支付锁单记录", locks.size());
            
            // 转换为 VO
            for (CourtBookingLock lock : locks) {
                OrderItemVO vo = convertLockToVO(lock);
                if (vo != null) {
                    voList.add(vo);
                }
            }
            
            // 4.2 查询已支付/已取消/已退款订单（从订单表）
            LambdaQueryWrapper<Order> orderWrapper = new LambdaQueryWrapper<>();
            orderWrapper.eq(Order::getUserId, user.getId())
                       .in(Order::getStatus, 1, 2, 3, 4); // 1:已支付 2:已取消 3:已退款 4:已完成
            orderWrapper.orderByDesc(Order::getOrderTime);
            
            Page<Order> page = new Page<>(pageNum, pageSize);
            Page<Order> resultPage = orderMapper.selectPage(page, orderWrapper);
            
            for (Order order : resultPage.getRecords()) {
                OrderItemVO vo = convertOrderToVO(order);
                if (vo != null) {
                    voList.add(vo);
                }
            }
            
        } else if (status == 0) {
            // === status=0：只查询待支付订单（从锁单表） ===
            log.info("查询待支付订单（status=0）");
            
            LambdaQueryWrapper<CourtBookingLock> lockWrapper = new LambdaQueryWrapper<>();
            lockWrapper.eq(CourtBookingLock::getUserId, user.getId())
                      .eq(CourtBookingLock::getStatus, 0); // 状态 0:待支付
            
            List<CourtBookingLock> locks = courtBookingLockMapper.selectList(lockWrapper);
            log.info("查询到 {} 条待支付锁单记录", locks.size());
            
            for (CourtBookingLock lock : locks) {
                OrderItemVO vo = convertLockToVO(lock);
                if (vo != null) {
                    voList.add(vo);
                }
            }
            
        } else {
            // === status=1/2/3/4：查询已支付/已取消/已退款/已完成订单（从订单表） ===
            log.info("查询已完成订单（status={})", status);
                        
            // 前端和数据库使用相同的状态码：0-待支付 1-已支付 2-已取消 3-已退款 4-已完成
            LambdaQueryWrapper<Order> orderWrapper = new LambdaQueryWrapper<>();
            orderWrapper.eq(Order::getUserId, user.getId());
                        
            // 设置查询状态
            if (status != null) {
                orderWrapper.eq(Order::getStatus, status);
            }
            
            orderWrapper.orderByDesc(Order::getOrderTime);
            
            Page<Order> page = new Page<>(pageNum, pageSize);
            Page<Order> resultPage = orderMapper.selectPage(page, orderWrapper);
            
            for (Order order : resultPage.getRecords()) {
                OrderItemVO vo = convertOrderToVO(order);
                if (vo != null) {
                    voList.add(vo);
                }
            }
        }
        
        // 5. 构建分页结果返回
        return PageResult.build(voList, (long) voList.size(), pageNum, pageSize);
    }
    
    /**
     * 将 CourtBookingLock 转换为 OrderItemVO
     */
    private OrderItemVO convertLockToVO(CourtBookingLock lock) {
        try {
            OrderItemVO vo = new OrderItemVO();
            vo.setOrderNo(lock.getOrderNo());
            // vo.setCourtCourtId(lock.getCourtCourtId()); // OrderItemVO 中没有这个字段
            vo.setBookingDate(lock.getBookingDate());
            vo.setStartTime(lock.getStartTime());
            vo.setEndTime(lock.getEndTime());
            vo.setTotalPrice(lock.getTotalPrice()); // 直接设置 BigDecimal 类型
            // 直接使用数据库的状态值（0:待支付 2:已取消）
            vo.setStatus(lock.getStatus());
            vo.setOrderTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(lock.getLockTime()));
            // payTime 为空，表示未支付
            
            // 补充场地信息
            fillCourtInfo(vo, lock.getCourtCourtId());
                            
            return vo;
        } catch (Exception e) {
            log.error("转换锁单记录失败，锁单 ID: {}", lock.getId(), e);
            return null;
        }
    }
    
    /**
     * 将 Order 转换为 OrderItemVO
     */
    private OrderItemVO convertOrderToVO(Order order) {
        try {
            OrderItemVO vo = new OrderItemVO();
            BeanUtils.copyProperties(order, vo);
            
            // 前端和数据库使用相同的状态码，无需转换
            // 0-待支付 1-已支付 2-已取消 3-已退款 4-已完成
            if (order.getStatus() != null) {
                vo.setStatus(order.getStatus());
            }
            
            // 格式化日期时间字段
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            if (order.getOrderTime() != null) {
                vo.setOrderTime(sdf.format(order.getOrderTime()));
            }
            if (order.getPayTime() != null) {
                vo.setPayTime(sdf.format(order.getPayTime()));
            }
            
            // 补充场地信息
            fillCourtInfo(vo, order.getCourtCourtId());
            
            return vo;
        } catch (Exception e) {
            log.error("转换订单记录失败，订单 ID: {}", order.getId(), e);
            return null;
        }
    }
    
    /**
     * 填充场地信息（用于 OrderItemVO）
     */
    private void fillCourtInfo(OrderItemVO vo, Long courtCourtId) {
        if (courtCourtId == null) {
            return;
        }
        
        // 通过 Feign 调用查询场地信息
        CourtCourtDTO courtCourtDTO = courtFeignClient.getCourtCourtById(courtCourtId);
        if (courtCourtDTO != null) {
            vo.setCourtNumber(courtCourtDTO.getCourtNumber());
            
            // 通过 Feign 调用查询球馆信息
            CourtDTO courtDTO = courtFeignClient.getCourtById(courtCourtDTO.getCourtId());
            if (courtDTO != null) {
                vo.setCourtName(courtDTO.getName());
            }
        }
    }
    
    /**
     * 填充场地信息（用于 OrderDetailVO）
     */
    private void fillCourtInfoForDetail(OrderDetailVO vo, Long courtCourtId) {
        if (courtCourtId == null) {
            return;
        }
        
        // 通过 Feign 调用查询场地信息
        CourtCourtDTO courtCourtDTO = courtFeignClient.getCourtCourtById(courtCourtId);
        if (courtCourtDTO != null) {
            vo.setCourtNumber(courtCourtDTO.getCourtNumber());
            
            // 通过 Feign 调用查询球馆信息
            CourtDTO courtDTO = courtFeignClient.getCourtById(courtCourtDTO.getCourtId());
            if (courtDTO != null) {
                vo.setCourtName(courtDTO.getName());
            }
        }
    }
    
    /**
     * 获取订单详情
     *
     * @param orderNo 订单号
     * @param token 用户令牌
     * @return 订单详情
     */
    @Override
    public OrderDetailVO detail(String orderNo, String token) {
        log.info("开始查询订单详情，订单号：{}", orderNo);
            
        // ✅ 从 UserContext 获取用户信息
        UserDTO user = userQueryUtil.getCurrentUser();
        log.info("从上下文获取用户信息：userKey={}, userId={}", user.getUserKey(), user.getId());
            
        // 2. 先尝试从订单表查询
        LambdaQueryWrapper<Order> orderWrapper = new LambdaQueryWrapper<>();
        orderWrapper.eq(Order::getOrderNo, orderNo)
                   .eq(Order::getUserId, user.getId());
        log.info("订单表查询开始，UserId：{}, getOrderNo：{}", user.getId(), orderNo);
        Order order = orderMapper.selectOne(orderWrapper);
        log.info("订单表查询完成，订单：{}", order);
            
        if (order != null) {
            // === 情况 1: 已支付订单（从 order 表查询） ===
            log.info("从订单表查询到订单，订单号：{}", orderNo);
            return convertOrderToDetailVO(order);
        } else {
            // === 情况 2: 未支付订单（从 court_booking_locks 表查询） ===
            log.info("订单表未查询到，尝试从锁单表查询，订单号：{}", orderNo);
                
            LambdaQueryWrapper<CourtBookingLock> lockWrapper = new LambdaQueryWrapper<>();
            lockWrapper.eq(CourtBookingLock::getOrderNo, orderNo)
                      .eq(CourtBookingLock::getUserId, user.getId());
            log.info("锁单表查询开始，UserId：{}, getOrderNo：{}", user.getId(), orderNo);
            CourtBookingLock lock = courtBookingLockMapper.selectOne(lockWrapper);
            if (lock == null) {
                log.error("订单不存在或不属于该用户，订单号：{}", orderNo);
                throw new RuntimeException("订单不存在或不属于该用户");
            }
                
            log.info("从锁单表查询到订单，订单号：{}", orderNo);
            return convertLockToDetailVO(lock);
        }
    }
        
    /**
     * 将 Order 转换为 OrderDetailVO
     */
    private OrderDetailVO convertOrderToDetailVO(Order order) {
        try {
            OrderDetailVO vo = new OrderDetailVO();
            BeanUtils.copyProperties(order, vo);
                
            // 前端和数据库使用相同的状态码，无需转换
            // 0-待支付 1-已支付 2-已取消 3-已退款 4-已完成
            if (order.getStatus() != null) {
                vo.setStatus(order.getStatus());
            }
                
            // 补充场地信息
            fillCourtInfoForDetail(vo, order.getCourtCourtId());
                
            // 格式化日期时间字段
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            if (order.getOrderTime() != null) {
                vo.setOrderTime(sdf.format(order.getOrderTime()));
            }
            if (order.getPayTime() != null) {
                vo.setPayTime(sdf.format(order.getPayTime()));
            }
                
            return vo;
        } catch (Exception e) {
            log.error("转换订单记录失败，订单 ID: {}", order.getId(), e);
            return null;
        }
    }
        
    /**
     * 将 CourtBookingLock 转换为 OrderDetailVO
     */
    private OrderDetailVO convertLockToDetailVO(CourtBookingLock lock) {
        try {
            OrderDetailVO vo = new OrderDetailVO();
            vo.setOrderNo(lock.getOrderNo());
            vo.setCourtCourtId(lock.getCourtCourtId());
            vo.setBookingDate(lock.getBookingDate());
            vo.setStartTime(lock.getStartTime());
            vo.setEndTime(lock.getEndTime());
            vo.setTotalPrice(lock.getTotalPrice());
            log.info("获取的订单状态：{}", lock.getStatus());
            // 直接使用数据库的状态值（0:待支付 2:已取消）
            vo.setStatus(lock.getStatus());

            vo.setOrderTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(lock.getLockTime()));
            // payTime 为空，表示未支付
            // 补充场地信息
            fillCourtInfoForDetail(vo, lock.getCourtCourtId());
            log.info("响应的订单状态:", vo.getStatus());
            return vo;
        } catch (Exception e) {
            log.error("转换锁单记录失败，锁单 ID: {}", lock.getId(), e);
            return null;
        }
    }
}
