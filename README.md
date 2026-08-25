# Spring Cloud + gRPC Demo

一个基于 **Java 17、Spring Boot 3.3、Spring Cloud 2023、Eureka 与 gRPC** 的 Maven 多模块示例。

## 调用链

```text
HTTP Client
    |
    | GET /api/hello?name=Baltan
    v
grpc-consumer :8080
    |
    | gRPC（通过 Eureka 发现 grpc-provider）
    v
grpc-provider :9091
    |
    v
JSON: {"message":"Hello, Baltan!","servedBy":"grpc-provider"}
```

## 模块

| 模块 | 作用 | 端口 |
| --- | --- | --- |
| `grpc-api` | Proto 契约及生成的 Java/gRPC Stub | - |
| `discovery-server` | Eureka 注册中心 | 8761 |
| `grpc-provider` | 实现 `GreeterService` gRPC 服务 | HTTP 8081 / gRPC 9091 |
| `grpc-consumer` | 暴露 REST 接口并调用 gRPC 服务 | 8080 |

## 环境要求

- JDK 17 或更高版本
- Maven 3.9+

项目按 Java 17 编译；在 JDK 22 下也已进行构建验证。

## 构建与测试

在项目根目录执行：

```bash
mvn clean test
mvn clean package
```

`grpc-api` 会通过 Maven 插件自动下载 `protoc` 和 `protoc-gen-grpc-java`，并生成消息类及 Stub。

## 启动

请打开三个终端，并严格按顺序启动：

```bash
mvn -pl discovery-server spring-boot:run
```

```bash
mvn -pl grpc-provider -am spring-boot:run
```

```bash
mvn -pl grpc-consumer -am spring-boot:run
```

如果 Maven 在聚合根目录对 `spring-boot:run` 选择了父 POM，可先安装模块，再进入各模块启动：

```bash
mvn install -DskipTests
cd discovery-server && mvn spring-boot:run
cd ../grpc-provider && mvn spring-boot:run
cd ../grpc-consumer && mvn spring-boot:run
```

也可以在 IntelliJ IDEA 中依次运行：

1. `DiscoveryServerApplication`
2. `GrpcProviderApplication`
3. `GrpcConsumerApplication`

Eureka 控制台：<http://localhost:8761>

## 调用示例

```bash
curl "http://localhost:8080/api/hello?name=Baltan"
```

预期响应：

```json
{
  "message": "Hello, Baltan!",
  "servedBy": "grpc-provider"
}
```

## 关键说明

- provider 在 Eureka 实例元数据中注册 `gRPC_port=9091`。
- consumer 使用 `discovery:///grpc-provider`，由 gRPC Spring Boot Starter 结合 Spring Cloud Discovery 定位服务实例。
- 示例使用明文 gRPC，仅用于本地开发；生产环境应启用 TLS、超时、重试、鉴权和可观测性。
