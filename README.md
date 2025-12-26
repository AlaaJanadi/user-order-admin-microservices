# User Order Admin Microservices

A comprehensive Spring Boot microservices architecture demonstrating service discovery, API Gateway, and inter-service communication with proper error handling.

## 📋 Table of Contents

- [Architecture Overview](#architecture-overview)
- [Technologies Used](#technologies-used)
- [Microservices](#microservices)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [API Endpoints](#api-endpoints)
- [Error Handling](#error-handling)
- [Service Communication](#service-communication)
- [Project Structure](#project-structure)

## 🏗️ Architecture Overview

This project implements a microservices architecture with the following components:

```
┌─────────────────┐
│   API Gateway   │  (Port 8080)
│   (Routing)     │
└────────┬────────┘
         │
    ┌────┴────────────────┐
    │                     │
┌───▼──────────┐   ┌─────▼────────┐
│ User Service │   │ Order Admin  │
│ (Port 8081)  │   │ (Port 8082)  │
└──────────────┘   └──────────────┘
         │                │
         └────────┬───────┘
                  │
         ┌────────▼────────┐
         │ Eureka Server   │
         │   (Port 8761)   │
         └─────────────────┘
```

### Communication Flow

1. **Client** → **API Gateway** (Port 8080)
2. **API Gateway** → **Eureka** (Service Discovery)
3. **API Gateway** → **User Service** or **Order Admin** (Load Balanced)
4. **Order Admin** → **User Service** (RestTemplate & WebClient)

## 🚀 Technologies Used

### Core Framework
- **Spring Boot 3.3.6** - Application framework
- **Spring Cloud 2023.0.3** - Microservices infrastructure
- **Java 21** - Programming language

### Spring Cloud Components
- **Spring Cloud Gateway** - API Gateway and routing
- **Netflix Eureka** - Service discovery and registration
- **Spring Cloud LoadBalancer** - Client-side load balancing

### Data & Persistence
- **Spring Data JPA** - Data access layer
- **H2 Database** - In-memory database
- **Hibernate** - ORM implementation

### Security & Validation
- **Spring Security** - Authentication and authorization (User Service)
- **Jakarta Validation** - Request validation
- **BCrypt** - Password encoding

### Communication
- **RestTemplate** - Synchronous HTTP client (Load Balanced)
- **WebClient** - Reactive HTTP client (Load Balanced)
- **Spring WebFlux** - Reactive web framework

### Additional
- **Spring Boot Actuator** - Monitoring and health checks
- **Lombok** (optional) - Boilerplate code reduction
- **Maven** - Dependency management

## 📦 Microservices

### 1. Eureka Server (Port 8761)

**Purpose:** Service registry and discovery server

**Key Features:**
- Centralized service registry
- Health monitoring of registered services
- Dashboard UI at `http://localhost:8761`

**Configuration:**
```yaml
eureka:
  client:
    register-with-eureka: false
    fetch-registry: false
```

### 2. API Gateway (Port 8080)

**Purpose:** Single entry point for all client requests with intelligent routing

**Key Features:**
- Route requests to appropriate microservices
- Load balancing across service instances
- Service discovery integration
- Centralized routing logic

**Routes:**
- `/users/**` → User Service
- `/orders/**` → Order Admin Service
- `/admin/**` → Order Admin Service

**Technologies:**
- Spring Cloud Gateway
- WebFlux (Non-blocking)
- Eureka Client
- LoadBalancer

### 3. User Service (Port 8081)

**Purpose:** User management and authentication

**Key Features:**
- User registration with password encryption
- User retrieval and management
- Spring Security integration
- H2 in-memory database

**Endpoints:**
- `POST /users/register` - Register new user
- `GET /users` - Get all users
- `GET /users/{id}` - Get user by ID

**Database:** `jdbc:h2:mem:userdb`

**Technologies:**
- Spring Boot Web
- Spring Data JPA
- Spring Security
- BCrypt Password Encoder
- Jakarta Validation

### 4. Order Admin Service (Port 8082)

**Purpose:** Order management and administration

**Key Features:**
- Order creation with user validation
- Order retrieval and filtering
- Inter-service communication with User Service
- Dual HTTP client support (RestTemplate & WebClient)
- H2 in-memory database

**Endpoints:**
- `POST /orders` - Create new order (validates user exists)
- `GET /admin/orders` - Get all orders
- `GET /admin/orders/{orderId}` - Get order by ID
- `GET /admin/users/{userId}/orders` - Get orders by user ID

**Database:** `jdbc:h2:mem:orderdb`

**Service Communication:**
- **RestTemplate** (Load Balanced) - Used for user existence check during order creation
- **WebClient** (Load Balanced) - Used for user validation when fetching user orders

## 🔧 Prerequisites

- **Java 21** or higher
- **Maven 3.8+** 
- **Git**
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code)

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/user-order-admin-microservices.git
cd user-order-admin-microservices
```

### 2. Build All Services

```bash
# Build all projects
cd eureka-server && mvn clean install && cd ..
cd api-gateway && mvn clean install && cd ..
cd user-service && mvn clean install && cd ..
cd order-admin && mvn clean install && cd ..
```

### 3. Start Services (In Order)

**Step 1: Start Eureka Server** (Wait for it to fully start)
```bash
cd eureka-server
mvn spring-boot:run
```
Access Eureka Dashboard: `http://localhost:8761`

**Step 2: Start User Service**
```bash
cd user-service
mvn spring-boot:run
```

**Step 3: Start Order Admin Service**
```bash
cd order-admin
mvn spring-boot:run
```

**Step 4: Start API Gateway**
```bash
cd api-gateway
mvn spring-boot:run
```

### 4. Verify Services

Check Eureka Dashboard (`http://localhost:8761`) to ensure all services are registered:
- API-GATEWAY
- USER-SERVICE
- ORDER-ADMIN

## 📡 API Endpoints

### Through API Gateway (Port 8080)

#### User Service Endpoints

**Register User**
```http
POST http://localhost:8080/users/register
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "password123"
}
```

**Get All Users**
```http
GET http://localhost:8080/users
```

**Get User by ID**
```http
GET http://localhost:8080/users/1
```

#### Order Admin Endpoints

**Create Order**
```http
POST http://localhost:8080/orders
Content-Type: application/json

{
  "userId": 1,
  "total": 99.99
}
```

**Get All Orders**
```http
GET http://localhost:8080/admin/orders
```

**Get Order by ID**
```http
GET http://localhost:8080/admin/orders/1
```

**Get Orders by User ID**
```http
GET http://localhost:8080/admin/users/1/orders
```

### Direct Service Access

You can also access services directly (bypassing API Gateway):

- **User Service:** `http://localhost:8081/users`
- **Order Admin:** `http://localhost:8082/orders` or `http://localhost:8082/admin/orders`

## ⚠️ Error Handling

The project implements comprehensive error handling with custom exceptions and standardized error responses.

### Custom Exceptions

**Order Admin Service:**
- `ResourceNotFoundException` - Resource not found (404)
- `UserNotFoundException` - User doesn't exist (404)
- `InvalidRequestException` - Invalid input data (400)
- `ServiceCommunicationException` - Inter-service communication failure (503)

**User Service:**
- `ResourceNotFoundException` - Resource not found (404)
- `DuplicateResourceException` - Duplicate entry (409)
- `InvalidRequestException` - Invalid input data (400)

### Error Response Format

```json
{
  "timestamp": "2025-12-26T10:30:45",
  "status": 404,
  "error": "Not Found",
  "message": "User not found with id: '123'",
  "path": "/orders",
  "details": ["Optional validation details"]
}
```

### Global Exception Handling

Both services use `@ControllerAdvice` for centralized exception handling:
- Validation errors (400)
- Not found errors (404)
- Duplicate resource errors (409)
- Service communication errors (503)
- Internal server errors (500)

### Request Validation

Input validation using Jakarta Validation annotations:

**Order Request:**
- `userId`: Required, not null
- `total`: Required, greater than zero

**User Registration:**
- `email`: Required, valid email format
- `password`: Required, minimum 6 characters

## 🔄 Service Communication

### Order Admin → User Service

The Order Admin service communicates with User Service using two approaches:

#### 1. RestTemplate (Synchronous)
Used in `POST /orders` endpoint:
```java
@Bean
@LoadBalanced
public RestTemplate restTemplate() {
    return new RestTemplate();
}
```

#### 2. WebClient (Reactive)
Used in `GET /admin/users/{userId}/orders` endpoint:
```java
@Bean
@LoadBalanced
public WebClient.Builder webClientBuilder() {
    return WebClient.builder();
}
```

### Load Balancing

Both clients use `@LoadBalanced` annotation for client-side load balancing through Spring Cloud LoadBalancer:
- Automatic service discovery via Eureka
- Round-robin load balancing
- Automatic failover

### Service URLs

Services use logical service names instead of hardcoded URLs:
```yaml
user:
  service:
    url: http://user-service  # Resolved via Eureka
```

## 📁 Project Structure

```
user-order-admin-microservices/
├── eureka-server/
│   ├── src/main/java/
│   │   └── com/alaaaljanadi/eureka_server/
│   │       └── EurekaServerApplication.java
│   ├── src/main/resources/
│   │   └── application.yaml
│   └── pom.xml
│
├── api-gateway/
│   ├── src/main/java/
│   │   └── com/alaaaljanadi/api_gateway/
│   │       └── ApiGatewayApplication.java
│   ├── src/main/resources/
│   │   └── application.yaml
│   └── pom.xml
│
├── user-service/
│   ├── src/main/java/
│   │   └── com/alaaaljanadi/user_service/
│   │       ├── UserServiceApplication.java
│   │       ├── controller/
│   │       │   └── UserController.java
│   │       ├── service/
│   │       │   └── UserService.java
│   │       ├── entity/
│   │       │   └── User.java
│   │       ├── repo/
│   │       │   └── UserRepository.java
│   │       ├── dto/
│   │       │   ├── RegisterRequest.java
│   │       │   ├── UserResponse.java
│   │       │   └── ErrorResponse.java
│   │       ├── exception/
│   │       │   ├── GlobalExceptionHandler.java
│   │       │   ├── ResourceNotFoundException.java
│   │       │   ├── DuplicateResourceException.java
│   │       │   └── InvalidRequestException.java
│   │       ├── mapper/
│   │       │   └── UserMapper.java
│   │       └── config/
│   │           ├── AppConfig.java
│   │           └── SecurityConfig.java
│   ├── src/main/resources/
│   │   └── application.yaml
│   └── pom.xml
│
├── order-admin/
│   ├── src/main/java/
│   │   └── com/alaaaljanadi/order_admin/
│   │       ├── OrderAdminApplication.java
│   │       ├── controller/
│   │       │   ├── OrderController.java
│   │       │   └── AdminController.java
│   │       ├── service/
│   │       │   └── OrderService.java
│   │       ├── entity/
│   │       │   └── Order.java
│   │       ├── repo/
│   │       │   └── OrderRepository.java
│   │       ├── dto/
│   │       │   ├── OrderRequestDto.java
│   │       │   └── ErrorResponse.java
│   │       ├── exception/
│   │       │   ├── GlobalExceptionHandler.java
│   │       │   ├── ResourceNotFoundException.java
│   │       │   ├── UserNotFoundException.java
│   │       │   ├── InvalidRequestException.java
│   │       │   └── ServiceCommunicationException.java
│   │       ├── client/
│   │       │   ├── UserClient.java (RestTemplate)
│   │       │   └── UserWebClient.java (WebClient)
│   │       └── config/
│   │           └── AppConfig.java
│   ├── src/main/resources/
│   │   └── application.yaml
│   └── pom.xml
│
├── .gitignore
└── README.md
```

## 🔑 Key Features Implemented

### 1. Service Discovery
- Automatic service registration with Eureka
- Dynamic service discovery
- Health monitoring

### 2. API Gateway
- Single entry point for clients
- Intelligent routing
- Load balancing

### 3. Error Handling
- Custom exception hierarchy
- Standardized error responses
- Validation error details
- Global exception handling

### 4. Inter-Service Communication
- RestTemplate with load balancing
- WebClient with load balancing
- Service-to-service validation

### 5. Data Validation
- Jakarta Bean Validation
- Custom validation logic
- Meaningful error messages

### 6. Security
- Password encryption (BCrypt)
- Spring Security integration
- Role-based structure

## 🧪 Testing

### Test with HTTP Files

The project includes `.http` files for easy endpoint testing:

- `user-service/test.http` - User service endpoints
- `order-admin/test-order.http` - Order service endpoints
- `api-gateway/api-gateway.http` - Gateway endpoints

Use these with REST Client extensions in VS Code or IntelliJ IDEA.

## 📝 Configuration

### Ports
- **Eureka Server:** 8761
- **API Gateway:** 8080
- **User Service:** 8081
- **Order Admin:** 8082

### Databases
- **User Service:** H2 in-memory (`jdbc:h2:mem:userdb`)
- **Order Admin:** H2 in-memory (`jdbc:h2:mem:orderdb`)
- **H2 Console:** Enabled on all services

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is created for educational purposes.

## 👤 Author

**Alaa Aljanadi**

## 🙏 Acknowledgments

- Spring Framework Team
- Spring Cloud Team
- Netflix OSS Team
