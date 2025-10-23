//package com.dev.websocket.config.redis;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.data.redis.connection.Message;
//import org.springframework.data.redis.listener.ChannelTopic;
//import org.springframework.data.redis.listener.RedisMessageListenerContainer;
//import org.springframework.messaging.simp.SimpMessagingTemplate;
//
//@Configuration
//public class RedisSubscriberConfig {
//
//    @Autowired
//    public RedisSubscriberConfig(RedisMessageListenerContainer container,
//                                 SimpMessagingTemplate messagingTemplate) {
//        container.addMessageListener((Message message, byte[] pattern) -> {
//
//            String msg = new String(message.getBody());
//
//            System.out.println("📩 Received from Redis: " + msg);
//            messagingTemplate.convertAndSend("/topic", msg);
//        }, new ChannelTopic("updates"));
//    }
//}
