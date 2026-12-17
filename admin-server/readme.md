# Spring Boot Microservices Monitoring with Actuator and Spring Boot Admin

## 1. Project Overview

This project demonstrates centralized monitoring of a microservices-based application using **Spring Boot Actuator** and **Spring Boot Admin**.

The system contains two independent microservices:

- **Customer Service:** Manages customer-related operations and uses MySQL as its database.
- **Order Service:** Manages order-related operations and uses an H2 in-memory database.

To monitor both services from a centralized location, Spring Boot Actuator and Spring Boot Admin have been integrated into the existing microservices.

A separate **Admin Server** provides a centralized dashboard where developers can observe the status and monitoring information of registered applications.

## 2. Project Objectives

The main objectives of this implementation are:

- Integrate Spring Boot Actuator into existing microservices.
- Expose application health and monitoring endpoints.
- Register microservices with a centralized Spring Boot Admin Server.
- Monitor multiple independent applications from one dashboard.
- Inspect application health, metrics, JVM information, and other available monitoring details.
- Improve visibility and troubleshooting in a distributed application environment.

## 3. System Architecture

The project consists of three Spring Boot applications.

| Application | Port | Responsibility | Database |
|---|---:|---|---|
| Customer Service | 8081 | Customer management | MySQL |
| Order Service | 8082 | Order management | H2 |
| Admin Server | 8888 | Centralized application monitoring | Not required for business data |

### Architecture Diagram

```text
                 Spring Boot Admin Server
                         Port 8888
                             |
                   Centralized Dashboard
                             |
                 -----------------------
                 |                     |
          Customer Service       Order Service
             Port 8081             Port 8082
                 |                     |
               MySQL                  H2
```

Both microservices expose monitoring endpoints through Actuator and register with the Admin Server through the Spring Boot Admin Client.

## 4. Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot 4.2.0 | Application framework |
| Maven | Dependency management and build tool |
| Spring Boot Actuator | Application monitoring endpoints |
| Spring Boot Admin | Centralized monitoring dashboard |
| Spring Boot Admin Client | Registers microservices with the Admin Server |
| Spring Boot Admin Server | Receives registrations and provides the dashboard |
| Spring Data JPA | Database interaction |
| MySQL | Customer Service database |
| H2 Database | Order Service database |

## 5. Project Structure

```text
CustomerOrderMicroservices/
│
├── customer-service/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       └── resources/
│   │           └── application.properties
│   └── pom.xml
│
├── order-service/
│   └── order-service/
│       ├── src/
│       │   └── main/
│       │       ├── java/
│       │       └── resources/
│       │           └── application.properties
│       └── pom.xml
│
└── admin-server/
    ├── src/
    │   ├── main/
    │   │   ├── java/
    │   │   │   └── com/example/adminserver/
    │   │   │       └── AdminServerApplication.java
    │   │   └── resources/
    │   │       └── application.properties
    │   └── test/
    └── pom.xml
```

## 6. Implementation Details

### 6.1 Spring Boot Actuator

Spring Boot Actuator was added to both Customer Service and Order Service.

Actuator provides endpoints that expose useful information about a running application.

The following configuration was added to each microservice's `application.properties`:

```properties
management.endpoints.web.exposure.include=*
management.endpoint.health.show-details=always
```

This configuration exposes Actuator endpoints over HTTP and provides additional health information.

Important Actuator endpoints include:

| Endpoint | Purpose |
|---|---|
| `/actuator/health` | Checks application health |
| `/actuator/info` | Displays application information |
| `/actuator/metrics` | Provides application metrics |
| `/actuator/env` | Displays environment properties, subject to exposure and security settings |
| `/actuator/loggers` | Provides logger configuration information |

### 6.2 Spring Boot Admin Client

The Spring Boot Admin Client dependency was added to both microservices.

Dependency:

```xml
<dependency>
    <groupId>de.codecentric</groupId>
    <artifactId>spring-boot-admin-starter-client</artifactId>
    <version>4.2.0</version>
</dependency>
```

The following configuration connects each microservice to the Admin Server:

```properties
spring.boot.admin.client.url=http://localhost:8888
```

