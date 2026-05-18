package com.cpa.badmintonserviceplatformai.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cpa.badmintonserviceplatformai.entity.ChatMessage;
import org.apache.ibatis.annotations.Mapper;

/**
 * 聊天消息Mapper接口
 * 继承MyBatis-Plus的BaseMapper，自动获得CRUD方法
 */
@Mapper
public interface ChatMessageMapper extends BaseMapper<ChatMessage> {
}
