package com.javaguide.service;

import com.javaguide.config.TokenRefreshException;
import com.javaguide.util.TokenUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class TokenService {

    private final TokenUtil tokenUtil;
    private final StringRedisTemplate redisTemplate;

    @Value("${jwt.refresh-expire-time:604800000}")
    private long refreshExpireTime;

    private static final String BLACKLIST_PREFIX = "token:blacklist:";
    private static final String REFRESH_TOKEN_PREFIX = "token:refresh:";

    public TokenService(TokenUtil tokenUtil, StringRedisTemplate redisTemplate) {
        this.tokenUtil = tokenUtil;
        this.redisTemplate = redisTemplate;
    }

    public Map<String, Object> refreshToken(String refreshToken) {
        String username = getUsernameFromRefreshToken(refreshToken);
        
        String storedRefreshToken = redisTemplate.opsForValue().get(REFRESH_TOKEN_PREFIX + username);
        if (storedRefreshToken == null || !storedRefreshToken.equals(refreshToken)) {
            throw new TokenRefreshException("无效的刷新令牌");
        }

        revokeRefreshToken(username);

        String newAccessToken = tokenUtil.generateToken(username);
        String newRefreshToken = generateRefreshToken(username);

        Map<String, Object> response = new HashMap<>();
        response.put("token", newAccessToken);
        response.put("refreshToken", newRefreshToken);

        return response;
    }

    public String generateRefreshToken(String username) {
        String refreshToken = UUID.randomUUID().toString().replace("-", "");
        redisTemplate.opsForValue().set(
                REFRESH_TOKEN_PREFIX + username,
                refreshToken,
                refreshExpireTime,
                TimeUnit.MILLISECONDS
        );
        return refreshToken;
    }

    public void revokeRefreshToken(String username) {
        redisTemplate.delete(REFRESH_TOKEN_PREFIX + username);
    }

    public void addToBlacklist(String token) {
        long expireTime = tokenUtil.extractExpiration(token).getTime() - System.currentTimeMillis();
        if (expireTime > 0) {
            redisTemplate.opsForValue().set(
                    BLACKLIST_PREFIX + token,
                    "true",
                    expireTime,
                    TimeUnit.MILLISECONDS
            );
        }
    }

    public boolean isBlacklisted(String token) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(BLACKLIST_PREFIX + token));
    }

    public void logout(String username, String accessToken) {
        addToBlacklist(accessToken);
        revokeRefreshToken(username);
    }

    private String getUsernameFromRefreshToken(String refreshToken) {
        var keys = redisTemplate.keys(REFRESH_TOKEN_PREFIX + "*");
        if (keys != null) {
            for (String key : keys) {
                String storedToken = redisTemplate.opsForValue().get(key);
                if (refreshToken.equals(storedToken)) {
                    return key.substring(REFRESH_TOKEN_PREFIX.length());
                }
            }
        }
        throw new TokenRefreshException("刷新令牌不存在");
    }
}
