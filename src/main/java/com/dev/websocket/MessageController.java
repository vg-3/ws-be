package com.dev.websocket;

import com.dev.websocket.config.redis.RedisMessagePublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class MessageController {

    private final RedisMessagePublisher redisMessagePublisher;


    @MessageMapping("/message/{outlet}")
    public void handleMessage(@DestinationVariable String outlet, String message) {
        System.out.println("📥 Received from frontend: " + message);
        redisMessagePublisher.publish(outlet, message);
    }
}
