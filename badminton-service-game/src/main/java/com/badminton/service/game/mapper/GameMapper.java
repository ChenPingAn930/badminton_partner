package com.badminton.service.game.mapper;

import com.badminton.service.game.entity.GameComment;
import com.badminton.service.game.entity.GameInvite;
import com.badminton.service.game.entity.GameParticipant;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface GameMapper extends BaseMapper<GameInvite> {

    //加入约球 - 返回受影响的行数
    Integer join(@Param("inviteId") Long inviteId, @Param("userId") Long userId);

    //退出约球 - 使用行锁防止并发问题
    Integer quit(@Param("inviteId") Long inviteId, @Param("userId") Long userId);
    
    //重置参与人数为 0（取消约球时使用）- 带行锁保护
    Integer resetParticipantCount(@Param("inviteId") Long inviteId);
    
    /**
     * 联合查询用户加入的约球列表（使用 selectCount 先查总数）
     * @param userId 用户 ID
     * @param status 约球状态（可选）
     * @return 约球数量
     */
    Integer countJoinedGamesByUserId(
        @Param("userId") Long userId,
        @Param("status") Integer status
    );
    
    /**
     * 联合查询用户加入的约球列表（分页查询数据）
     * @param offset 偏移量
     * @param limit 每页大小
     * @param userId 用户 ID
     * @param status 约球状态（可选）
     * @return 约球列表
     */
    List<GameInvite> selectJoinedGamesByUserId(
        @Param("offset") int offset,
        @Param("limit") int limit,
        @Param("userId") Long userId,
        @Param("status") Integer status
    );
    
    /**
     * 查询有效的约球列表（状态为进行中且未过期）
     * @param page 分页参数
     * @param minLevel 最低等级要求
     * @param province 省份
     * @param city 城市
     * @param district 区县
     * @param startDate 开始日期（可选）
     * @param endDate 结束日期（可选）
     * @param currentDate 当前日期（用于判断是否过期）
     * @return 分页结果
     */
    Page<GameInvite> selectActiveGames(
        @Param("page") Page<GameInvite> page,
        @Param("minLevel") Integer minLevel,
        @Param("province") String province,
        @Param("city") String city,
        @Param("district") String district,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate,
        @Param("currentDate") LocalDate currentDate
    );

}
