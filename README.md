# WMS 仓库管理系统

基于 Spring Boot + Vue 3 的前后端分离仓库管理系统，支持入库/出库/库存管理、数据看板等功能。

## 技术栈

| 层级 | 技术 | 版本 |
|------|------|------|
| 后端框架 | Spring Boot | 2.7.18 |
| ORM | MyBatis-Plus | 3.5.6 |
| 数据库 | MySQL | 8.0 |
| 连接池 | Druid | 1.2.20 |
| 前端框架 | Vue 3 | 3.4.21 |
| UI 组件库 | Element Plus | 2.6.1 |
| 图表库 | ECharts | 6.1.0 |
| 构建工具 | Vite | 5.2.8 |
| 路由 | Vue Router | 4.3.0 |
| HTTP 客户端 | Axios | 1.6.8 |
| JDK | OpenJDK | 1.8 |

## 项目结构

```
wms_project/
├── wms-backend/                # 后端 Spring Boot 项目
│   ├── src/main/java/com/example/wms/
│   │   ├── controller/         # REST 控制器
│   │   ├── service/            # 业务逻辑层（接口 + impl）
│   │   ├── mapper/             # MyBatis-Plus Mapper
│   │   ├── entity/             # 数据库实体
│   │   ├── config/             # 配置类（CORS、MyBatis-Plus、数据初始化）
│   │   ├── common/             # 统一响应、全局异常处理
│   │   └── WmsApplication.java # 启动类
│   ├── src/main/resources/
│   │   ├── application.yml     # 应用配置
│   │   └── schema.sql          # 建表语句
│   └── pom.xml                 # Maven 依赖
├── wms-frontend/               # 前端 Vue 3 项目
│   ├── src/
│   │   ├── components/         # 公共组件（Layout）
│   │   ├── views/              # 页面视图
│   │   ├── router/             # 路由配置
│   │   ├── api/                # API 接口封装
│   │   ├── utils/              # 工具函数（Axios 拦截器）
│   │   ├── App.vue
│   │   └── main.js
│   ├── vite.config.js          # Vite 配置（含代理）
│   └── package.json
├── doc/                        # 文档
│   ├── API_DOCUMENTATION.md    # 接口文档
│   └── CREATE_TABLE.sql        # 数据库建表 SQL
└── DEVELOPMENT_GUIDELINES.md   # 开发规范
```

## 功能模块

| 模块 | 功能 |
|------|------|
| 用户管理 | 用户增删改查、角色管理、登录/登出 |
| 仓库管理 | 仓库和货位信息维护 |
| 产品管理 | 产品库存参数配置（高储/低储/存储期限） |
| 入库管理 | 入库单创建、审核，自动生成库存台账 |
| 出库管理 | FIFO 出库、多批次扣减、库存校验 |
| 库存管理 | 库存查询、多条件筛选 |
| 数据看板 | 库存统计、趋势图表（柱状图+饼图）、最近记录 |

## 快速开始

### 环境要求

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+
- Node.js 18+
- npm 9+

### 1. 数据库初始化

```sql
-- 创建数据库
CREATE DATABASE IF NOT EXISTS wms_db 
  DEFAULT CHARACTER SET utf8mb4 
  COLLATE utf8mb4_unicode_ci;

-- 执行建表脚本
SOURCE doc/CREATE_TABLE.sql;
```

### 2. 启动后端

```bash
cd wms-backend

# 修改 application.yml 中的数据库连接信息
# spring.datasource.url=jdbc:mysql://localhost:3306/wms_db
# spring.datasource.username=root
# spring.datasource.password=你的密码

# 编译并运行
mvn clean compile spring-boot:run
```

后端启动后访问：`http://localhost:8080`

### 3. 启动前端

```bash
cd wms-frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

前端启动后访问：`http://localhost:5173`

### 4. 登录系统

默认管理员账号：`admin` / `123456`

## 接口规范

统一响应格式：

```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

完整接口文档见 [doc/API_DOCUMENTATION.md](doc/API_DOCUMENTATION.md)

## 部署

```bash
# 后端打包
cd wms-backend
mvn clean package -DskipTests
java -jar target/wms-backend-1.0.0.jar

# 前端打包
cd wms-frontend
npm run build
# 将 dist/ 部署到 Nginx 等 Web 服务器
```
