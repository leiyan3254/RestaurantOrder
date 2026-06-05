# 《JAVA程序设计》期末课程报告

## （2025-2026年度第二学期）

| 项目名称 | 餐厅点餐系统 |
|---------|------------|
| 系　部： | 计算机工程系 |
| 专业班级： | |
| 学　号： | |
| 姓　名： | |
| 完成时间： | 2026年  月  日 |

---

## 目　录

1. 概述
   1.1 设计目的及意义
   1.2 设计内容
   1.3 开发环境
   1.4 相关技术介绍
2. 需求分析
   2.1 可行性分析
   2.2 功能需求分析
   2.3 数据分析
3. 系统设计
   3.1 系统功能结构设计
   3.2 数据库设计
4. 系统实现
   4.1 项目整体架构
   4.2 数据库连接模块
   4.3 实体类模块
   4.4 数据访问层（DAO）模块
   4.5 视图层模块（Swing图形界面）
   4.6 系统运行效果展示
5. 系统测试
   5.1 用户登录与注册测试
   5.2 管理员功能测试
   5.3 顾客功能测试
6. 总结

参考文献

---

## 1 概述

### 1.1 设计目的及意义

随着餐饮行业的快速发展，传统的人工点餐方式效率低下、容易出错，已经难以满足现代餐厅的运营需求。本课程设计旨在运用JAVA程序设计课程所学的面向对象编程思想、JDBC数据库编程技术以及Swing图形用户界面技术，设计并实现一个具有图形界面的餐厅点餐系统。

通过本次课程设计，达到以下目的：

1. 巩固和深化JAVA面向对象编程的基本概念，包括类与对象、封装、继承、多态等核心知识；
2. 掌握JAVA JDBC技术访问MySQL数据库的方法，理解DAO（数据访问对象）设计模式的应用；
3. 学习和运用Java Swing图形组件，掌握GUI程序的设计方法，包括窗口（JFrame）、面板（JPanel）、按钮（JButton）、文本框（JTextField）、表格（JTable）、对话框（JOptionPane）等组件的使用；
4. 培养运用三层架构（表示层、数据访问层、数据层）进行软件设计的能力；
5. 提升分析问题、解决问题以及编写规范化文档的综合素质。

本系统的实际意义在于：通过信息化手段实现菜品管理、订单管理的自动化，提高餐厅运营效率，减少人为差错，为管理员和顾客提供直观友好的图形操作界面。

### 1.2 设计内容

本系统是一个基于Java Swing图形界面的餐厅点餐系统，主要设计内容包括：

1. **用户管理模块**：实现用户登录和注册功能，采用Swing窗口界面，支持管理员（admin）和顾客（customer）两种角色；
2. **菜品管理模块**：管理员可通过图形界面进行菜品的增、删、改、查操作，支持按分类管理（主食/凉菜/热菜/饮品），操作结果在文本区域中显示；
3. **点餐与订单管理模块**：顾客可通过图形界面浏览菜品、搜索菜品、下单点餐、查看订单和取消订单；管理员可查看所有订单并更新订单状态。

### 1.3 开发环境

| 项目 | 说明 |
|------|------|
| 操作系统 | Windows 11 |
| 开发语言 | Java (JDK 8及以上) |
| 开发工具 | IntelliJ IDEA |
| 数据库 | MySQL 8.0 (MySQL Workbench 8.0 CE) |
| 数据库连接 | mysql-connector-java-8.0.27.jar |

### 1.4 相关技术介绍

**（1）Java语言**

Java是一种面向对象的程序设计语言，具有平台无关性、安全性高、支持多线程等特点。本系统采用Java语言开发，充分利用其面向对象的特性，将系统中的用户、菜品、订单等实体抽象为Java类，通过封装实现数据的安全访问。

**（2）JDBC技术**

JDBC（Java Database Connectivity）是Java语言提供的标准数据库访问接口。本系统使用JDBC技术连接MySQL数据库，通过DriverManager获取数据库连接，使用PreparedStatement执行SQL语句，实现对用户表、菜品表和订单表的增删改查操作。

**（3）MySQL数据库**

MySQL是一种开源的关系型数据库管理系统，具有性能高、可靠性好、使用方便等优点。本系统使用MySQL 8.0作为后端数据存储，采用InnoDB引擎，支持事务处理和外键约束，保证数据的完整性和一致性。

**（4）Java Swing图形界面技术**

