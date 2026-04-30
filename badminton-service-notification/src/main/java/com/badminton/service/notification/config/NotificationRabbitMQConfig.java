package com.badminton.service.notification.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RabbitMQ 队列配置
 * 定义交换机、队列和绑定关系
 */
@Configuration
public class NotificationRabbitMQConfig {
    
    /**
     * 通知交换机
     */
    @Bean
    public DirectExchange notificationExchange() {
        return new DirectExchange("notification.exchange");
    }
    
    /**
     * 评论通知队列
     */
    @Bean
    public Queue commentQueue() {
        return QueueBuilder.durable("notification.comment.queue")
                .withArgument("x-message-ttl", 86400000) // 消息过期时间24小时
                .build();
    }
    
    /**
     * 评论通知队列绑定到交换机
     */
    @Bean
    public Binding commentBinding(Queue commentQueue, DirectExchange notificationExchange) {
        return BindingBuilder.bind(commentQueue)
                .to(notificationExchange)
                .with("notification.comment");
    }
    
    /**
     * 约球加入通知队列
     */
    @Bean
    public Queue gameJoinQueue() {
        return QueueBuilder.durable("notification.game.join.queue")
                .withArgument("x-message-ttl", 86400000) // 消息过期时间24小时
                .build();
    }
    
    /**
     * 约球加入通知队列绑定
     */
    @Bean
    public Binding gameJoinBinding(Queue gameJoinQueue, DirectExchange notificationExchange) {
        return BindingBuilder.bind(gameJoinQueue)
                .to(notificationExchange)
                .with("notification.game.join");
    }
    
    /**
     * 约球退出通知队列
     */
    @Bean
    public Queue gameQuitQueue() {
        return QueueBuilder.durable("notification.game.quit.queue")
                .withArgument("x-message-ttl", 86400000)
                .build();
    }
    
    /**
     * 约球退出通知队列绑定
     */
    @Bean
    public Binding gameQuitBinding(Queue gameQuitQueue, DirectExchange notificationExchange) {
        return BindingBuilder.bind(gameQuitQueue)
                .to(notificationExchange)
                .with("notification.game.quit");
    }
    
    /**
     * 约球取消通知队列
     */
    @Bean
    public Queue gameCancelQueue() {
        return QueueBuilder.durable("notification.game.cancel.queue")
                .withArgument("x-message-ttl", 86400000)
                .build();
    }
    
    /**
     * 约球取消通知队列绑定
     */
    @Bean
    public Binding gameCancelBinding(Queue gameCancelQueue, DirectExchange notificationExchange) {
        return BindingBuilder.bind(gameCancelQueue)
                .to(notificationExchange)
                .with("notification.game.cancel");
    }
}
