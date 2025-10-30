# 物业管理系统（前后端分离）

本仓库包含：
- 后端：Java Spring Boot（H2 内存数据库，JPA，REST API）`/backend`
- 前端（React + TypeScript + Vite）`/frontend-react`
- 前端（Angular + TypeScript + Vite）`/frontend-angular`

## 功能概览
- 物业（Property）、房源（Unit）、租客（Tenant）、工单（WorkOrder）、缴费（Payment）基础 CRUD 接口
- 全局 CORS（`/api/**`），默认允许所有来源，便于本地前端调试
- H2 内存库与示例数据（`data.sql`）
- React 前端：物业列表、增删改简单界面
- Angular 前端：物业列表展示

---

## 后端（Spring Boot）
位置：`backend`

### 运行要求
- Java 17+
- Maven 3.9+（或使用 IDE 直接运行 Spring Boot 应用）

### 启动
```bash
# 方式一：命令行（需要 Maven）
cd backend
mvn spring-boot:run

# 方式二：IDE（IntelliJ/Eclipse/VS Code）
# 运行类：com.example.pms.PmsApplication
```

启动后：
- API 基础路径：`http://localhost:8080/api`
- H2 控制台：`http://localhost:8080/h2-console`（JDBC URL: `jdbc:h2:mem:pmsdb`）

### 主要接口
- 物业：`/api/properties`
- 房源：`/api/units`
- 租客：`/api/tenants`
- 工单：`/api/workorders`
- 缴费：`/api/payments`

支持 GET/POST/PUT/DELETE；请求体使用 JSON。

---

## 前端（React + TypeScript）
位置：`frontend-react`

### 运行要求
- Node.js 18+

### 开发与预览
```bash
cd frontend-react
npm install
# 指向后端 API（可选，默认 http://localhost:8080/api）
# 创建 .env.local 并设置：VITE_API_URL=http://localhost:8080/api
npm run dev    # 启动开发服务器 (默认端口 5173)
```

---

## 前端（Angular + TypeScript）
位置：`frontend-angular`

此项目使用 Vite + `@analogjs/vite-plugin-angular` 的轻量化方案（无需全局安装 Angular CLI）。

### 运行要求
- Node.js 18+

### 开发与预览
```bash
cd frontend-angular
npm install
# 指向后端 API（可选，默认 http://localhost:8080/api）
# 创建 .env.local 并设置：VITE_API_URL=http://localhost:8080/api
npm run dev    # 启动开发服务器 (默认端口 5174)
```

---

## 目录结构
```
/workspace
├─ backend
│  ├─ src/main/java/com/example/pms
│  ├─ src/main/resources
│  └─ pom.xml
├─ frontend-react
│  ├─ src
│  ├─ index.html
│  └─ package.json
├─ frontend-angular
│  ├─ src
│  ├─ index.html
│  └─ package.json
└─ README.md
```

## 注意
- 本地未安装 Maven 时，可通过 IDE 直接运行 Spring Boot；或自行安装 Maven 后使用命令行运行。
- H2 为内存数据库，重启后数据会重置；如需持久化可改用 PostgreSQL/MySQL 并调整 `application.properties`。
- 前端默认直连 `http://localhost:8080/api`，可通过环境变量 `VITE_API_URL` 调整。
