# JsonView

## 介绍
JsonView 是一个功能强大的 JSON 格式化查看工具，支持 JSON/XML 格式化、树形结构展示、节点复制等功能。

## 功能特性
- JSON 格式化与语法高亮
- XML 格式化与转换
- 树形结构展示 JSON 数据
- 支持节点路径复制、键值复制等操作
- 多标签页支持

## 可执行文件
可执行文件位于 `/JsonView/bin` 目录

## 依赖信息
| 依赖 | 版本 | 说明 |
|------|------|------|
| dom4j | 1.6.1 | XML 处理 |
| fastjson | 1.2.75 | JSON 解析 |
| commons-lang | 2.6 | 通用工具类 |
| rsyntaxtextarea | 2.6.1 | 语法高亮文本编辑器 |
| org-openide-windows | RELEASE100 | NetBeans 窗口 API |
| org-netbeans-swing-tabcontrol | 200804211638 | NetBeans 标签控件 |
| org-openide-awt | 200804211638 | NetBeans AWT 工具 |
| org-openide-util | 200804211638 | NetBeans 工具类 |

## 构建项目
```bash
mvn clean package
```

## 测试说明
项目包含单元测试，测试代码位于 `src/test/java` 目录下。

### 运行测试
```bash
mvn test
```

### 测试覆盖率
测试覆盖了核心业务逻辑，包括：
- `Kit` 类：JSON/XML 处理工具方法
- 节点创建与解析功能
- XML 转 Map 功能
- Map 字符串转 JSON 功能

### 生成测试覆盖率报告
```bash
mvn test jacoco:report
```

## 联系方式
- 邮箱：beetle082@163.com
- QQ：275951533

## 源码地址
- https://gitee.com/beetle082/JsonView
- https://github.com/hao117/JsonView

![UI截图](./img/ui.png)