Swing是Java提供的GUI（图形用户界面）工具包，位于javax.swing包中。Swing组件是纯Java实现的，具有跨平台特性。本系统使用的主要Swing组件包括：JFrame（窗口）、JPanel（面板）、JButton（按钮）、JTextField（文本输入框）、JPasswordField（密码输入框）、JLabel（标签）、JTextArea（文本显示区域）、JScrollPane（滚动面板）、JOptionPane（对话框）、JComboBox（下拉框）等。通过GridBagLayout和BorderLayout布局管理器实现界面的合理排布。

**（5）DAO设计模式**

DAO（Data Access Object，数据访问对象）模式是一种将数据访问逻辑与业务逻辑分离的设计模式。本系统通过UserDAO、DishDAO、OrderDAO三个DAO类分别封装对用户、菜品、订单的数据访问操作，使得视图层无需直接编写SQL语句，提高了代码的可维护性和可复用性。

---

## 2 需求分析

### 2.1 可行性分析

**（1）技术可行性**

本系统采用Java语言开发，Java具有成熟的JDBC数据库编程接口，可以方便地与MySQL数据库进行交互。Java Swing提供了丰富的图形界面组件，可以构建用户友好的操作界面。IntelliJ IDEA作为开发工具提供了完善的代码编辑、调试功能。所涉及的技术均为课程所学内容，技术上完全可行。

**（2）经济可行性**

本系统开发所使用的软件工具（IntelliJ IDEA Community、MySQL Community Server）均为免费软件，硬件要求为普通个人计算机，开发成本较低，经济上可行。

**（3）操作可行性**

本系统采用图形界面交互方式，用户通过点击按钮、填写表单、确认对话框等方式完成操作，界面直观友好，无需专业培训，操作上可行。

### 2.2 功能需求分析

本系统涉及两类用户角色：管理员和顾客。通过对实际餐厅点餐业务流程的分析，确定系统的功能需求如下：

**（1）通用功能需求**

- 用户登录：已注册用户输入用户名和密码登录，系统根据角色跳转到对应的操作界面；
- 用户注册：新用户输入用户名和密码进行注册，系统自动分配顾客角色，注册时需二次确认密码。

**（2）管理员功能需求**

- 查看所有菜品（含已下架菜品），结果在界面文本区域中展示；
- 添加新菜品：通过弹出对话框输入菜品名称、价格、分类（下拉框选择）；
- 修改菜品信息：输入菜品编号后弹出对话框，可修改各字段；
- 删除菜品：输入编号后弹出确认对话框，防止误删；
- 按关键词搜索菜品，结果在界面文本区域中展示；
- 查看所有用户的订单；
- 更新订单状态：选择"已完成"或"已取消"。

**（3）顾客功能需求**

- 浏览在售菜品；
- 按关键词搜索菜品；
- 下单点餐：通过对话框输入菜品编号和数量，系统自动计算总价并弹出确认框；
- 查看自己的历史订单；
- 取消未完成的订单（系统自动验证订单归属权和状态）。

**系统用例图描述：**

```
          ┌─────────────┐
          │   登录/注册   │
          └──────┬──────┘
                 │
        ┌────────┴────────┐
        ▼                 ▼
  ┌──────────┐     ┌──────────┐
  │  管理员   │     │   顾客    │
  ├──────────┤     ├──────────┤
  │ 查看菜品  │     │ 浏览菜品  │
  │ 添加菜品  │     │ 搜索菜品  │
  │ 修改菜品  │     │ 下单点餐  │
  │ 删除菜品  │     │ 查看订单  │
  │ 搜索菜品  │     │ 取消订单  │
  │ 查看订单  │     └──────────┘
  │ 更新状态  │
  └──────────┘
```

### 2.3 数据分析

通过对餐厅点餐业务的分析，系统涉及以下核心数据实体及其关系：

**（1）用户（User）**

系统中的操作主体，包括管理员和顾客两种角色。每个用户拥有唯一的用户名和密码，角色决定其在系统中的操作权限。

**（2）菜品（Dish）**

餐厅提供的食物商品，包含名称、价格、分类等属性。菜品可被管理员上架或下架管理。

**（3）订单（OrderRecord）**

记录顾客的点餐行为，关联用户和菜品。每个订单包含菜品、数量、下单时间、订单状态等信息。

**实体关系：**

