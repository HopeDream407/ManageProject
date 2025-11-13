# 机构积分管理系统

## 项目简介

机构积分管理系统是一个面向集团型组织的员工积分考核管理平台，支持多层级组织架构（集团-公司-部门），实现员工扣分加分自动层级联动，提供Web管理后台和微信小程序双端访问。

### 核心功能

- ✅ **多层级组织管理**：支持集团、管理中心、直属部门、办公室、公司、部门等多种机构类型
- ✅ **积分规则配置**：支持60+条扣分加分规则的动态配置和分类管理
- ✅ **层级联动计算**：员工积分自动关联到所属部门和公司，实现层层计算
- ✅ **实时排名展示**：机构排名和员工排名实时查询，支持多维度筛选
- ✅ **年度核算归档**：按自然年统计，历年数据永久保留用于历史回顾
- ✅ **数据权限控制**：集团/公司/部门管理员分级权限管理
- ✅ **微信小程序**：移动端快速录入和查看，方便日常使用

## 技术架构

### 后端技术栈

- **框架**：Spring Boot 2.7.14
- **持久层**：MyBatis Plus 3.5.3
- **数据库**：MySQL 8.0
- **连接池**：Druid 1.2.18
- **安全认证**：Spring Security + JWT
- **API文档**：Swagger 3.0

### 前端技术栈

- **框架**：Vue 2.6 + Vue Router + Vuex
- **UI组件库**：Element UI 2.15
- **HTTP客户端**：Axios
- **图表库**：ECharts 5.4

### 微信小程序

- **框架**：微信小程序原生开发
- **UI风格**：自定义卡片式设计

## 项目结构

```
├── backend/                    # 后端项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/institution/point/
│   │   │   │   ├── config/            # 配置类
│   │   │   │   ├── controller/        # 控制器层
│   │   │   │   ├── service/           # 业务逻辑层
│   │   │   │   ├── mapper/            # 数据访问层
│   │   │   │   ├── entity/            # 实体类
│   │   │   │   ├── dto/               # 数据传输对象
│   │   │   │   ├── vo/                # 视图对象
│   │   │   │   ├── enums/             # 枚举类
│   │   │   │   ├── util/              # 工具类
│   │   │   │   └── common/            # 通用类
│   │   │   └── resources/
│   │   │       ├── mapper/            # MyBatis XML映射
│   │   │       ├── db/                # 数据库脚本
│   │   │       └── application.yml    # 配置文件
│   └── pom.xml                        # Maven依赖
│
├── frontend/                   # 前端项目
│   ├── public/
│   ├── src/
│   │   ├── views/             # 页面组件
│   │   ├── router/            # 路由配置
│   │   ├── store/             # 状态管理
│   │   ├── App.vue            # 根组件
│   │   └── main.js            # 入口文件
│   ├── package.json
│   └── vue.config.js
│
└── miniprogram/                # 微信小程序
    ├── pages/                  # 页面
    │   ├── index/             # 首页
    │   ├── entry/             # 积分录入
    │   ├── ranking/           # 排名榜单
    │   └── profile/           # 个人中心
    ├── app.js                 # 小程序入口
    ├── app.json               # 小程序配置
    └── app.wxss               # 全局样式
```

## 数据库设计

系统包含7张核心数据表：

1. **organization** - 机构表
2. **employee** - 员工表
3. **point_rule** - 积分规则表
4. **point_record** - 积分记录表
5. **organization_point** - 机构积分统计表
6. **employee_point** - 员工积分统计表
7. **point_history** - 积分历史归档表

详细的数据库设计请参考：`backend/src/main/resources/db/schema.sql`

## 快速开始

### 环境要求

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+
- Node.js 14+
- 微信开发者工具（小程序开发）

### 后端启动

1. **创建数据库**

```sql
CREATE DATABASE point_management DEFAULT CHARACTER SET utf8mb4;
```

2. **导入数据库脚本**

```bash
mysql -u root -p point_management < backend/src/main/resources/db/schema.sql
```

3. **修改数据库配置**

编辑 `backend/src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/point_management?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: root
    password: your_password
```

4. **启动后端服务**

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

后端服务默认运行在：`http://localhost:8080`

API文档访问地址：`http://localhost:8080/swagger-ui/index.html`

### 前端启动

1. **安装依赖**

```bash
cd frontend
npm install
```

2. **启动开发服务器**

```bash
npm run serve
```

