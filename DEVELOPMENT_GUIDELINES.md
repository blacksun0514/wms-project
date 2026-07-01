# 仓库管理系统开发规范

## 一、项目结构

### 1.1 后端结构 (wms-backend)

```
wms-backend/
├── src/main/java/com/example/wms/
│   ├── controller/      # REST API 控制层
│   ├── service/         # 业务逻辑层（接口 + 实现）
│   ├── mapper/          # MyBatis 数据访问层
│   ├── entity/          # 数据库实体类
│   ├── config/          # 配置类（CORS、MyBatis等）
│   ├── common/          # 通用类（统一响应、异常处理等）
│   └── WmsApplication.java  # 启动类
├── src/main/resources/
│   ├── mapper/          # MyBatis XML 映射文件
│   └── application.yml  # 应用配置文件
└── pom.xml              # Maven 依赖管理
```

### 1.2 前端结构 (wms-frontend)

```
wms-frontend/
├── src/
│   ├── components/      # 公共组件
│   ├── views/           # 页面视图
│   ├── router/          # 路由配置
│   ├── api/             # API 接口封装
│   ├── utils/           # 工具函数（axios拦截器等）
│   ├── assets/          # 静态资源（样式、图片等）
│   ├── store/           # 状态管理
│   ├── App.vue          # 根组件
│   └── main.js          # 入口文件
├── index.html           # HTML 模板
├── vite.config.js       # Vite 配置
└── package.json         # 依赖管理
```

## 二、命名规范

### 2.1 Java 命名规范

- **包名**: 小写字母，使用点号分隔，如 `com.example.wms.controller`
- **类名**: PascalCase，如 `UserController`、`InventoryService`
- **方法名**: camelCase，如 `getUserById`、`addInventory`
- **变量名**: camelCase，如 `userId`、`inventoryList`
- **常量名**: UPPER_SNAKE_CASE，如 `MAX_PAGE_SIZE`
- **Mapper XML 文件**: 与接口同名，如 `UserMapper.xml`

### 2.2 Vue 命名规范

- **组件名**: PascalCase，如 `Sidebar.vue`、`DataTable.vue`
- **页面组件**: PascalCase，如 `Dashboard.vue`、`InventoryList.vue`
- **变量名**: camelCase，如 `tableData`、`formData`
- **方法名**: camelCase，如 `handleSubmit`、`fetchData`
- **API 文件**: 小写字母，如 `user.js`、`inventory.js`

### 2.3 数据库命名规范

- **表名**: 小写蛇形命名，如 `t_user`、`t_inventory`
- **字段名**: 小写蛇形命名，如 `user_id`、`inventory_name`
- **主键**: 统一使用 `id`，自增主键

## 三、接口规范

### 3.1 统一响应格式

```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

- **code**: 响应状态码，200 表示成功，其他表示失败
- **message**: 响应消息
- **data**: 响应数据

### 3.2 HTTP 状态码

| 状态码 | 含义 |
| :--- | :--- |
| 200 | 请求成功 |
| 400 | 请求参数错误 |
| 401 | 未授权 |
| 403 | 禁止访问 |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

### 3.3 接口路径规范

- 使用 RESTful 风格
- 前缀统一为 `/api`
- 示例：`GET /api/users`, `POST /api/inventory`, `PUT /api/inventory/{id}`

## 四、Git 分支策略

### 4.1 分支命名

| 分支类型 | 命名规范 | 说明 |
| :--- | :--- | :--- |
| 主分支 | `main` | 生产环境代码 |
| 开发分支 | `develop` | 开发环境代码 |
| 功能分支 | `feature/xxx` | 新功能开发 |
| 修复分支 | `fix/xxx` | Bug 修复 |
| 发布分支 | `release/xxx` | 版本发布 |

### 4.2 提交规范

```
<type>(<scope>): <description>

<body>

<footer>
```

**type**:
- `feat`: 新功能
- `fix`: Bug 修复
- `docs`: 文档更新
- `style`: 代码格式（不影响逻辑）
- `refactor`: 代码重构
- `test`: 测试代码
- `chore`: 构建/工具相关

**示例**:
```
feat(inventory): 添加库存查询接口

- 实现库存列表查询
- 支持分页和条件筛选

Closes #123
```

## 五、代码规范

### 5.1 Java 代码规范

- 遵循阿里巴巴 Java 开发规范
- 使用 Lombok 简化代码
- Controller 层不处理业务逻辑，仅负责参数校验和响应封装
- Service 层包含业务逻辑，接口与实现分离
- Mapper 层仅定义数据访问方法
- 方法注释使用 Javadoc 格式

### 5.2 Vue 代码规范

- 使用 Composition API
- 组件内脚本使用 `<script setup>`
- 模板使用 2 空格缩进
- 变量声明使用 `const`/`let`，避免 `var`
- 事件处理方法前缀使用 `handle`，如 `handleClick`
- 计算属性使用 `computed`
- 监听使用 `watch`

### 5.3 数据库操作规范

- 使用 MyBatis XML 映射文件编写 SQL
- SQL 语句格式化，关键字大写
- 使用参数化查询，防止 SQL 注入
- 复杂查询使用 XML 映射，简单查询可使用注解

## 六、开发环境配置

### 6.1 后端环境

- JDK 21
- Maven 3.8+
- MySQL 8.0+
- Spring Boot 3.2.x

### 6.2 前端环境

- Node.js 18+
- npm 9+
- Vite 5.x
- Vue 3.x

### 6.3 数据库连接

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/wms?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: password
```

## 七、部署规范

### 7.1 后端部署

```bash
# 打包
cd wms-backend
mvn clean package

# 运行
java -jar target/wms-backend-1.0.0.jar
```

### 7.2 前端部署

```bash
# 安装依赖
cd wms-frontend
npm install

# 构建
npm run build

# 开发模式运行
npm run dev
```

## 八、注意事项

1. 所有代码必须经过代码审查才能合并
2. 提交代码前确保本地测试通过
3. 保持代码整洁，及时清理无用代码和注释
4. 敏感信息（密码、密钥等）不提交到代码仓库
5. 使用统一的日志格式和级别