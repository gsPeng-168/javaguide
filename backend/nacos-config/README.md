# ============================================
# Nacos 配置文件说明
# ============================================
# 需要在 Nacos 控制台创建以下配置文件：
# 
# 1. ai-config.yaml    - AI 相关配置
# 2. common.yaml        - 公共配置（Redis、CORS 等）
#
# 配置格式：YAML
# 命名空间：DEFAULT_GROUP（或自定义）
# ============================================

# ---------- ai-config.yaml ----------
# AI 模型配置
ai:
  openai:
    api-key: sk-your-deepseek-api-key
    base-url: https://api.deepseek.com/v1
    chat:
      options:
        model: deepseek-chat
        temperature: 0.7

# ---------- common.yaml ----------
# Redis 配置
spring:
  data:
    redis:
      host: localhost
      port: 6379
      password:
      database: 0
      timeout: 3000
      lettuce:
        pool:
          max-active: 20
          max-wait: -1
          max-idle: 10
          min-idle: 2

# CORS 跨域配置
cors:
  allowed-origins:
    - http://localhost:5173
    - http://localhost:3000
    - https://your-production-domain.com
