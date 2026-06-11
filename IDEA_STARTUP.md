# IDEA 启动后端项目说明

## 📋 JDK版本信息

### 项目要求
- **要求版本**：JDK 17 ([pom.xml第22行](file:///Users/gspeng/javaguide/backend/pom.xml#L22))
- **Spring Boot版本**：3.2.4

### 系统可用JDK
系统中已安装多个JDK版本：
- JDK 11：`/opt/homebrew/Cellar/openjdk@11/11.0.27/`
- JDK 17：`/opt/homebrew/Cellar/openjdk@17/17.0.15/` ✅ **推荐使用**
- JDK 24：`/opt/homebrew/Cellar/openjdk/24.0.1/`

## 🚀 IDEA中启动项目的步骤

### 第一步：打开项目
1. 打开 IntelliJ IDEA
2. 选择 `File` → `Open`
3. 浏览到 `/Users/gspeng/javaguide/backend` 目录
4. 选择该文件夹并点击 `Open`

### 第二步：配置JDK
#### 方法一：项目结构配置
1. 打开 `File` → `Project Structure` (⌘;)
2. 选择 `Project` 设置：
   - **SDK**：选择 `17` (如果没有，点击 `Add SDK` → `Download JDK`，选择 Version 17)
   - **Language level**：选择 `17 - Sealed types, pattern matching for switch`
3. 选择 `Modules` 设置：
   - 确认 `Sources` → `Language level` 为 17
   - 确认 `Dependencies` → `Module SDK` 为 17

#### 方法二：Maven配置
1. 打开 `Preferences` (⌘,) → `Build, Execution, Deployment` → `Build Tools` → `Maven` → `Runner`
2. 设置 `JRE` 为 `17`

### 第三步：配置Maven
1. 打开 `Preferences` (⌘,) → `Build, Execution, Deployment` → `Build Tools` → `Maven`
2. 确认：
   - `Maven home directory`：可以使用IDEA内置或自己的Maven
   - `User settings file`：可以使用默认或指定
   - `Local repository`：可以使用默认或指定

### 第四步：导入Maven依赖
1. 打开右侧的 `Maven` 工具窗口
2. 点击刷新按钮 (`Reload All Maven Projects`)
3. 等待依赖下载完成

### 第五步：配置运行/调试
1. 找到启动类：`JavaGuideApplication` ([位置](file:///Users/gspeng/javaguide/backend/src/main/java/com/javaguide/JavaGuideApplication.java#L6-L11))
2. 点击类名旁边的绿色运行按钮，或：
   - 右键点击 `JavaGuideApplication.java`
   - 选择 `Run 'JavaGuideApplication.main()'`

或者创建运行配置：
1. 点击右上角的 `Add Configuration...`
2. 点击 `+` → 选择 `Spring Boot`
3. 配置：
   - **Name**：`JavaGuideApplication`
   - **Main class**：`com.javaguide.JavaGuideApplication`
   - **Module**：`javaguide-backend`
   - **Working directory**：`$MODULE_WORKING_DIR$`
4. 点击 `OK`

### 第六步：启动项目
1. 点击右上角的绿色运行按钮 ▶️
2. 或使用快捷键 ⇧F10

## ⚙️ 项目配置说明

### 配置文件位置
主配置文件：[application.yml](file:///Users/gspeng/javaguide/backend/src/main/resources/application.yml)

### 当前配置
- **数据库**：H2内存数据库
- **Redis**：localhost:6379（已启动）
- **端口**：8080
- **上下文路径**：/api
- **AI配置**：DeepSeek API (已配置)

## 🔍 验证启动成功

启动后，控制台应看到类似日志：
```
Started JavaGuideApplication in X.XXX seconds
```

### 测试API
访问以下地址验证：
- **API首页**：http://localhost:8080/api/knowledge
- **H2控制台**：http://localhost:8080/api/h2-console

## 💡 常见问题

### 问题1：JDK版本不匹配
**错误**：不支持的类文件版本或编译错误
**解决**：确保项目使用JDK 17，见第二步

### 问题2：Maven依赖下载失败
**解决**：
1. 检查网络连接
2. 配置国内Maven镜像源（如阿里云）
3. 点击Maven刷新按钮

### 问题3：端口被占用
**错误**：Port 8080 was already in use
**解决**：
- 停止占用8080端口的程序，或
- 修改 [application.yml](file:///Users/gspeng/javaguide/backend/src/main/resources/application.yml#L49) 中的端口

### 问题4：Redis连接失败
**解决**：确保Redis已启动，当前系统Redis已在运行

## 📚 启动类说明

启动类：`com.javaguide.JavaGuideApplication`
```java
@SpringBootApplication
public class JavaGuideApplication {
    public static void main(String[] args) {
        SpringApplication.run(JavaGuideApplication.class, args);
    }
}
```

## 🎯 快速启动命令

如果不想用IDEA，也可以用命令行：
```bash
cd /Users/gspeng/javaguide/backend
export JAVA_HOME=/opt/homebrew/Cellar/openjdk@17/17.0.15/libexec/openjdk.jdk/Contents/Home
mvn spring-boot:run
```

## 🔧 切换JDK 17的临时方法

在项目根目录创建 `.jdkrc` 文件：
```bash
export JAVA_HOME=/opt/homebrew/Cellar/openjdk@17/17.0.15/libexec/openjdk.jdk/Contents/Home
export PATH=$JAVA_HOME/bin:$PATH
```
