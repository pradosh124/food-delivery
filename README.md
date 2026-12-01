# Food Delivery Platform

A practical food-delivery REST API built with **Java 21, Spring Boot 3, Spring Data JPA and PostgreSQL**. H2 is configured for zero-setup local development.

## Features
- Create and browse restaurants
- Add menu items and browse restaurant menus
- Place an order containing multiple items
- Calculate totals using database prices (never trust client-submitted prices)
- Save item-name and unit-price snapshots with each order
- Fetch orders and customer order history
- Update order status with basic terminal-state protection
- Bean Validation and centralized API error responses
- Swagger / OpenAPI documentation
- Docker Compose PostgreSQL setup

## Requirements
- Java 21
- Maven 3.9+
- Docker (only needed for PostgreSQL)

## Run locally with H2
```bash
mvn spring-boot:run
```
API: http://localhost:8080  
Swagger UI: http://localhost:8080/swagger-ui.html  
H2 console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:fooddelivery`, user `sa`, blank password).

## Run with PostgreSQL
```bash
docker compose up -d
mvn spring-boot:run -Dspring-boot.run.profiles=postgres
```
Default local credentials are `fooduser/foodpass`. Override with `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`.

## API walkthrough

### 1. Create a restaurant
```bash
curl -X POST http://localhost:8080/api/restaurants -H "Content-Type: application/json" -d '{"name":"Spice Route","address":"Indiranagar, Bengaluru"}'
```

### 2. Add a menu item
```bash
curl -X POST http://localhost:8080/api/restaurants/1/menu -H "Content-Type: application/json" -d '{"name":"Paneer Biryani","description":"Aromatic rice with paneer","price":220.00}'
```

### 3. Browse restaurants and menu
```bash
curl http://localhost:8080/api/restaurants
curl http://localhost:8080/api/restaurants/1/menu
```

### 4. Place an order
```bash
curl -X POST http://localhost:8080/api/orders -H "Content-Type: application/json" -d '{"customerName":"Alex","deliveryAddress":"Indiranagar, Bengaluru","restaurantId":1,"items":[{"menuItemId":1,"quantity":2}]}'
```

### 5. Track order / update status
```bash
curl http://localhost:8080/api/orders/1
curl -X PATCH http://localhost:8080/api/orders/1/status -H "Content-Type: application/json" -d '{"status":"PREPARING"}'
```
Status values: `PLACED`, `CONFIRMED`, `PREPARING`, `OUT_FOR_DELIVERY`, `DELIVERED`, `CANCELLED`.

### 6. List a customer's orders
```bash
curl "http://localhost:8080/api/orders?customerName=Alex"
```

## Endpoint summary

| Method | Endpoint | Purpose |
|---|---|---|
| GET | /api/restaurants | List restaurants |
| POST | /api/restaurants | Create restaurant |
| GET | /api/restaurants/{id} | Restaurant details |
| GET | /api/restaurants/{id}/menu | List available menu items |
| POST | /api/restaurants/{id}/menu | Add menu item |
| POST | /api/orders | Place order |
| GET | /api/orders/{id} | Get order |
| GET | /api/orders?customerName=Alex | Customer order history |
| PATCH | /api/orders/{id}/status | Update order status |

## Architecture

```text
Client
  |
REST Controllers
  |
Services (business rules + transactions)
  |
Spring Data JPA Repositories
  |
H2 / PostgreSQL
```

The order service checks that all menu items belong to the chosen restaurant, validates availability, calculates the total from persisted prices, and saves the order and its line-item snapshots in one transaction.

## Current scope and next steps
This is an educational backend MVP, not a production marketplace. Authentication/authorization, payment gateway integration, persistent carts, delivery-partner assignment, inventory locking, event streaming, Flyway migrations, observability and deployment automation are not included yet. The status endpoint uses basic terminal-state protection; implement a strict transition state machine before production.
