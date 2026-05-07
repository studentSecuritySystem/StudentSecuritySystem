# 构建说明

## 1. 环境要求

- JDK：`17`
- Gradle：使用项目自带 Wrapper（已固定为 `8.14.4`）
	- 配置位置：`gradle/wrapper/gradle-wrapper.properties`
	- 首次执行 `gradlew` 时会自动下载该版本 Gradle 到本机缓存

## 2. 推荐构建流程（Windows）

在项目根目录执行：

```powershell
.\gradlew.bat --version
.\gradlew.bat clean build
```

若只做快速编译检查（不跑测试）：

```powershell
.\gradlew.bat clean build -x test
```

## Maven 和 Gradle 命令对照

下面是从 Maven 迁移到 Gradle 时最常用的命令映射。

| Maven 命令 | Gradle 命令 | 作用 |
| --- | --- | --- |
| `mvn clean` | `gradlew.bat clean` | 清理上一次构建产物，删除 `build/` 或 `target/` 目录。 |
| `mvn test` | `gradlew.bat test` | 只执行测试，不打包。 |
| `mvn package` | `gradlew.bat build` | 编译、测试并生成可分发产物。 |
| `mvn install` | `gradlew.bat publishToMavenLocal` | 将产物安装到本机 Maven 仓库，供其他项目引用。 |
| `mvn -DskipTests package` | `gradlew.bat build -x test` | 构建项目但跳过测试，适合快速检查。 |
| `mvn spring-boot:run` | `gradlew.bat bootRun` | 直接启动 Spring Boot 应用。 |
| `mvn dependency:tree` | `gradlew.bat dependencies` | 查看依赖树，排查冲突和版本传递关系。 |

说明：

- Gradle 通常通过 Wrapper 执行，推荐始终使用 `gradlew.bat`，而不是系统里单独安装的 Gradle。
- Maven 的 `install` 更像是把当前项目“装到本地仓库”；Gradle 场景下通常用 `publishToMavenLocal`，前提是项目已经配置了 `maven-publish` 插件。
- Gradle 的 `build` 已经包含编译、测试、检查等标准生命周期，和 Maven 的 `package` 更接近，但习惯上团队常把它当作“完整构建”来用。

### 常见迁移建议

- Maven 侧重“生命周期阶段”，例如 `clean`、`test`、`package`、`install`。
- Gradle 侧重“任务”，例如 `clean`、`test`、`build`、`bootRun`。
- 迁移时不用强行一一对应，只要记住：
	- 想清理就用 `clean`
	- 想验证就用 `test`
	- 想打包就用 `build`
	- 想本地安装就用 `publishToMavenLocal`

## 3. 产物位置

构建成功后，Jar 包默认在：

- `build/libs/`

常见产物：

- 可运行 Spring Boot Jar：`build/libs/StudentSecuritySystem-0.0.1-SNAPSHOT.jar`
- Plain Jar：`build/libs/StudentSecuritySystem-0.0.1-SNAPSHOT-plain.jar` 

> Spring Boot Jar 包内嵌了所有依赖，适合直接运行；Plain Jar 仅包含项目代码，需配合依赖使用。

## 4. 运行 Jar

```powershell
java -jar .\build\libs\StudentSecuritySystem-0.0.1-SNAPSHOT.jar
```

## 5. 常见问题

- 报错找不到 Java 17：请先切换 `JAVA_HOME` 到 JDK 17。
- 首次构建速度慢：通常是 Gradle 依赖与 Wrapper 首次下载，属于正常现象。
- 如果有 Gradle 后台进程导致环境切换后异常：

```powershell
.\gradlew.bat --stop
```
