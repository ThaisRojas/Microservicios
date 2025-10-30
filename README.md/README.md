# Ecommerce – Microservicios Core

## Servicios
- **product-service** (8081): CRUD de productos/categorías (H2).
- **order-service** (8082): creación de pedidos (+validaciones simuladas).

## Ejecutar
```bash
cd backend/business-domain/product-service && mvnw spring-boot:run
cd backend/business-domain/order-service && mvnw spring-boot:run
