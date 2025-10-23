package com.dev.websocket.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;
import reactor.core.publisher.Sinks;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Component
@Slf4j
@RequiredArgsConstructor
public class WebSocketEventListener {

    private static final String ACTIVE_USERS_KEY = "ws:activeUsers";

    private final RedisTemplate<String, Object>  redisTemplate;

    @EventListener
    public void handleWebSocketConnectListener(SessionConnectEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        String sessionId = accessor.getSessionId();
        String user = (String) Objects.requireNonNull(accessor.getSessionAttributes()).get("user");
        String outlet = (String) Objects.requireNonNull(accessor.getSessionAttributes()).get("outlet");

        if(sessionId != null){
            Map<String, Object> userData = new HashMap<>();
            userData.put("sessionId", sessionId);
            userData.put("user", user);
            userData.put("outlet", outlet);
            redisTemplate.opsForHash().put(ACTIVE_USERS_KEY, sessionId, userData);
        }


        log.info("🟢 [{}] User connected: {} Outlet: {} (sessionId={})", LocalDateTime.now(), user, outlet, sessionId);
    }

    @EventListener
    public void handleWebSocketDisconnectListener(SessionDisconnectEvent event) {
        String sessionId = event.getSessionId();
        String reason = event.getCloseStatus() != null ? event.getCloseStatus().toString() : "Unknown";
        redisTemplate.opsForHash().delete(ACTIVE_USERS_KEY, sessionId);
        log.info("🔴 [{}] Session disconnected: {} (reason={})",
                LocalDateTime.now(), sessionId, reason);
    }
}
