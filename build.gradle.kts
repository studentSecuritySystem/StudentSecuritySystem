plugins {
    kotlin("jvm") version "2.1.0"
    kotlin("plugin.spring") version "2.1.0"
    kotlin("kapt") version "2.1.0"
    id("org.springframework.boot") version "3.2.5"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "org.werun"
version = "0.0.1-SNAPSHOT"
description = "StudentSecuritySystem"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

repositories {
    mavenCentral()
}

// Third-party library versions (tweakable)
val springBootBomVersion = "3.2.5"
val mapstructVersion = "1.5.5.Final"
val mybatisPlusVersion = "3.5.4"
val postgresqlVersion = "42.6.0"
val saTokenVersion = "1.44.0"
val easyExcelVersion = "3.3.2"
val springdocVersion = "2.2.0"

dependencyManagement {
    imports {
        mavenBom("org.springframework.boot:spring-boot-dependencies:${springBootBomVersion}")
    }
}

dependencies {
    // Spring / Kotlin
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")

    // Database
    runtimeOnly("org.postgresql:postgresql:${postgresqlVersion}")

    // MyBatis-Plus (ORM)
    implementation("com.baomidou:mybatis-plus-spring-boot3-starter:${mybatisPlusVersion}")

    // Redis
    implementation("org.springframework.boot:spring-boot-starter-data-redis")

    // Sa-Token (authentication/authorization)
    implementation("cn.dev33:sa-token-spring-boot3-starter:${saTokenVersion}")

    // EasyExcel for Excel handling
    implementation("com.alibaba:easyexcel:${easyExcelVersion}")

    // MapStruct (object mapping)
    implementation("org.mapstruct:mapstruct:${mapstructVersion}")
    kapt("org.mapstruct:mapstruct-processor:${mapstructVersion}")

    // SpringDoc OpenAPI (API docs)
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:${springdocVersion}")

    // Logging (SLF4J + Logback is provided by Spring Boot starter)

    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // Optional: configuration processor
    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")
}

// Kotlin compiler options and JVM target
kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        languageVersion.set(org.jetbrains.kotlin.gradle.dsl.KotlinVersion.KOTLIN_1_9)
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
