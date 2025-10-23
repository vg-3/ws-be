package com.dev.websocket.config.redis;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RedisMessagePublisher {

    private final StringRedisTemplate stringRedisTemplate;

    public void publish(String topic, String message) {
        stringRedisTemplate.convertAndSend(topic, message);
    }
}
