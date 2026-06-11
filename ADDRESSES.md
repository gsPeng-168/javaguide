# JavaGuide 项目地址文档

## 服务地址

### 后端服务
| 功能 | 地址 |
|------|------|
| API 基础地址 | http://localhost:8081/api |
| 健康检查 | http://localhost:8081/api/actuator/health |
| Swagger UI | http://localhost:8081/api/swagger-ui.html |
| OpenAPI JSON | http://localhost:8081/api/v3/api-docs |
| Actuator 信息 | http://localhost:8081/api/actuator/info |
| Actuator 指标 | http://localhost:8081/api/actuator/metrics |
| Actuator 日志 | http://localhost:8081/api/actuator/loggers |
| Actuator Bean | http://localhost:8081/api/actuator/beans |

### 前端服务
| 功能 | 地址 |
|------|------|
| 前端首页 | http://localhost:5173 |
| 登录页面 | http://localhost:5173/login |

### Nacos 配置中心
| 功能 | 地址 |
|------|------|
| Nacos 控制台 | http://localhost:8080/ |
| Nacos API | http://localhost:8848/nacos/v3/ |
| 健康检查 | http://localhost:8848/nacos/v3/console/health/readiness |

**默认用户名**: `nacos`
**默认密码**: `nacos`

## 环境说明

- **Spring Boot 版本**: 3.2.4
- **Java 版本**: 17
- **MySQL 版本**: 9.4.0
- **Redis 版本**: 8.2.1
- **Nacos 版本**: 3.0.3

## 端口分配

| 服务 | 端口 |
|------|------|
| Spring Boot 应用 | 8081 |
| Nacos API | 8848 |
| Nacos 控制台 | 8080 |
| 前端 (Vite) | 5173 |
| MySQL | 3306 |
| Redis | 6379 |

## API 端点

### 认证相关
| 方法 | 路径 | 描述 |
|------|------|------|
| POST | /api/auth/login | 用户登录 |
| POST | /api/auth/register | 用户注册 |
| GET | /api/auth/currentUser | 获取当前用户 |

### 知识库
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/knowledge | 获取知识列表 |
| POST | /api/knowledge | 创建知识 |
| GET | /api/knowledge/{id} | 获取知识详情 |

### 面试题库
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/interview/questions | 获取面试题列表 |
| POST | /api/interview/questions | 创建面试题 |

### AI 助手
| 方法 | 路径 | 描述 |
|------|------|------|
| POST | /api/ai/chat | AI 聊天 |

## 配置中心 (Nacos)

所有配置文件存储在 Nacos 中：

- **javaguide-backend.yaml**: 主应用配置
- **common.yaml**: Redis、CORS 公共配置
- **ai-config.yaml**: AI 模型配置

修改 Nacos 配置后，应用会自动刷新。
