# jpetstore-mvc

环境：Tomcat 9（javax.servlet） + JDK 17 + MySQL

## 1. 初始化数据库
1. 创建数据库：`jpetstore`
2. 执行：`sql/schema.sql`
3. 执行：`sql/data.sql`

## 2. 配置数据库连接
修改：`src/main/resources/db.properties`

## 3. IntelliJ IDEA 运行（推荐）
1. 以 Maven 项目导入本目录 `jpetstore-mvc`
2. Maven 面板执行 `package`（得到 `target/jpetstore-mvc.war`）
3. 配置 Tomcat 9 Run Configuration，Deployment 添加该 war（或 exploded）
4. 启动后访问：`http://localhost:8080/jpetstore-mvc/`

## 4. 默认账号
- 用户名：`j2ee`
- 密码：`j2ee`

## 5. 主要功能入口
- 首页：`/`
- 分类：`/category?id=...`
- 商品：`/product?id=...`
- 商品详情：`/item?id=...`
- 搜索：`/search?q=...`
- 注册：`/register`
- 登录：`/login`
- 购物车：`/cart`
- 订单：`/orders`