- 一个用户可以下多个订单（一对多）；
- 一个菜品可以出现在多个订单中（一对多）；
- 每个订单关联一个用户和一个菜品。

---

## 3 系统设计

### 3.1 系统功能结构设计

本系统采用三层架构进行设计，将系统分为表示层（View）、数据访问层（DAO）和数据层（Entity），各层之间职责清晰、松散耦合。表示层采用Java Swing实现图形用户界面，通过事件驱动机制响应用户操作。

**系统功能结构图：**

```
┌────────────────────────────────────────────────────────┐
│                    餐厅点餐系统                          │
├────────────────────────────────────────────────────────┤
│                                                        │
│  ┌──────────────────────────────────────────────────┐  │
│  │           表示层（Swing GUI Layer）               │  │
│  │  ┌───────────┐ ┌───────────┐ ┌───────────────┐  │  │
│  │  │ LoginView │ │ AdminView │ │ CustomerView  │  │  │
│  │  │ 登录注册   │ │ 管理员界面 │ │  顾客界面     │  │  │
│  │  │ JFrame    │ │ JFrame    │ │  JFrame       │  │  │
│  │  └───────────┘ └───────────┘ └───────────────┘  │  │
│  └──────────────────────────────────────────────────┘  │
│                         │                              │
│  ┌──────────────────────────────────────────────────┐  │
│  │            数据访问层（DAO Layer）                 │  │
│  │  ┌──────────┐ ┌──────────┐ ┌──────────────┐     │  │
│  │  │ UserDAO  │ │ DishDAO  │ │  OrderDAO    │     │  │
│  │  │ 用户访问  │ │ 菜品访问  │ │  订单访问     │     │  │
│  │  └──────────┘ └──────────┘ └──────────────┘     │  │
│  └──────────────────────────────────────────────────┘  │
│                         │                              │
│  ┌──────────────────────────────────────────────────┐  │
│  │             数据层（Entity Layer）                 │  │
│  │  ┌──────┐  ┌──────┐  ┌─────────────┐            │  │
│  │  │ User │  │ Dish │  │ OrderRecord │            │  │
│  │  │ 用户  │  │ 菜品  │  │   订单      │            │  │
│  │  └──────┘  └──────┘  └─────────────┘            │  │
│  └──────────────────────────────────────────────────┘  │
│                         │                              │
│  ┌──────────────────────────────────────────────────┐  │
│  │  工具层：DBUtil（数据库连接工具类）                 │  │
│  └──────────────────────────────────────────────────┘  │
│                         │                              │
│  ┌──────────────────────────────────────────────────┐  │
│  │         MySQL数据库（restaurant）                  │  │
│  │    user表    |    dish表    |   order_record表    │  │
│  └──────────────────────────────────────────────────┘  │
└────────────────────────────────────────────────────────┘
```

**各类的职责划分：**

| 类名 | 所属层次 | 职责说明 |
|------|---------|---------|
| Main | 入口 | 程序入口，通过SwingUtilities启动登录窗口 |
| LoginView | 表示层 | Swing登录注册窗口，处理用户认证交互 |
| AdminView | 表示层 | Swing管理员窗口，提供菜品和订单管理功能 |
| CustomerView | 表示层 | Swing顾客窗口，提供浏览、点餐和订单管理功能 |
| UserDAO | 数据访问层 | 封装用户表的数据库操作 |
| DishDAO | 数据访问层 | 封装菜品表的数据库操作 |
| OrderDAO | 数据访问层 | 封装订单表的数据库操作 |
| User | 数据层 | 用户实体类，映射user表 |
| Dish | 数据层 | 菜品实体类，映射dish表 |
| OrderRecord | 数据层 | 订单实体类，映射order_record表 |
| DBUtil | 工具层 | 数据库连接和资源关闭的工具类 |

### 3.2 数据库设计

本系统使用MySQL数据库，数据库名为restaurant，采用InnoDB引擎，字符集为utf8mb4。数据库共包含三张数据表，表结构设计如下：

**（1）用户表（user）**

| 字段名 | 数据类型 | 约束 | 说明 |
|--------|---------|------|------|
| id | INT | PRIMARY KEY, AUTO_INCREMENT | 用户编号 |
| username | VARCHAR(50) | NOT NULL, UNIQUE | 用户名 |
| password | VARCHAR(50) | NOT NULL | 密码 |
| role | VARCHAR(10) | NOT NULL, DEFAULT 'customer' | 角色（admin/customer） |

