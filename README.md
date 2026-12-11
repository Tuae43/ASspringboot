# 教材管理系统（ASspringboot）

一个基于 **Spring Boot** 的教材管理系统课程设计项目，实现教材科管理员与教师两类角色的教材管理、选书征订与数据统计功能。

## 技术栈

| 层次 | 技术 |
|------|------|
| 后端框架 | Spring Boot 2.7.18 |
| 持久层 | MyBatis 2.3.1 + PageHelper 1.4.7 |
| 数据库 | MySQL 8.0.33 + Druid 连接池 1.2.20 |
| 视图层 | Thymeleaf + HTML/CSS |
| 工具 | Lombok、Spring Validation |
| 运行环境 | JDK 1.8、Maven |

## 功能模块

系统按角色分为两套视角，登录时自动跳转对应首页。

### 教材科管理员（ADMIN）
- **统计仪表盘**：图书总数、在架/下架数量、教师数、征订统计、低库存预警（≤20 本）、最近征订记录
- **图书管理**：增删改查、ISBN 唯一性校验、书名关键词模糊搜索、分页显示
- **教师管理**：教师账号的增删改查
- **征订管理**：查看全部征订记录（分页）、将征订标记为已完成

### 教师（TEACHER）
- **图书浏览**：查看在架图书、关键词模糊搜索、分页显示
- **提交选书**：选择数量提交征订，自动扣减库存并生成征订记录
- **我的征订**：查看自己的征订记录、撤销征订（自动恢复库存）

### 公共功能
- 用户登录 / 退出，按角色跳转不同首页
- 登录拦截器（未登录访问受限页面自动跳转登录页）+ 控制器内角色校验
- 修改密码

## 项目结构

```
src/main/java/com/as/textbook/
├── config/          # WebMvc 配置（拦截器注册）
├── controller/      # 控制器（图书、教师、征订、统计、登录、密码）
├── entity/          # 实体类：Book、User、Selection
├── interceptor/     # 登录拦截器
├── mapper/          # MyBatis Mapper 接口
├── service/         # 服务接口与实现
└── ASspringbootApplication.java  # 启动类

src/main/resources/
├── mapper/          # MyBatis Mapper XML
├── static/          # 静态资源（CSS）
├── templates/       # Thymeleaf 页面（admin/ 与 teacher/ 分目录）
├── application.yml
└── textbook.sql     # 数据库建表与初始化脚本
```

## 数据库设计

使用 `textbook` 数据库，包含三张表：

- `t_books`：图书信息（书名、作者、出版社、ISBN、价格、库存、上下架状态）
- `t_users`：用户信息（用户名、密码、角色 ADMIN/TEACHER）
- `t_selections`：选书征订记录（关联用户与图书，含数量、状态 PENDING/DONE/CANCELLED、提交时间）

## 本地运行

### 1. 准备数据库

确保本机已安装 MySQL 8.0，执行初始化脚本：

```bash
mysql -u root -p < src/main/resources/textbook.sql
```

脚本会创建 `textbook` 数据库、三张表，并插入测试数据。

### 2. 修改数据库配置

编辑 `src/main/resources/application.yml`，按本机情况修改数据源连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/textbook?...
    username: root
    password: root
```

### 3. 启动项目

```bash
mvn spring-boot:run
```

或直接运行 `ASspringbootApplication` 主类。启动后访问：

```
http://localhost:8080/login
```

### 测试账号

初始化脚本中账号密码均为 `123456`：

| 账号 | 角色 | 说明 |
|------|------|------|
| admin | ADMIN | 教材科管理员 |
| teacher1 / teacher2 | TEACHER | 教师 |

## 说明

本项目为课程设计作业，密码以明文存储，仅用于学习演示；生产环境请使用 BCrypt 等加密方式存储密码，并将数据库配置改为环境变量管理。
