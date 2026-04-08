package com.badminton.service.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.badminton.service.user.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    /**
     * 批量更新用户为离线状态
     */
    @Update("<script>" +
            "UPDATE users SET online_status = 0 " +
            "WHERE id IN " +
            "<foreach collection='userIds' item='userId' open='(' separator=',' close=')'>" +
            "#{userId}" +
            "</foreach>" +
            "</script>")
    int batchUpdateOffline(@Param("userIds") List<Long> userIds);

    /**
     * 查询心跳超时的在线用户
     */
    List<User> selectTimeoutOnlineUsers(@Param("timeoutTime") LocalDateTime timeoutTime);

    // 1. 查询用户在线状态（核心：供 Service 调用）
    @Select("SELECT online_status, last_heartbeat_time FROM users WHERE id = #{userId}")
    User selectOnlineStatusById(@Param("userId") Long userId);
    
    // 2. 更新用户在线状态（上线/下线时用）
    @Update("UPDATE users SET online_status = #{status} WHERE id = #{userId}")
    int updateOnlineStatus(@Param("userId") Long userId, @Param("status") Integer status);
    
    // 3. 更新最后心跳时间（收到心跳时用）
    @Update("UPDATE users SET last_heartbeat_time = NOW() WHERE id = #{userId}")
    int updateLastHeartbeatTime(@Param("userId") Long userId);
    
    /**
     * 清理过期用户状态（将心跳超时的在线用户设置为离线）
     * @param timeoutTime 超时时间阈值
     * @return 更新的记录数
     */
    int clearTheStatusOfExpiredUsers(@Param("timeoutTime") LocalDateTime timeoutTime);
}
