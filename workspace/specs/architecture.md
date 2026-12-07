# Ecommerce Microservices Architecture

## Build Layout
Use a Maven multi-module build under `workspace/src/`:

```text
workspace/src/
  pom.xml
  catalog-service/
  cart-service/
  order-service/
```

The parent POM uses Java 21 and Spring Boot 3.5.6, with each service registered as a Maven module.

## Service Ownership

| Service | Port | Base Package | Responsibility |
|---|---:|---|---|
| catalog-service | 8081 | `com.ecommerce.catalog` | Product catalog and stock reservation |
| cart-service | 8082 | `com.ecommerce.cart` | Cart creation and item management |
| order-service | 8083 | `com.ecommerce.order` | Order placement and retrieval |

## Standard Structure
Each service uses standard Maven directories:
- `src/main/java`
- `src/main/resources/application.yml`
- `src/test/java`

## Implementation Rules
- Use Spring Web MVC, Lombok-free record DTOs, Bean Validation, and deterministic in-memory repositories.
- Catalog is the source of product and stock truth.
- Cart validates quantities and product availability locally.
- Order placement validates a non-empty cart and sufficient stock, then creates an immutable order record.
- Use clean HTTP status codes and `@Valid` for request bodies.
- Do not hardcode secrets or connect to external services.

## Build Queue
1. `catalog-service`
2. `cart-service`
3. `order-service`
