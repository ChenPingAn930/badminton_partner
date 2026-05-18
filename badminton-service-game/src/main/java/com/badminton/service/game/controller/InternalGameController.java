package com.badminton.service.game.controller;

import com.badminton.common.core.dto.GameInfoDTO;
import com.badminton.common.core.dto.GameQueryDTO;
import com.badminton.common.core.dto.PublishGameDTO;
import com.badminton.common.core.result.PageResult;
import com.badminton.common.core.result.Result;
import com.badminton.service.game.domain.dto.GameInviteListQueryDTO;
import com.badminton.service.game.domain.dto.PublishInviteDTO;
import com.badminton.service.game.domain.vo.GameInviteVO;
import com.badminton.service.game.service.impl.GameServiceimpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 约球内部服务接口
 * 供其他微服务通过 Feign 调用
 */
@Slf4j
@RestController
@RequestMapping("/internal/game")
public class InternalGameController {
    
    @Autowired
    private GameServiceimpl gameService;
    
    /**
     * 查询约球列表
     * 
     * @param queryDTO 查询条件
     * @return 约球列表分页结果
     */
    @PostMapping("/list")
    public Result<PageResult<GameInfoDTO>> list(@RequestBody GameQueryDTO queryDTO) {
        log.info("Feign调用：查询约球列表，查询条件：{}", queryDTO);
        
        // 转换为 game-service 内部的查询 DTO
        GameInviteListQueryDTO internalQueryDTO = new GameInviteListQueryDTO();
        internalQueryDTO.setCity(queryDTO.getCityCode());
        // 如果指定了具体日期，将其作为开始和结束日期
        if (queryDTO.getGameDate() != null && !queryDTO.getGameDate().isEmpty()) {
            try {
                java.time.LocalDate date = java.time.LocalDate.parse(queryDTO.getGameDate());
                internalQueryDTO.setStartDate(date);
                internalQueryDTO.setEndDate(date);
            } catch (Exception e) {
                log.warn("日期格式解析失败: {}", queryDTO.getGameDate());
            }
        }
        internalQueryDTO.setMinLevel(queryDTO.getMinLevel());
        internalQueryDTO.setPageNum(queryDTO.getPageNum());
        internalQueryDTO.setPageSize(queryDTO.getPageSize());
        
        PageResult<GameInviteVO> result = gameService.list(internalQueryDTO);
        
        // 转换为通用 DTO
        List<GameInfoDTO> infoList = result.getRecords().stream()
                .map(this::convertToGameInfoDTO)
                .collect(Collectors.toList());
        
        PageResult<GameInfoDTO> pageInfo = PageResult.build(
                infoList,
                result.getTotal(),
                result.getPageNum(),
                result.getPageSize()
        );
        
        return Result.success(pageInfo);
    }
    
    /**
     * 根据ID查询约球详情
     * 
     * @param inviteId 约球ID
     * @return 约球详情
     */
    @GetMapping("/detail/{inviteId}")
    public Result<GameInfoDTO> detail(@PathVariable("inviteId") Long inviteId) {
        log.info("Feign调用：查询约球详情，inviteId={}", inviteId);
        
        // 注意：这里传null作为token，因为内部调用不需要认证
        GameInviteVO result = gameService.detail(null, inviteId);
        
        // 转换为通用 DTO
        GameInfoDTO infoDTO = convertToGameInfoDTO(result);
        
        return Result.success(infoDTO);
    }
    
    /**
     * 发布约球
     * 
     * @param publishDTO 约球信息
     * @return 是否成功
     */
    @PostMapping("/publish")
    public Result<Integer> publish(@RequestBody PublishGameDTO publishDTO) {
        log.info("Feign调用：发布约球，标题：{}", publishDTO.getTitle());
        
        // 转换为 game-service 内部的发布 DTO
        PublishInviteDTO internalPublishDTO = new PublishInviteDTO();
        internalPublishDTO.setTitle(publishDTO.getTitle());
        internalPublishDTO.setContent(publishDTO.getContent());
        internalPublishDTO.setGameDate(publishDTO.getGameDate());
        internalPublishDTO.setStartTime(publishDTO.getStartTime());
        internalPublishDTO.setEndTime(publishDTO.getEndTime());
        internalPublishDTO.setCourtId(publishDTO.getCourtId());
        internalPublishDTO.setMinLevel(publishDTO.getMinLevel());
        internalPublishDTO.setMaxLevel(publishDTO.getMaxLevel());
        internalPublishDTO.setMaxParticipants(publishDTO.getMaxParticipants());
        internalPublishDTO.setCoverMedia(publishDTO.getCoverMedia());
        
        // 注意：这里传null作为token，用户信息从UserContext获取
        Integer result = gameService.publish(null, internalPublishDTO);
        
        return Result.success(result);
    }
    
    /**
     * 将 GameInviteVO 转换为 GameInfoDTO
     */
    private GameInfoDTO convertToGameInfoDTO(GameInviteVO vo) {
        if (vo == null) {
            return null;
        }
        
        GameInfoDTO dto = new GameInfoDTO();
        BeanUtils.copyProperties(vo, dto);
        return dto;
    }
}
