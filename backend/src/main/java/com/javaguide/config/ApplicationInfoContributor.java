package com.javaguide.config;

import org.springframework.boot.actuate.info.Info;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Component
public class ApplicationInfoContributor implements InfoContributor {

    @Override
    public void contribute(Info.Builder builder) {
        Map<String, Object> details = new HashMap<>();
        details.put("name", "JavaGuide Backend");
        details.put("description", "Java知识学习与面试平台后端服务");
        details.put("version", "1.0.0");
        details.put("startTime", Instant.now().toString());
        details.put("maintainer", "JavaGuide Team");
        details.put("features", new String[]{
            "知识库管理",
            "面试题库",
            "AI 智能助手",
            "用户认证",
            "Redis 缓存",
            "RESTful API"
        });
        builder.withDetail("javaguide", details);
    }
}
