package com.javaguide.config;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class DotenvConfig implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        ConfigurableEnvironment environment = applicationContext.getEnvironment();
        
        // 检查.env文件是否存在
        File dotenvFile = new File(".env");
        if (dotenvFile.exists()) {
            try {
                Dotenv dotenv = Dotenv.configure()
                    .ignoreIfMissing()
                    .load();
                
                Map<String, Object> dotenvMap = new HashMap<>();
                dotenv.entries().forEach(entry -> {
                    dotenvMap.put(entry.getKey(), entry.getValue());
                    // 同时设置系统环境变量，以便Spring能正确解析
                    System.setProperty(entry.getKey(), entry.getValue());
                });
                
                MapPropertySource propertySource = new MapPropertySource("dotenvProperties", dotenvMap);
                environment.getPropertySources().addFirst(propertySource);
                
                System.out.println("✅ 已从.env文件加载环境变量配置");
            } catch (Exception e) {
                System.out.println("⚠️ 加载.env文件失败: " + e.getMessage());
            }
        } else {
            System.out.println("ℹ️ 未找到.env文件，使用系统环境变量");
        }
    }
}