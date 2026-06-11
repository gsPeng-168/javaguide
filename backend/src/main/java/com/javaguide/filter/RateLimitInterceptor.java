package com.javaguide.filter;

import com.javaguide.config.RateLimitException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.Instant;
import java.util.concurrent.TimeUnit;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {

    private final StringRedisTemplate redisTemplate;
    
    private static final int AI_RATE_LIMIT = 5;
    private static final int AI_RATE_LIMIT_WINDOW_SECONDS = 60;

    public RateLimitInterceptor(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String requestUri = request.getRequestURI();
        
        if (isAiEndpoint(requestUri)) {
            String userId = getUserId(request);
            String key = "rate:limit:ai:" + userId + ":" + getEndpointName(requestUri);
            
            Long count = redisTemplate.opsForValue().increment(key);
            if (count == 1) {
                redisTemplate.expire(key, AI_RATE_LIMIT_WINDOW_SECONDS, TimeUnit.SECONDS);
            }
            
            if (count > AI_RATE_LIMIT) {
                String remainingTime = redisTemplate.getExpire(key, TimeUnit.SECONDS).toString();
                throw new RateLimitException("请求过于频繁，请等待 " + remainingTime + " 秒后重试");
            }
        }
        
        return true;
    }

    private boolean isAiEndpoint(String uri) {
        return uri.contains("/ai/chat") || 
               uri.contains("/ai/answer") || 
               uri.contains("/ai/explain") || 
               uri.contains("/ai/mock-interview");
    }

    private String getEndpointName(String uri) {
        if (uri.contains("/ai/chat")) return "chat";
        if (uri.contains("/ai/answer")) return "answer";
        if (uri.contains("/ai/explain")) return "explain";
        if (uri.contains("/ai/mock-interview")) return "mock-interview";
        return "unknown";
    }

    private String getUserId(HttpServletRequest request) {
        String userId = request.getHeader("X-User-Id");
        if (userId == null || userId.isEmpty()) {
            userId = request.getRemoteAddr();
        }
        return userId;
    }
}
