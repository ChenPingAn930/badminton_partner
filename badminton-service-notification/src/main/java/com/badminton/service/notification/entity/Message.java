package com.badminton.service.notification.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("messages") // 对应数据库的messages表
public class Message {
    @TableId(type = IdType.AUTO)
    private Long id;             // 消息ID
    private Long userId;         // 接收用户ID
    private Integer type;        // 消息类型（2=约球通知）
    private String title;        // 消息标题
    private String content;      // 消息内容
    private Long relatedId;      // 关联业务ID（如约球ID）
    private String relatedType;  // 关联业务类型（如 game_cancel）
    private Integer isRead;      // 是否已读（0=未读，1=已读）
    
    // 创建时间（数据库有此字段，使用自动填充）
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt; // 创建时间
    
    // 更新时间（数据库有此字段，使用自动填充）
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt; // 更新时间
}