**（2）菜品表（dish）**

| 字段名 | 数据类型 | 约束 | 说明 |
|--------|---------|------|------|
| id | INT | PRIMARY KEY, AUTO_INCREMENT | 菜品编号 |
| name | VARCHAR(100) | NOT NULL | 菜品名称 |
| price | DOUBLE | NOT NULL | 价格 |
| category | VARCHAR(50) | NOT NULL | 分类（主食/凉菜/热菜/饮品） |
| available | INT | NOT NULL, DEFAULT 1 | 是否可用（1可用/0下架） |

**（3）订单表（order_record）**

| 字段名 | 数据类型 | 约束 | 说明 |
|--------|---------|------|------|
| id | INT | PRIMARY KEY, AUTO_INCREMENT | 订单编号 |
| user_id | INT | NOT NULL, FOREIGN KEY → user(id) | 下单用户编号 |
| dish_id | INT | NOT NULL, FOREIGN KEY → dish(id) | 菜品编号 |
| quantity | INT | NOT NULL | 数量 |
| order_time | DATETIME | NOT NULL | 下单时间 |
| status | VARCHAR(10) | NOT NULL, DEFAULT '已下单' | 状态（已下单/已完成/已取消） |

**数据库E-R关系说明：**

- user表与order_record表：一对多关系，一个用户可对应多个订单；
- dish表与order_record表：一对多关系，一个菜品可出现在多个订单中；
- order_record表通过外键user_id和dish_id分别关联user表和dish表，保证数据参照完整性。

---

## 4 系统实现

### 4.1 项目整体架构

本系统项目采用IntelliJ IDEA开发，项目结构如下：

```
RestaurantOrder/
├── src/                        # Java源文件
│   ├── Main.java               # 程序入口
│   ├── User.java               # 用户实体类
│   ├── Dish.java               # 菜品实体类
│   ├── OrderRecord.java        # 订单实体类
│   ├── DBUtil.java             # 数据库连接工具类
│   ├── UserDAO.java            # 用户数据访问类
│   ├── DishDAO.java            # 菜品数据访问类
│   ├── OrderDAO.java           # 订单数据访问类
│   ├── LoginView.java          # 登录注册界面（Swing）
│   ├── AdminView.java          # 管理员界面（Swing）
│   └── CustomerView.java       # 顾客界面（Swing）
├── lib/                        # 依赖库
│   └── mysql-connector-java-8.0.27.jar
└── restaurant.sql              # 数据库建表脚本
```

### 4.2 数据库连接模块

DBUtil类是数据库连接的工具类，采用静态方法设计，负责加载MySQL驱动、获取数据库连接和关闭资源。

**关键代码：**

```java
public class DBUtil {
    private static final String URL =
        "jdbc:mysql://localhost:3306/restaurant?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL驱动加载失败");
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void close(Connection conn, Statement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
```

**实现说明：**

- 使用静态代码块加载MySQL JDBC驱动，确保驱动只加载一次；
- 数据库连接信息（URL、用户名、密码）集中配置，便于维护；
- 提供重载的close方法，支持不同场景下的资源释放。

### 4.3 实体类模块

系统定义了三个实体类，分别对应数据库中的三张表，采用标准的JavaBean规范设计，包含私有属性、构造方法、getter/setter方法和toString方法。

**（1）User类**

User类包含id、username、password、role四个属性，用于封装用户信息。登录成功后，系统根据role字段的值决定跳转到管理员界面还是顾客界面。提供了无参构造、三参构造（username, password, role）和四参构造（id, username, password, role）。

**（2）Dish类**

Dish类包含id、name、price、category、available五个属性。toString方法中对available字段进行了格式化处理，将数字1和0分别转换为"在售"和"已下架"的可读文本，并使用String.format格式化输出。

**（3）OrderRecord类**

OrderRecord类包含id、userId、dishId、dishName、username、quantity、orderTime、status等属性。其中dishName和username为显示辅助字段，不直接映射数据库列，用于在展示订单时显示菜品名和用户名，避免额外的查询。

### 4.4 数据访问层（DAO）模块

数据访问层封装了所有与数据库交互的操作，视图层通过调用DAO方法完成数据的增删改查，实现了表示层与数据层的解耦。所有DAO方法均使用PreparedStatement执行SQL，防止SQL注入攻击。

**（1）UserDAO类**

UserDAO类提供以下方法：

