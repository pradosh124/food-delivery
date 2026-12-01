# Crave — Food Delivery Platform

A food delivery application evolving from a Java 21 / Spring Boot REST API into a React + Spring Boot microservices architecture.

## Repository structure
- frontend/ — React 18 + Vite customer web experience
- services/discovery-server/ — Spring Cloud Netflix Eureka registry
- services/api-gateway/ — Spring Cloud Gateway routes
- services/restaurant-service/ — independent restaurant CRUD service (H2)
- services/order-service/ — independent order API service (H2)
- Root src/ — original Spring Boot monolith/MVP retained for backwards compatibility

## Run the complete local stack
Requirements: Docker Desktop with Compose.
```bash
docker compose -f docker-compose.microservices.yml up --build
```
- React UI: http://localhost:3000
- Eureka dashboard: http://localhost:8761
- API Gateway: http://localhost:8081
- Restaurant service: http://localhost:8082
- Order service: http://localhost:8083
- Retained original API: http://localhost:8080

The React UI currently uses the retained monolith API for full menu browsing and order checkout. The independent services and gateway are the first service-extraction stage.

## Frontend local development
Requirements: Node.js 20+.
```bash
cd frontend
npm install
npm run dev
```
Open http://localhost:5173. By default, the UI calls the original backend at http://localhost:8080. Start it from the repository root with Java 21 and Maven 3.9+:
```bash
mvn spring-boot:run
```
The UI includes restaurant discovery, menu browsing, a working cart, subtotal calculation, checkout against the original order API, and recent-order display. Sample restaurants are shown if the backend is unavailable; checkout requires the API.

## Microservices topology
| Component | Port | Responsibility |
|---|---:|---|
| Eureka Discovery | 8761 | Service registration |
| API Gateway | 8081 | Routes /api/restaurants/** and /api/orders/** |
| Restaurant Service | 8082 | Restaurant CRUD |
| Order Service | 8083 | Create and query basic orders |
| Legacy API | 8080 | Original full MVP API used by the current UI |

The extracted services use independent in-memory H2 databases. Data resets when their containers restart.

## API examples
Create a restaurant:
```bash
curl -X POST http://localhost:8082/api/restaurants -H 'Content-Type: application/json' -d '{"name":"Spice Route","address":"Indiranagar, Bengaluru"}'
```
List restaurants through the gateway:
```bash
curl http://localhost:8081/api/restaurants
```
Create a basic order directly in the extracted order service:
```bash
curl -X POST http://localhost:8083/api/orders -H 'Content-Type: application/json' -d '{"customerName":"Alex","deliveryAddress":"Indiranagar, Bengaluru","restaurantId":1,"totalAmount":440.00}'
```

## Current scope and next steps
This is an evolving portfolio project, not yet a production-ready marketplace. The React checkout is currently wired to the retained monolith API (port 8080) for its full menu-item order payload. The extracted microservice APIs are an initial service boundary: restaurant menu-item management and cross-service order validation/pricing still need to be migrated before the UI can use the gateway end-to-end. The extracted order service currently accepts a supplied total and must be changed to calculate prices from trusted menu data.

Not yet included: authentication/authorization, payment provider, delivery-partner tracking, durable PostgreSQL migrations, Kafka/outbox, Redis, distributed tracing, resilient retry/circuit-breaker policies, CI/CD, and production secrets management. Add Flyway, security, service-to-service contracts, and integration tests before production use.
