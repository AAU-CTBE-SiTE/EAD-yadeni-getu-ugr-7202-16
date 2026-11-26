# Customer and Order Microservices

## 1. Project Overview

This project demonstrates a simple microservices architecture using Spring Boot. It contains two independent services: Customer Service and Order Service.

Each service manages its own data and exposes REST APIs. The Order Service communicates with the Customer Service using Spring's `RestClient` to retrieve customer information.

## 2. Technologies Used

- Java 23
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL — Customer Service database
- H2 Database — Order Service database
- Maven
- REST API
- IntelliJ IDEA

## 3. System Architecture

The application consists of two independent microservices:

### Customer Service

- Runs on port `8081`.
- Uses MySQL database named `customer_db`.
- Manages customer information.
- Provides REST endpoints for creating, retrieving, updating, and deleting customers.

### Order Service

- Runs on port `8082`.
- Uses an H2 in-memory database named `ordersdb`.
- Manages customer orders.
- Provides REST endpoints for creating, retrieving, updating, and deleting orders.
- Uses `RestClient` to communicate with Customer Service.

**How communication works:**

1. A client sends a request to Order Service.
2. Order Service retrieves the customer's information from Customer Service through HTTP.
3. Order Service retrieves the customer's orders from its own database.
4. It combines the customer information and orders into one response.

## 4. API Endpoints

### Customer Service — Port 8081

Base URL: `http://localhost:8081/api/customers`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/customers` | Create a customer |
| GET | `/api/customers` | Get all customers |
| GET | `/api/customers/{id}` | Get a customer by ID |
| PUT | `/api/customers/{id}` | Update a customer |
| DELETE | `/api/customers/{id}` | Delete a customer |

### Order Service — Port 8082

Base URL: `http://localhost:8082/api/orders`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/orders` | Create an order |
| GET | `/api/orders` | Get all orders |
| GET | `/api/orders/{id}` | Get an order by ID |
| PUT | `/api/orders/{id}` | Update an order |
| DELETE | `/api/orders/{id}` | Delete an order |
| GET | `/api/orders/customer/{customerId}` | Get a customer's information and orders |

## 5. Example Requests

### Create a Customer

`POST http://localhost:8081/api/customers`

```json
{
  "name": "Abebe",
  "email": "abebe@gmail.com"
}
```

### Create an Order

Use the actual customer ID returned by Customer Service.

`POST http://localhost:8082/api/orders`

```json
{
  "customerId": 1,
  "product": "Laptop",
  "quantity": 1
}
```

### Get Customer Information with Orders

`GET http://localhost:8082/api/orders/customer/1`

This endpoint retrieves customer information from Customer Service and the customer's orders from Order Service.

## 6. Configuration

### Customer Service

Configure the MySQL connection in `application.properties`:

```properties
server.port=8081
spring.datasource.url=jdbc:mysql://localhost:3306/customer_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.jpa.hibernate.ddl-auto=update
```

Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.

### Order Service

The Order Service uses an H2 in-memory database:

```properties
server.port=8082
spring.datasource.url=jdbc:h2:mem:ordersdb
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
customer.service.url=http://localhost:8081
```

The H2 database is temporary, so its data is lost when the Order Service restarts.

## 7. How to Run the Project

1. Make sure MySQL is running.
2. Open the Customer Service project in IntelliJ IDEA.
3. Configure the MySQL password in `application.properties`.
4. Run `CustomerServiceApplication`.
5. Open the Order Service project.
6. Run `OrderServiceApplication`.
7. Test the REST APIs using Postman or another API client.

Both services must be running for the combined customer-and-orders endpoint to work.

## 8. Important Note About the Database

For this practical implementation, Customer Service uses MySQL and Order Service uses H2 with Spring Data JPA. H2 was used instead of MongoDB, so the Order Service demonstrates separate service data storage and REST communication, but it does not demonstrate MongoDB or a NoSQL database.

## 9. Learning Outcomes

Through this project, we practiced:

- Understanding microservices architecture.
- Creating independent Spring Boot applications.
- Building REST APIs using Spring Web.
- Performing CRUD operations using Spring Data JPA.
- Connecting Spring Boot to MySQL and H2 databases.
- Communicating between microservices using `RestClient`.
- Using DTOs to combine data from different services.
- Configuring services to run on different ports.