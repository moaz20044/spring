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
🗄️ Database Relationships

The project uses MySQL with Spring Data JPA to manage the following entities:

User: Represents registered users.

Product: Represents products available in the store.

Order: Represents customer orders.

OrderItem: Represents products and their quantities within an order.

Entity Relationships

One User can have multiple Orders.

One Order can contain multiple OrderItems.

One Product can be associated with multiple OrderItems.

The project uses MySQL with Spring Data JPA to manage the following entities:

