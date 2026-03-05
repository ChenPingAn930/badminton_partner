package com.badminton.service.notification.mapper;

import com.badminton.service.notification.entity.Message;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository // 标记为数据库层组件，Spring自动识别
public interface MessageMapper extends BaseMapper<Message> {
    // 1. 基础插入（新增消息，步骤3核心用）
    // 注：BaseMapper已自带insert方法，这里可省略，直接用父类方法

    // 2. 扩展：查询用户未读消息（用户上线拉取用）
    @Select("SELECT * FROM messages WHERE user_id = #{userId} AND is_read = 0 ORDER BY created_at DESC")
    List<Message> selectUnreadByUserId(@Param("userId") Long userId);

    // 3. 扩展：标记消息已读
    @Select("UPDATE messages SET is_read = 1 WHERE id = #{messageId} AND user_id = #{userId}")
    int markMessageRead(@Param("userId") Long userId, @Param("messageId") Long messageId);
}
