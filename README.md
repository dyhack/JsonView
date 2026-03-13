# JsonView

## 项目介绍

JsonView 是一个功能强大的 JSON 格式化查看工具，采用 Java Swing 开发。它提供了直观的图形界面，支持 JSON 数据的格式化、解析、树形展示，以及 XML 与 JSON 之间的相互转换。

### 主要功能

- **JSON 格式化**：支持 JSON 字符串的美化格式化显示
- **树形结构展示**：以树形结构直观展示 JSON 数据层次
- **XML 转换**：支持 XML 与 JSON 之间的相互转换
- **Map 格式转换**：支持 Map 字符串转换为 JSON
- **文件操作**：支持打开和保存 JSON/XML 文件
- **节点操作**：支持复制节点键名、键值、路径等
- **文本查找**：支持在 JSON 文本和树节点中查找内容
- **多标签页**：支持多标签页同时查看多个 JSON 文件

## 技术栈

- **开发语言**：Java 8
- **GUI 框架**：Java Swing
- **JSON 处理**：Fastjson 1.2.75
- **XML 处理**：dom4j 1.6.1
- **代码编辑**：RSyntaxTextArea 2.6.1
- **标签页组件**：NetBeans Swing TabControl

## 依赖信息

### 核心依赖

| 依赖名称 | 版本 | 说明 |
|---------|------|------|
| dom4j | 1.6.1 | XML 解析库 |
| fastjson | 1.2.75 | JSON 处理库 |
| commons-lang | 2.6 | Apache 工具类库 |
| rsyntaxtextarea | 2.6.1 | 代码编辑器组件 |
| org-netbeans-swing-tabcontrol | RELEASE113 | 标签页控制组件 |
| org-openide-awt | RELEASE113 | NetBeans AWT 工具类 |
| org-openide-util | RELEASE113 | NetBeans 工具类 |
| org-openide-windows | RELEASE113 | NetBeans 窗口管理组件 |

### 测试依赖

| 依赖名称 | 版本 | 说明 |
|---------|------|------|
| JUnit | 4.13.2 | 单元测试框架 |

## 项目结构

```
JsonView/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── cy/jsonview/
│   │   │       ├── code/           # 核心代码
│   │   │       │   ├── Kit.java    # 工具类
│   │   │       │   ├── Log.java    # 日志类
│   │   │       │   ├── MainApp.java # 主程序
│   │   │       │   └── ...
│   │   │       └── listener/       # 事件监听器
│   │   │           ├── FileOpenActionListener.java
│   │   │           ├── FileSaveActionListener.java
│   │   │           ├── FindActionListener.java
│   │   │           └── ...
│   │   └── resources/              # 资源文件
│   └── test/
│       └── java/
│           └── cy/jsonview/
│               ├── code/           # 核心代码单元测试
│               │   ├── KitTest.java
│               │   └── LogTest.java
│               └── listener/       # 监听器单元测试
│                   └── TreeNodeMenuItemActionListenerTest.java
├── lib/                            # 本地依赖库
├── bin/                            # 可执行文件输出目录
├── pom.xml                         # Maven 配置文件
└── README.md                       # 项目说明文档
```

## 构建与运行

### 环境要求

- JDK 1.8 或更高版本
- Maven 3.6 或更高版本

### 构建项目

项目依赖已配置为从 Maven Central 自动下载，无需手动安装本地依赖。

### 编译项目

```bash
mvn clean compile
```

### 运行测试

```bash
mvn test
```

### 打包项目

```bash
mvn clean package
```

打包完成后，可执行文件将生成在 `bin/` 目录下：
- `jsonview.jar` - 可执行的 JAR 文件
- `jsonView.exe` - Windows 可执行文件

## 测试说明

### 测试覆盖率

项目已配置完整的单元测试，覆盖核心业务逻辑：

- **KitTest**：测试工具类 Kit 的各种方法，包括树节点创建、字符串解析、XML/JSON 转换等
- **LogTest**：测试日志记录功能
- **TreeNodeMenuItemActionListenerTest**：测试树节点菜单项事件监听器

### 运行测试

执行以下命令运行所有单元测试：

```bash
mvn test
```

### 测试结果

当前测试统计：
- 测试类数量：3 个
- 测试方法数量：51 个
- 通过率：100%

## 使用说明

### 启动程序

双击 `bin/jsonView.exe` 或运行：

```bash
java -jar bin/jsonview.jar
```

### 基本操作

1. **打开文件**：点击"文件"菜单 -> "打开文件"，选择 JSON 或 XML 文件
2. **格式化 JSON**：点击工具栏上的"格式化 JSON(F)"按钮
3. **XML 转 JSON**：点击"XML->JSON"按钮
4. **节点操作**：在右侧树形结构中右键点击节点，可进行复制操作
5. **查找内容**：使用"文本查找"或"节点查找"功能

## 联系方式

- 邮箱：beetle082@163.com
- QQ：275951533

## 源码地址

- Gitee：https://gitee.com/beetle082/JsonView
- GitHub：https://github.com/hao117/JsonView

## 许可证

本项目采用开源许可证，详见 LICENSE 文件。

## 更新日志

### v2.3.3
- 更新 org-openide-windows 依赖版本
- 添加完整的单元测试
- 优化项目文档
