package com.badminton.service.game.service;

import com.badminton.common.core.result.PageResult;
import com.badminton.service.game.domain.dto.GameInviteListQueryDTO;
import com.badminton.service.game.domain.dto.PublishInviteDTO;
import com.badminton.service.game.domain.vo.GameInviteVO;

public interface GameService {
    /**
     * 获取约球列表（分页）
     *
     * @param gameInviteListQueryDTO 查询条件
     * @return 分页结果
     */
    PageResult<GameInviteVO> list(GameInviteListQueryDTO gameInviteListQueryDTO);

    /**
     * 获取约球详情
     *
     * @param inviteId 约球ID
     * @return 约球详情
     */
    GameInviteVO detail(String token, Long inviteId);

    /**
     * 发布约球
     *
     * @param publishInviteDTO 约球信息
     * @return 是否成功
     */
    Integer publish(String token, PublishInviteDTO publishInviteDTO);

    /**
     * 加入约球
     *
     * @param inviteId 约球ID
     * @return 是否成功
     */
    Integer join(String token, Long inviteId);

    /**
     * 取消约球
     *
     * @param inviteId 约球ID
     * @return 是否成功
     */
    Integer cancel(String token, Long inviteId);

    /**
     * 退出约球
     *
     * @param inviteId 约球 ID
     * @return 是否成功
     */
    Integer quit(String token, Long inviteId);
}
