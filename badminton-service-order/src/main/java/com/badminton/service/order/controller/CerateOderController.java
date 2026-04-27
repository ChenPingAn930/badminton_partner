package com.badminton.service.order.controller;

import com.badminton.common.core.result.Result;
import com.badminton.service.order.domain.dto.CreateOrderDTO;
import com.badminton.service.order.domain.dto.OrderListQueryDTO;
import com.badminton.service.order.domain.dto.PayOrderDTO;
import com.badminton.service.order.domain.vo.CancelOrderResponseVO;
import com.badminton.service.order.domain.vo.CreateOrderResponseVO;
import com.badminton.service.order.domain.vo.OrderDetailVO;
import com.badminton.service.order.service.OrderCancelService;
import com.badminton.service.order.service.OrderCreateService;
import com.badminton.service.order.service.OrderPayService;
import com.badminton.service.order.service.OrderQueryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequestMapping("/client/v1/order")
class OrderController {
    
    @Autowired
    private OrderCreateService orderCreateService;
    
    @Autowired
    private OrderPayService orderPayService;
    
    @Autowired
    private OrderCancelService orderCancelService;
    
    @Autowired
    private OrderQueryService orderQueryService;
    /**
     * 创建订单
     * /client/v1/order/create
     */
    @RequestMapping("/create")
   public Result<CreateOrderResponseVO> create(@RequestHeader("Authorization") String token,
                         @RequestBody CreateOrderDTO createOrderDTO) throws InterruptedException {
        log.info("创建订单");
        CreateOrderResponseVO responseVO = orderCreateService.create(createOrderDTO, token);
        return Result.success("订单创建成功", responseVO);
    }
    /**
     * 支付订单
     * /client/v1/order/pay/{orderNo}
     */
    @RequestMapping("/pay/{orderNo}")
    public Result pay(@RequestHeader("Authorization") String token,
                     @PathVariable String orderNo,
                    @RequestBody PayOrderDTO payOrderDTO) {
        log.info("支付订单");
        Integer pay = orderPayService.pay(orderNo, payOrderDTO, token);
        return Result.success("支付成功", pay);
    }
    
    /**
     * 取消订单
     * /client/v1/order/cancel/{orderNo}
     */
    @PostMapping("/cancel/{orderNo}")
    public Result<CancelOrderResponseVO> cancel(@RequestHeader("Authorization") String token,
                                                 @PathVariable String orderNo) {
        log.info("取消订单，订单号：{}", orderNo);
        CancelOrderResponseVO responseVO = orderCancelService.cancel(orderNo, token);
        return Result.success("取消成功", responseVO);
    }
    
    /**
     * 订单列表
     * /client/v1/order/list
     */
    @GetMapping("/list")
    public Result list(@RequestHeader("Authorization") String token,
                      @ModelAttribute OrderListQueryDTO queryDTO) {
        log.info("获取订单列表，查询条件：{}", queryDTO);
        return Result.success("获取订单列表成功", orderQueryService.list(token, queryDTO));
    }
    
    /**
     * 订单详情
     * /client/v1/order/{orderNo}
     */
    @GetMapping("/{orderNo}")
    public Result<OrderDetailVO> detail(@RequestHeader("Authorization") String token,
                                        @PathVariable String orderNo) {
        log.info("获取订单详情，订单号：{}", orderNo);
        OrderDetailVO vo = orderQueryService.detail(orderNo, token);
        return Result.success("操作成功", vo);
    }
}
