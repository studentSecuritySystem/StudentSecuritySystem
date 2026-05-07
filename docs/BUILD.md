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
