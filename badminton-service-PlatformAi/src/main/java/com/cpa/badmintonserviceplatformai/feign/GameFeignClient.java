package com.cpa.badmintonserviceplatformai.feign;

import com.badminton.common.core.dto.GameInfoDTO;
import com.badminton.common.core.dto.GameQueryDTO;
import com.badminton.common.core.dto.PublishGameDTO;
import com.badminton.common.core.result.PageResult;
import com.badminton.common.core.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 约球服务 Feign 客户端
 * 用于AI工具调用，查询和发布约球
 */
@FeignClient(name = "game-service", path = "/internal/game", contextId = "aiGameFeignClient")
public interface GameFeignClient {

    /**
     * 查询约球列表
     *
     * @param queryDTO 查询条件
     * @return 约球列表分页结果
     */
    @PostMapping("/list")
    Result<PageResult<GameInfoDTO>> list(@RequestBody GameQueryDTO queryDTO);

    /**
     * 根据ID查询约球详情
     *
     * @param inviteId 约球ID
     * @return 约球详情
     */
    @GetMapping("/detail/{inviteId}")
    Result<GameInfoDTO> detail(@PathVariable("inviteId") Long inviteId);

    /**
     * 发布约球
     *
     * @param publishDTO 约球信息
     * @return 是否成功
     */
    @PostMapping("/publish")
    Result<Integer> publish(@RequestBody PublishGameDTO publishDTO);
}
