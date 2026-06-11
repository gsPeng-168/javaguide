# Java知识学习与面试平台

一个集成AI智能助手的Java学习和面试准备平台，包含知识库、面试题库和AI答疑功能。

## 技术栈

### 后端
- **框架**: Spring Boot 3.2.x
- **数据库**: MySQL 8.0+
- **缓存**: Redis 7.0+
- **ORM**: Spring Data JPA
- **安全**: Spring Security + JWT
- **配置中心**: Nacos

### 前端
- **框架**: Vue 3 + Vite
- **UI组件**: Element Plus
- **状态管理**: Pinia
- **路由**: Vue Router
- **HTTP客户端**: Axios

## 功能特性

- 📚 **知识库**: 系统学习Java相关知识，包含基础、框架、数据库等内容
- 💼 **面试题库**: 海量面试真题，按难度和分类筛选
- 🤖 **AI助手**: 智能问答、题目解析、模拟面试
- 🔐 **用户认证**: JWT令牌认证，支持登录注册
- 📊 **数据统计**: 首页展示知识点和题目数量统计
- 📱 **响应式设计**: 支持多种屏幕尺寸

## 快速开始

### 环境要求

- JDK 21+
- Node.js 18+
- MySQL 8.0+
- Redis 7.0+

### 后端启动

1. 创建数据库并导入初始数据

```sql
CREATE DATABASE IF NOT EXISTS javaguide CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE javaguide;
SOURCE backend/init.sql;
```

2. 配置环境变量

在 `backend` 目录下创建 `.env` 文件：

```env
# 数据库配置
DB_HOST=localhost
DB_PORT=3306
DB_NAME=javaguide
DB_USERNAME=your_username
DB_PASSWORD=your_password

# Redis配置
REDIS_HOST=localhost
REDIS_PORT=6379
REDIS_PASSWORD=

# JWT配置
JWT_SECRET=your_jwt_secret_key_here
JWT_EXPIRE=86400000

# AI配置（可选）
OPENAI_API_KEY=your_openai_api_key
```

3. 启动后端服务

```bash
cd backend
mvn spring-boot:run
```

后端服务默认运行在 http://localhost:8081

### 前端启动

```bash
cd frontend
npm install
npm run dev
```

前端服务默认运行在 http://localhost:3000

### 默认账号

```
用户名: admin
密码: admin123
```

## 项目结构

```
javaguide/
├── backend/                    # 后端代码
│   ├── src/main/java/com/javaguide/
│   │   ├── controller/         # REST API控制层
│   │   ├── service/            # 业务逻辑层
│   │   ├── repository/         # 数据访问层
│   │   ├── entity/             # 数据库实体
│   │   ├── dto/                # 数据传输对象
│   │   ├── config/             # 配置类
│   │   ├── filter/             # 过滤器
│   │   └── util/               # 工具类
│   ├── src/main/resources/     # 配置文件
│   └── pom.xml                 # Maven配置
├── frontend/                   # 前端代码
│   ├── src/
│   │   ├── views/              # 页面组件
│   │   ├── api/                # API接口封装
│   │   ├── router/             # 路由配置
│   │   ├── stores/             # Pinia状态管理
│   │   └── App.vue             # 根组件
│   ├── index.html              # HTML入口
│   ├── package.json            # 依赖配置
│   └── vite.config.js          # Vite配置
├── nacos/                      # Nacos配置中心（可选）
└── README.md                   # 项目说明
```

## API接口

### 认证接口
- `POST /api/auth/login` - 用户登录
- `POST /api/auth/register` - 用户注册

### 知识库接口
- `GET /api/knowledge` - 获取所有知识点
- `GET /api/knowledge/paged` - 分页获取知识点
- `GET /api/knowledge/{id}` - 获取单个知识点
- `POST /api/knowledge` - 创建知识点
- `PUT /api/knowledge/{id}` - 更新知识点
- `DELETE /api/knowledge/{id}` - 删除知识点

### 面试题库接口
- `GET /api/interview` - 获取所有面试题
- `GET /api/interview/paged` - 分页获取面试题
- `GET /api/interview/{id}` - 获取单个面试题
- `POST /api/interview` - 创建面试题
- `PUT /api/interview/{id}` - 更新面试题
- `DELETE /api/interview/{id}` - 删除面试题

### AI助手接口
- `POST /api/ai/chat` - AI对话
- `POST /api/ai/generate-answer` - 生成答案

## 部署到阿里云

### 1. 购买ECS服务器

建议配置：
- 实例规格：ecs.c6.large (2核4G)
- 操作系统：Ubuntu Server 22.04 LTS 64位
- 带宽：按实际需求配置

### 2. 安装依赖

```bash
# 更新系统
sudo apt update && sudo apt upgrade -y

# 安装JDK 21
sudo apt install openjdk-21-jdk -y

# 安装MySQL
sudo apt install mysql-server -y

# 安装Redis
sudo apt install redis-server -y

# 安装Node.js
curl -fsSL https://deb.nodesource.com/setup_20.x | sudo -E bash -
sudo apt install nodejs -y
```

### 3. 配置数据库

```bash
sudo mysql -u root -p
```

```sql
CREATE DATABASE javaguide CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'javaguide'@'localhost' IDENTIFIED BY 'your_password';
GRANT ALL PRIVILEGES ON javaguide.* TO 'javaguide'@'localhost';
FLUSH PRIVILEGES;
EXIT;
```

### 4. 部署后端

```bash
# 克隆项目
git clone https://github.com/your-username/javaguide.git
cd javaguide/backend

# 配置环境变量
cp .env.example .env
# 编辑 .env 文件配置数据库等信息

# 打包
mvn clean package -DskipTests

# 运行
nohup java -jar target/javaguide-backend-1.0.0.jar &
```

### 5. 部署前端

```bash
cd javaguide/frontend

# 安装依赖
npm install

# 构建
npm run build

# 安装nginx
sudo apt install nginx -y

# 配置nginx
sudo nano /etc/nginx/sites-available/javaguide
```

```nginx
server {
    listen 80;
    server_name your-domain.com;

    location / {
        root /path/to/javaguide/frontend/dist;
        index index.html;
        try_files $uri $uri/ /index.html;
    }

    location /api/ {
        proxy_pass http://localhost:8081/api/;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}
```

```bash
sudo ln -s /etc/nginx/sites-available/javaguide /etc/nginx/sites-enabled/
sudo nginx -t
sudo systemctl restart nginx
```

### 6. 配置安全组

在阿里云控制台配置安全组规则：
- 允许80端口（HTTP）
- 允许443端口（HTTPS，可选）
- 允许3306端口（MySQL，仅允许内网访问）
- 允许6379端口（Redis，仅允许内网访问）

## 许可证

MIT License

## 贡献

欢迎提交Issue和Pull Request！