前端服务默认运行在：`http://localhost:8081`

### 微信小程序启动

1. 使用微信开发者工具打开 `miniprogram` 目录
2. 配置AppID（测试可使用测试号）
3. 修改 `miniprogram/app.js` 中的 `baseUrl` 为你的后端地址
4. 点击编译运行

## 核心业务逻辑

### 层级联动计算

当管理员为某个员工录入积分时，系统会自动执行以下操作：

1. 创建积分记录
2. 更新该员工的年度积分
3. 查询该员工所属的机构路径（部门 → 公司）
4. 逐级更新上级机构的年度积分

**示例**：
- 员工A属于"华东分公司-市场部"，获得加分10分
- 系统自动更新：
  - 员工A的积分：+10分
  - 市场部的积分：+10分
  - 华东分公司的积分：+10分

核心代码位置：`backend/src/main/java/com/institution/point/service/impl/PointRecordServiceImpl.java`

### 年度核算

- 系统按自然年（1月1日至12月31日）进行积分统计
- 支持手动触发年度归档，将当前年度数据归档到历史表
- 归档后包含完整的排名和分数信息
- 新年度从0分开始，历年数据永久保留可查询

## 默认账号

系统初始化后会创建以下测试账号：

| 工号 | 姓名 | 角色 | 密码 |
|------|------|------|------|
| ADMIN001 | 系统管理员 | 集团管理员 | 123456 |
| ADMIN002 | 华东管理员 | 公司管理员 | 123456 |

## API接口说明

### 主要接口

1. **机构管理**
   - GET `/api/organization/tree` - 获取机构树
   - POST `/api/organization` - 新增机构
   - PUT `/api/organization` - 更新机构

2. **员工管理**
   - GET `/api/employee/page` - 分页查询员工
   - POST `/api/employee` - 新增员工
   - PUT `/api/employee` - 更新员工

3. **积分规则**
   - GET `/api/rule/enabled` - 获取启用的规则
   - POST `/api/rule` - 新增规则

4. **积分录入**
   - POST `/api/point/record/add` - 添加积分记录（核心接口）
   - GET `/api/point/record/list` - 查询积分记录

5. **统计分析**
   - GET `/api/statistics/ranking` - 查询排名
   - POST `/api/statistics/archive/{year}` - 年度归档

完整API文档请访问Swagger：`http://localhost:8080/swagger-ui/index.html`

## 功能截图

### Web管理后台

- 首页仪表盘：显示系统概况和快速入口
- 机构管理：树形展示组织架构，支持增删改
- 员工管理：员工信息维护和批量导入
- 积分规则：60+条规则的分类管理
- 积分录入：快速选择员工和规则进行录入
- 积分记录：多维度查询历史记录
- 统计分析：机构和员工排名榜单

### 微信小程序

- 首页：个人积分卡片和最近记录
- 积分录入：移动端快速录入（管理员）
- 排名榜单：机构和员工排名切换查看
- 个人中心：个人信息和历年统计

## 性能优化

- 使用MyBatis Plus提供的批量操作减少数据库交互
- 积分统计表采用冗余设计，避免实时聚合计算
- 为常用查询字段建立索引（year、org_id、employee_id）
- 历史数据归档，减少单表数据量
- 可扩展Redis缓存热点数据（如当前年度排名）

## 注意事项

1. **数据库时区**：确保MySQL时区设置为`Asia/Shanghai`
2. **跨域配置**：生产环境需要正确配置CORS策略
3. **JWT密钥**：生产环境请修改`application.yml`中的JWT密钥
4. **微信小程序**：需要在微信公众平台配置服务器域名白名单
5. **权限控制**：当前Security配置较为宽松，生产环境需加强权限控制

## 未来扩展

- [ ] 积分审核流程：支持积分录入后的审批机制
- [ ] 消息通知：积分变动时推送通知给员工
- [ ] 数据导出：支持Excel导出统计报表
- [ ] 移动端优化：小程序增加更多功能页面
- [ ] 数据大屏：使用ECharts展示可视化大屏
- [ ] 定时任务：自动触发年度核算和数据清理

## 技术支持

如有问题或建议，欢迎提交Issue或Pull Request。

## 许可证

MIT License

## 致谢

感谢以下开源项目：

- Spring Boot
- MyBatis Plus
- Element UI
- Vue.js
- 微信小程序

---

**开发时间**：2025年  
**版本**：v1.0.0
