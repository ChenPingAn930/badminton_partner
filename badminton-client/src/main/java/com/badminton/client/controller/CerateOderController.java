package com.badminton.client.controller;

import com.badminton.common.core.result.Result;
import com.badminton.service.order.domain.dto.CreateOrderDTO;
import com.badminton.service.order.domain.vo.CreateOrderResponseVO;
import com.badminton.service.order.service.impl.CerateOderServiceimpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/client/v1/order")
public class CerateOderController {
    @Autowired
    private CerateOderServiceimpl cerateOderServiceimpl;
    /**
     * 创建订单
     * /client/v1/order/create
     */
    @RequestMapping("/create")
   public Result<CreateOrderResponseVO> create(@RequestHeader("Authorization") String token,
                         @RequestBody CreateOrderDTO createOrderDTO) {
        log.info("创建订单");
        CreateOrderResponseVO responseVO = cerateOderServiceimpl.create(createOrderDTO, token);
        return Result.success("订单创建成功", responseVO);
    }
}