- `login(String username, String password)`：验证用户登录，登录成功返回User对象，失败返回null；
- `register(User user)`：注册新用户，默认角色为customer；
- `isUsernameExists(String username)`：检查用户名是否已存在，防止重复注册。

**关键代码（登录方法）：**

```java
public User login(String username, String password) {
    String sql = "SELECT * FROM user WHERE username=? AND password=?";
    Connection conn = DBUtil.getConnection();
    PreparedStatement pstmt = conn.prepareStatement(sql);
    pstmt.setString(1, username);
    pstmt.setString(2, password);
    ResultSet rs = pstmt.executeQuery();
    if (rs.next()) {
        return new User(rs.getInt("id"), rs.getString("username"),
            rs.getString("password"), rs.getString("role"));
    }
    return null;
}
```

**（2）DishDAO类**

DishDAO类提供以下方法：

- `getAllDishes()`：查询所有在售菜品（available=1），按分类排序；
- `getAllDishesAdmin()`：查询所有菜品（含已下架），供管理员使用；
- `addDish(Dish dish)`：添加新菜品；
- `deleteDish(int id)`：根据ID物理删除菜品；
- `updateDish(Dish dish)`：更新菜品的名称、价格和分类；
- `searchDishes(String keyword)`：按菜品名称进行模糊搜索（使用SQL LIKE语句）；
- `getDishById(int id)`：根据ID获取单个菜品信息。

**（3）OrderDAO类**

OrderDAO类提供以下方法：

- `createOrder(OrderRecord order)`：创建新订单，状态默认为"已下单"，下单时间为数据库服务器当前时间（NOW()）；
- `getOrdersByUser(int userId)`：查询指定用户的所有订单，通过JOIN查询获取菜品名称；
- `getAllOrders()`：查询所有订单，通过JOIN查询获取菜品名称和用户名；
- `updateOrderStatus(int id, String status)`：更新订单状态；
- `getOrderById(int id)`：根据ID获取单个订单信息。

### 4.5 视图层模块（Swing图形界面）

视图层采用Java Swing实现图形用户界面，替代了传统的控制台交互方式。每个视图类继承JFrame，通过事件监听器（ActionListener）响应用户操作，使用JOptionPane弹出对话框进行输入和提示，使用JTextArea显示列表数据。

**（1）LoginView（登录注册窗口）**

LoginView继承JFrame，是一个400×320像素的登录窗口。界面采用GridBagLayout布局，包含：

- 标题标签（"餐厅点餐系统"）；
- 用户名输入框（JTextField）；
- 密码输入框（JPasswordField）；
- 确认密码输入框（注册时显示，JPasswordField）；
- 登录/注册/退出三个按钮。

通过isRegisterMode标志控制界面在登录模式和注册模式之间切换。点击"注册"按钮后，界面显示确认密码输入框，按钮文字变为"确认注册"和"返回登录"。

**关键代码（登录逻辑）：**

```java
private void doLogin() {
    String username = usernameField.getText().trim();
    String password = new String(passwordField.getPassword());
    if (username.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this, "用户名和密码不能为空！");
        return;
    }
    User user = userDAO.login(username, password);
    if (user == null) {
        JOptionPane.showMessageDialog(this, "用户名或密码错误！");
        return;
    }
    this.setVisible(false);
    if ("admin".equals(user.getRole())) {
        new AdminView(user, this);
    } else {
        new CustomerView(user, this);
    }
}
```

**（2）AdminView（管理员窗口）**

AdminView继承JFrame，是一个700×500像素的管理窗口。界面采用BorderLayout布局：

- 顶部（North）：显示当前管理员用户名的标签；
- 左侧（West）：8个功能按钮（查看菜品、添加、修改、删除、搜索、查看订单、修改状态、退出登录），采用GridLayout排列；
- 中间（Center）：JTextArea显示操作结果，嵌入JScrollPane支持滚动。

添加和修改菜品时，通过JOptionPane弹出包含输入框和下拉框的面板（JPanel），用户填写信息后确认提交。删除菜品时弹出确认对话框。修改订单状态时弹出选项对话框（已完成/已取消）。

**（3）CustomerView（顾客窗口）**

CustomerView继承JFrame，结构与AdminView类似，700×500像素。左侧提供6个功能按钮（浏览、搜索、点餐下单、查看订单、取消订单、退出登录）。

