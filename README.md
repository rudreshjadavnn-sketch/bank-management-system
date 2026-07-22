# 🏦 Bank Management System

A complete Bank Management System developed using Spring Boot, Spring Data JPA, Thymeleaf, MySQL, HTML, CSS and JavaScript.

---

# Features

- Customer Registration
- View Customers
- Create Bank Account
- Savings Account
- Current Account
- Deposit Money
- Withdraw Money
- Transfer Money
- Balance Inquiry
- Transaction History
- Account Details
- Responsive Dashboard
- MySQL Database Integration

---

# Technologies Used

## Backend

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate

## Frontend

- HTML5
- CSS3
- JavaScript
- Thymeleaf

## Database

- MySQL

---

# Project Structure

```
Bank_Management_System
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.bank
│   │   │       ├── controller
│   │   │       ├── model
│   │   │       ├── repository
│   │   │       ├── service
│   │   │       └── BankManagementApplication.java
│   │   │
│   │   └── resources
│   │       ├── static
│   │       │   ├── css
│   │       │   └── js
│   │       ├── templates
│   │       └── application.properties
│
├── database.sql
├── pom.xml
└── README.md
```

---

# Database Setup

Create a MySQL database.

```sql
CREATE DATABASE bank_management;
```

Import:

```
database.sql
```

---

# Update application.properties

```
spring.datasource.url=jdbc:mysql://localhost:3306/bank_management
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# Run the Project

Run:

```
BankManagementApplication.java
```

or

```
mvn spring-boot:run
```

---

# Default URL

```
http://localhost:8080/
```

---

# Modules

- Customer Management
- Account Management
- Deposit
- Withdraw
- Fund Transfer
- Balance Inquiry
- Transaction History

---

# Developed By

Rudresh N N
BCA Final Year Project