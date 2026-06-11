# JavaGuide 项目启动说明

## ✅ 当前状态

### 服务已启动
- **前端**：运行在 http://localhost:3000/
- **后端**：运行在 http://localhost:8080/api
- **数据库**：H2内存数据库（JPA自动创建表结构）
- **Redis**：运行在 localhost:6379（缓存服务）

### API验证成功
后端API正常返回数据：
- `/api/knowledge` - 返回3个知识点
- `/api/interview` - 返回3道面试题

## 📋 配置信息

### DeepSeek API 配置
已配置为使用 DeepSeek API：
- API Key：`sk-5d82aa018a0449da9e7d20d1b7b738a2`
- Base URL：`https://api.deepseek.com/v1`
- 模型：`deepseek-chat`

### 数据库配置
当前使用 H2 内存数据库（便于快速启动）：
- URL：`jdbc:h2:mem:javaguide`
- H2控制台：http://localhost:8080/api/h2-console

## 🌐 访问地址

| 服务 | 地址 |
|------|------|
| 前端界面 | http://localhost:3000/ |
| 后端API | http://localhost:8080/api |
| H2控制台 | http://localhost:8080/api/h2-console |

## 🎯 功能说明

### 前端功能
1. **首页**：功能导航和统计展示
2. **知识库**：查看和管理Java知识点
3. **面试题库**：练习面试题，查看AI解析
4. **AI助手**：智能对话、知识讲解、模拟面试

### AI功能
- ✅ 智能对话：自由提问
- ✅ 知识讲解：输入主题，AI详细讲解
- ✅ 模拟面试：根据分类和难度生成面试题

## 🔧 后续配置（如需要）

### 切换到MySQL数据库
1. 编辑 `backend/src/main/resources/application.yml`
2. 修改数据源配置为MySQL
3. 创建数据库：`CREATE DATABASE javaguide CHARACTER SET utf8mb4;`
4. 重启后端服务

### Redis缓存
Redis已配置为缓存层，缓存TTL为1小时

## 📝 项目结构

```
javaguide/
├── backend/                 # 后端Spring Boot
│   ├── src/main/java/com/javaguide/
│   │   ├── controller/      # REST API控制层
│   │   ├── service/         # 业务逻辑层
│   │   ├── repository/      # 数据访问层
│   │   ├── entity/          # JPA实体
│   │   └── config/          # 配置类
│   └── pom.xml
└── frontend/                # 前端Vue 3
    ├── src/
    │   ├── views/           # 页面组件
    │   ├── router/          # 路由配置
    │   └── api/             # API接口
    └── package.json
```
