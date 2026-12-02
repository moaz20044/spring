# 🛒 E-Commerce Backend

A backend application for an E-Commerce system built using **Java and Spring Boot**.

The project provides basic functionality for managing users, products, orders, and order items, with database persistence using Spring Data JPA and MySQL.

## 🛠️ Technologies

- Java 21
- Spring Boot 4.1.0
- Spring Data JPA
- Spring Security
- MySQL
- Maven

## ✨ Features

### 👤 User Management
- Register new users.
- Retrieve all users.
- Retrieve a user by ID.
- Delete a user by ID.

### 🔐 Authentication
- User login using username and password.
- Password encryption using BCrypt.
- Authentication through Spring Security's AuthenticationManager.

### 📦 Product Management
- Create new products.
- Retrieve all products.
- Retrieve a product by ID.
- Delete a product by ID.

### 🛍️ Order Management
- Create orders for users.
- Add products as order items.
- Update order item details.
- Update order item quantities.
- Delete orders.

## 🔗 API Endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/auth/login` | User login |

### Users

| Method | Endpoint | Description |
|---|---|---|
| POST | `/user/saveuser` | Register a user |
| GET | `/user/getuser` | Get all users |
| GET | `/user/GetOneUser/{id}` | Get user by ID |
| DELETE | `/user/deleteuser/{id}` | Delete user |

### Products

| Method | Endpoint | Description |
|---|---|---|
| POST | `/products/saveproduct` | Create a product |
| GET | `/products/getproducts` | Get all products |
| GET | `/products/getproduct/{id}` | Get product by ID |
| DELETE | `/products/delete_prod/{id}` | Delete a product |

### Orders

| Method | Endpoint | Description |
|---|---|---|
| POST | `/order/createorder` | Create an order |
| DELETE | `/order/deleteorderby/{id}` | Delete an order |
| PUT | `/order/edit_item/{id}/{itmes}` | Edit an order item |
| PUT | `/order/edit_qununntiy/{id}/{itmes}` | Update item quantity |

## 🗄️ Database Relationships

The project uses MySQL with Spring Data JPA to manage the following entities:

- **User:** Represents registered users.
- **Product:** Represents products available in the store.
- **Order:** Represents customer orders.
- **OrderItem:** Represents products and their quantities within an order.

### Entity Relationships

- One User can have multiple Orders.
- One Order can contain multiple OrderItems.
- One Product can be associated with multiple OrderItems.

## ⚙️ Getting Started

### Prerequisites

Make sure you have installed:

- Java JDK 21
- MySQL Server
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/moaz20044/spring.git
```

### 2. Navigate to the Project Directory

```bash
cd spring/first_all
```

### 3. Configure the Database

Create a MySQL database, then add your local `application.properties` file inside:

`src/main/resources/`

Configure your database connection:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace the database credentials with your own.


### 4. Run the Application

Using Maven Wrapper:

**Windows:**
```bash
mvnw.cmd spring-boot:run
```

**Linux / macOS:**
```bash
./mvnw spring-boot:run
```

## 👨‍💻 Author

**Moaz**

Java Backend Developer | Spring Boot Enthusiast

- GitHub: [@moaz20044](https://github.com/moaz20044)

---

⭐ If you find this project interesting, feel free to explore the repository!
