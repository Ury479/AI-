# ====== 构建阶段：用 Maven 打包 Spring Boot 应用 ======
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app

# 只拷贝 pom.xml 先拉依赖（提高构建缓存利用率）
COPY pom.xml .
RUN mvn -B -q dependency:go-offline

# 再拷贝源码并打包
COPY src ./src
RUN mvn -B -DskipTests clean package

# ====== 运行阶段：用 JRE 运行 jar ======
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# 拷贝上一步生成的 jar，这里用通配符 *.jar
COPY --from=build /app/target/*.jar app.jar

# Spring Boot 默认 8080 端口
EXPOSE 8080

# 启动命令
ENTRYPOINT ["java", "-jar", "app.jar"]