下单流程：点击"点餐下单"后，先在文本区域显示菜品列表，然后弹出对话框让用户输入菜品编号和数量，系统计算总价后弹出确认框，用户确认后创建订单。

取消订单时系统自动验证订单归属权（只能取消自己的订单）和订单状态（已完成的订单不可取消）。

### 4.6 系统运行效果展示

**（1）登录窗口**

界面中央显示"餐厅点餐系统"标题，下方为用户名和密码输入框，底部为登录、注册、退出三个按钮。注册时额外显示确认密码输入框。

**（2）管理员主窗口**

顶部显示"欢迎，管理员 admin！"，左侧为8个操作按钮，右侧为白色文本显示区域。点击各功能按钮后弹出相应对话框进行操作，操作结果在右侧区域显示。

**（3）顾客主窗口**

顶部显示"欢迎，顾客名！"，左侧为6个操作按钮，右侧为菜品和订单列表显示区域。

**（4）添加菜品对话框**

弹出包含菜品名称输入框、价格输入框、分类下拉框（热菜/凉菜/主食/饮品）的表单，用户填写后点击确定添加。

**（5）下单确认对话框**

显示"确认下单：宫保鸡丁 x2 合计：76.00元"的确认信息，用户选择"是"或"否"。

---

## 5 系统测试

### 5.1 用户登录与注册测试

| 测试编号 | 测试项目 | 输入数据 | 预期结果 | 实际结果 | 是否通过 |
|---------|---------|---------|---------|---------|---------|
| T1 | 管理员登录 | 用户名：admin，密码：admin123 | 登录成功，打开管理员窗口 | 登录成功，显示管理员界面 | 通过 |
| T2 | 顾客登录 | 已注册的用户名和密码 | 登录成功，打开顾客窗口 | 登录成功，显示顾客界面 | 通过 |
| T3 | 密码错误 | 正确用户名，错误密码 | 弹出错误提示对话框 | 提示"用户名或密码错误" | 通过 |
| T4 | 用户名不存在 | 不存在的用户名 | 弹出错误提示对话框 | 提示"用户名或密码错误" | 通过 |
| T5 | 新用户注册 | 未注册的用户名和密码 | 注册成功提示 | 提示"注册成功" | 通过 |
| T6 | 重复用户名注册 | 已存在的用户名 | 弹出提示对话框 | 提示"该用户名已被注册" | 通过 |
| T7 | 密码不一致 | 两次输入不同密码 | 弹出提示对话框 | 提示"两次密码输入不一致" | 通过 |
| T8 | 空用户名登录 | 用户名为空 | 弹出提示对话框 | 提示"用户名和密码不能为空" | 通过 |

### 5.2 管理员功能测试

| 测试编号 | 测试项目 | 操作描述 | 预期结果 | 实际结果 | 是否通过 |
|---------|---------|---------|---------|---------|---------|
| T9 | 查看所有菜品 | 点击"查看所有菜品"按钮 | 右侧文本区显示所有菜品 | 正确显示全部菜品 | 通过 |
| T10 | 添加菜品 | 弹出对话框填写名称价格分类 | 提示添加成功 | 菜品成功添加 | 通过 |
| T11 | 修改菜品 | 输入ID后弹出对话框修改信息 | 提示修改成功 | 菜品信息已更新 | 通过 |
| T12 | 删除菜品 | 输入ID后确认删除 | 提示删除成功 | 菜品已删除 | 通过 |
| T13 | 搜索菜品 | 输入关键词搜索 | 右侧显示匹配结果 | 模糊搜索结果正确 | 通过 |
| T14 | 查看所有订单 | 点击"查看所有订单"按钮 | 右侧显示所有订单 | 订单列表正确显示 | 通过 |
| T15 | 更新订单状态 | 输入订单ID选择新状态 | 提示修改成功 | 订单状态已变更 | 通过 |
| T16 | 退出登录 | 点击"退出登录"按钮 | 关闭管理窗口，显示登录窗口 | 正确返回登录界面 | 通过 |

### 5.3 顾客功能测试