Each microservice also has an application name:

Customer Service:

```properties
spring.application.name=Customer-Service
```

Order Service:

```properties
spring.application.name=Order-Service
```

The Admin Client uses this configuration to register the application with the Admin Server.

### 6.3 Spring Boot Admin Server

A separate Spring Boot project named `admin-server` was created.

The Admin Server dependency:

```xml
<dependency>
    <groupId>de.codecentric</groupId>
    <artifactId>spring-boot-admin-starter-server</artifactId>
    <version>4.2.0</version>
</dependency>
```

The main application class:

```java
package com.example.adminserver;

import de.codecentric.boot.admin.server.config.EnableAdminServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableAdminServer
public class AdminServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(AdminServerApplication.class, args);
    }
}
```

**Important annotations:**

- `@SpringBootApplication`: Configures the main Spring Boot application.
- `@EnableAdminServer`: Activates Spring Boot Admin Server functionality.

The Admin Server runs on port 8888:

```properties
spring.application.name=Admin-Server
server.port=8888
```

## 7. How to Run the Application

Start the applications in the following order:

1. Start the MySQL database server.
2. Run `CustomerServiceApplication`.
3. Run `OrderServiceApplication`.
4. Run `AdminServerApplication`.

Make sure each application starts successfully before proceeding.

### Application URLs

| Application | URL |
|---|---|
| Customer Service | http://localhost:8081 |
| Order Service | http://localhost:8082 |
| Admin Dashboard | http://localhost:8888 |

## 8. Testing and Verification

### 8.1 Test Customer Service Health

Open:

http://localhost:8081/actuator/health

Expected response when healthy:

```json
{
  "status": "UP"
}
```

### 8.2 Test Order Service Health

Open:

http://localhost:8082/actuator/health

Expected response when healthy:

```json
{
  "status": "UP"
}
```

### 8.3 Test the Admin Dashboard

Open:

http://localhost:8888

Verify that Customer Service and Order Service appear as registered applications.

The dashboard allows developers to inspect the monitoring information exposed by the registered applications.

## 9. Main Features of the Dashboard

The Spring Boot Admin dashboard provides a centralized place to inspect registered applications.

Its available features can include:

- **Application Status:** Shows the monitoring status of registered applications.
- **Health Monitoring:** Displays health information for each service.
- **Metrics:** Provides information about JVM memory, CPU, HTTP requests, and other measurements.
- **Environment Information:** Displays available application environment properties.
- **Loggers:** Allows inspection and supported runtime changes to logging levels.
- **Threads:** Provides information about application threads.
- **Wallboard:** Provides an overview of registered applications and their monitoring status.
- **Journal:** Displays recorded application registration and status-related events.

The available features depend on the exposed Actuator endpoints and the Spring Boot Admin configuration.

## 10. Benefits of This Implementation

1. **Centralized Monitoring:** Multiple microservices can be monitored from one dashboard.
2. **Health Visibility:** Developers can identify services that are healthy or unavailable.
3. **Performance Monitoring:** Metrics provide information about application resource usage and performance.
4. **Easier Troubleshooting:** Monitoring information helps developers investigate problems.
5. **Independent Databases:** Each microservice can continue using its own database while being monitored centrally.
6. **Preserved Business Logic:** Monitoring was added without replacing the existing customer and order management functionality.

## 11. Important Security Considerations

The configuration exposes all Actuator endpoints for this local learning and demonstration environment.

```properties
management.endpoints.web.exposure.include=*
```

For production applications, do not expose every management endpoint publicly. Restrict access to sensitive endpoints and secure the Admin Server and its clients using appropriate authentication, authorization, and network controls.

## 12. Conclusion

This implementation extends the existing Customer and Order microservices with centralized monitoring capabilities.

Spring Boot Actuator exposes monitoring information, Spring Boot Admin Client registers the microservices, and Spring Boot Admin Server provides a centralized dashboard.

As a result, developers can monitor multiple independent microservices from one location without changing their existing business logic or database architecture.

**Project:** Spring Boot Actuator and Spring Boot Admin Monitoring  
**Branch:** `lab-10-spring-boot-admin-monitoring`