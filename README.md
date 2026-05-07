这是一个学生安全管理系统的项目，使用 Spring Boot 和 Java & Kotlin 开发。

# 技术栈
- 语言: Kotlin 2.1.0 / JDK 17
- 框架: Spring Boot 3.2.5
- 构建工具: Gradle 8.14.4
- 数据库: PostgreSQL 15+
- 缓存: Redis
- 认证授权: Sa-Token
- Excel 处理: EasyExcel
- 对象映射: MapStruct
- API 文档: SpringDoc OpenAPI
- ORM: MyBatis-Plus
- 日志: SLF4J + Logback


# 项目结构
```
StudentSecuritySystem/
├── build.gradle.kts                    # Gradle 构建配置，包含插件、依赖和编译参数
├── gradle/
│   └── wrapper/                        # Gradle Wrapper，当前固定为 8.14.4
├── src/
│   ├── main/
│   │   ├── kotlin/org/werun/studentsecuritysystem/
│   │   │   └── StudentSecuritySystemApplication.kt    # Spring Boot 启动类
│   │   └── resources/
│   │       ├── application.yaml        # 主配置文件
│   │       └── application-dev.yaml    # 开发环境配置（PostgreSQL、Redis）
│   └── test/
│       └── kotlin/                     # 测试代码目录
├── docs/
│   ├── BUILD.md                        # 构建流程说明，包含 Maven-Gradle 命令对照
│   └── INFO.md                         # 其他项目信息
└── README.md                           # 项目说明
```