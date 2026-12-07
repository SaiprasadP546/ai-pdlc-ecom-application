---
name: openapi-contract-design
description: Design consistent REST endpoints, request/response DTOs, error shapes, and HTTP status codes across catalog-service, cart-service, and order-service.
---

# OpenAPI & REST Contract Design Skill

## When to Use
Use during the **Architect** stage to produce `workspace/specs/architecture.md` and `workspace/specs/api-contracts.md` before any microservice code is written.

## Contract Rules
1. **Consistent Naming:** Use kebab-case or plural REST resources under `/api/`:
   - `catalog-service`: `GET /api/products`, `GET /api/products/{id}`, `POST /api/products/{id}/reserve?quantity={n}`
   - `cart-service`: `GET /api/cart`, `POST /api/cart/items`, `DELETE /api/cart/items/{productId}`
   - `order-service`: `GET /api/orders`, `POST /api/orders`
2. **Explicit Schemas & Status Codes:** Document every DTO (`Product`, `CartItem`, `OrderRecord`, `CreateOrderRequest`) with field types, validation constraints, and expected status codes (`200 OK`, `201 Created`, `204 No Content`, `400 Bad Request`, `404 Not Found`).
3. **Failure Modes:** Specify error handling for invalid quantities (`<= 0`), missing products/orders, empty carts, and insufficient stock.
4. **Build Queue:** Explicitly confirm service implementation order: `["catalog-service", "cart-service", "order-service"]`.