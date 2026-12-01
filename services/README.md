# Spring Boot microservices

This folder contains the service-based evolution of the original backend. Each service is independently deployable.

## Planned runtime topology
- `discovery-server`: Eureka registry on 8761
- `api-gateway`: single browser-facing entry point on 8081
- `restaurant-service`: restaurant and menu API on 8082
- `order-service`: order lifecycle API on 8083

The original root Spring Boot application remains available on port 8080 as the legacy MVP. The React app currently calls that API by default; configure `VITE_API_URL` to point to the gateway once the service routes are wired.

## Run the React frontend
```bash
cd frontend
npm install
npm run dev
```
Open http://localhost:5173.

## Service extraction plan
The root application is intentionally retained to avoid breaking existing API consumers. Move restaurant/menu persistence into restaurant-service and order persistence into order-service in separate migrations, then enable gateway routing and service discovery. Do not run duplicate writes against both the legacy API and extracted services in production.