| 测试编号 | 测试项目 | 操作描述 | 预期结果 | 实际结果 | 是否通过 |
|---------|---------|---------|---------|---------|---------|
| T17 | 浏览菜品 | 点击"浏览菜品"按钮 | 右侧显示在售菜品 | 只显示available=1的菜品 | 通过 |
| T18 | 搜索菜品 | 输入关键词 | 右侧显示匹配结果 | 搜索结果正确 | 通过 |
| T19 | 正常下单 | 输入菜品ID和数量确认 | 提示下单成功 | 订单正确写入数据库 | 通过 |
| T20 | 查看我的订单 | 点击"查看我的订单"按钮 | 只显示当前用户的订单 | 订单数据正确 | 通过 |
| T21 | 取消订单 | 输入订单ID确认取消 | 提示取消成功 | 订单状态变为已取消 | 通过 |
| T22 | 取消他人订单 | 输入其他用户的订单ID | 弹出提示"无法操作他人订单" | 权限验证正确 | 通过 |
| T23 | 取消已完成订单 | 输入已完成的订单ID | 弹出提示"已完成的订单无法取消" | 状态验证正确 | 通过 |
| T24 | 下单数量为负数 | 输入负数数量 | 弹出提示"数量必须大于0" | 输入验证正确 | 通过 |
| T25 | 退出登录 | 点击"退出登录"按钮 | 关闭顾客窗口，显示登录窗口 | 正确返回登录界面 | 通过 |

---

## 6 总结

通过本次JAVA程序设计课程设计，我完成了基于Swing图形界面的餐厅点餐系统的设计与实现。在整个开发过程中，我将课堂上学到的Java面向对象编程思想、JDBC数据库编程、DAO设计模式以及Swing图形界面开发等知识运用到实际项目中，加深了对这些核心技术的理解和掌握。

**主要收获：**

1. **面向对象编程能力的提升**：通过将用户、菜品、订单等业务实体抽象为Java类，深刻理解了封装的意义——将数据和操作数据的方法组织在同一个类中，通过getter/setter方法控制对数据的访问。

2. **数据库编程能力的锻炼**：掌握了Java JDBC连接MySQL数据库的完整流程，包括加载驱动、获取连接、创建PreparedStatement、执行SQL、处理ResultSet和关闭资源等操作。理解了使用PreparedStatement防止SQL注入的重要性。

3. **Swing图形界面开发能力的培养**：通过LoginView、AdminView、CustomerView三个窗口类的编写，掌握了JFrame窗口创建、JPanel面板布局、JButton按钮事件处理、JOptionPane对话框弹出、JTextArea文本显示等Swing组件的使用方法。理解了事件驱动编程的思想——通过ActionListener监听用户操作并触发相应逻辑。

4. **软件架构设计能力的培养**：通过采用三层架构（表示层-数据访问层-数据层），体会到分层设计的好处——各层职责单一，层与层之间通过接口交互，降低了耦合度，便于后期维护和功能扩展。

5. **DAO设计模式的应用**：通过UserDAO、DishDAO、OrderDAO三个数据访问类的编写，理解了DAO模式将数据访问逻辑与业务逻辑分离的设计思想，使视图层代码更加简洁清晰。

**不足与改进方向：**

1. 界面布局可以进一步优化，例如使用JTable以表格形式展示菜品和订单数据，提升可读性；
2. 密码目前以明文存储，存在安全隐患，后续可引入MD5或SHA-256等加密算法；
3. 系统缺少连接池技术，高并发场景下数据库连接性能有待优化，可引入Druid或HikariCP连接池；
4. 可以引入配置文件（如properties文件）管理数据库连接信息，避免硬编码；
5. 可以增加菜品图片展示、订单统计图表等功能，丰富系统功能。

总体而言，本次课程设计让我在实践中巩固了Java编程基础，锻炼了独立分析和解决问题的能力，为今后的软件开发学习打下了良好的基础。

---

## 参考文献

[1] 明日科技. Java从入门到精通（第6版）[M]. 北京: 清华大学出版社, 2021.

[2] Bruce Eckel. Java编程思想（第4版）[M]. 陈昊鹏译. 北京: 机械工业出版社, 2007.

[3] 林信良. JDBC API教程与实例详解[M]. 北京: 清华大学出版社, 2018.

[4] 王珊, 萨师煊. 数据库系统概论（第5版）[M]. 北京: 高等教育出版社, 2014.

[5] Cay S. Horstmann. Java核心技术 卷I：基础知识（第12版）[M]. 林琪译. 北京: 机械工业出版社, 2022.

[6] MySQL 8.0 Reference Manual [EB/OL]. https://dev.mysql.com/doc/refman/8.0/en/.

---

> **排版说明**：中文用小四宋体，英文和数字用Times New Roman。提交时请将本报告内容复制到Word文档中并按要求调整格式。
