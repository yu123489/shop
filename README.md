# shop
一个简易的购物系统（JavaWeb 综合项目实战 - 实验7）

## 技术栈
- JDK 21
- Tomcat 10.1.x（Jakarta Servlet 6.0）
- Maven（war 包）
- MyBatis 3.5.15 + MySQL 8.0（驱动 mysql-connector-j 8.0.33）
- JSP + JSTL 3.0（jakarta 版）
- Git + GitHub 协作

## 环境要求（组员必须一致）
| 项目 | 要求 |
| --- | --- |
| JDK | 21（pom 已锁定编译版本 21，本机 JDK 必须是 21） |
| Tomcat | 10.1.x（小版本可不同，如 10.1.59 / 10.1.61） |
| MySQL | 8.0 |
| 依赖 | pom.xml 中所有依赖版本不可自行改动 |

> ⚠️ Tomcat 10 只能使用 `jakarta.servlet.*`，禁止 import `javax.servlet.*`。
> JSP 中引用 JSTL 必须写：`<%@ taglib prefix="c" uri="jakarta.tags.core" %>`

## 项目结构
```
src/main/java/com/shop/
├── controller      Servlet 控制器（接收请求）
├── service         业务接口
│   └── impl        业务实现
├── dao             MyBatis Mapper 接口
├── entity          实体类
├── filter          登录鉴权、编码过滤器
└── util            工具类（MyBatisUtil）
src/main/resources/
├── mybatis-config.xml    MyBatis 主配置
├── db.properties.example 数据库配置模板
└── mapper/               Mapper xml 文件
src/main/webapp/          页面与静态资源
```

## 快速开始（队友拉取后按此步骤即可运行）
1. 克隆 / 拉取仓库，用 IDEA 以 Maven 项目打开
2. 确认 IDEA 中 Project SDK、Maven Runner 均使用 JDK 21
3. 复制 `src/main/resources/db.properties.example`，改名为 `db.properties`，
   把 `password` 改成你自己电脑上的 MySQL 密码（该文件不会提交仓库）
4. 在 MySQL 中执行 `sql/init_db.sql` 建库建表并导入测试数据
5. IDEA 刷新 Maven，配置 Tomcat 10.1 启动项目

## 分层规范（MVC 单向依赖）
View(JSP) → Controller(Servlet) → Service → DAO(Mapper) → Entity
禁止在 JSP 或 Servlet 中直接写 SQL。

## 团队协作约定
- 每次 push 前先 pull，避免冲突
- 小步提交，提交信息写清本次改动（例如：完成登录功能）
- 不要提交 `.idea/`、`target/`、`db.properties`
