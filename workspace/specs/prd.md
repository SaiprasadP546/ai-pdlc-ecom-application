# Ecommerce Microservices Product Requirements

## Product Scope
Build a v1 ecommerce backend as Java 21 and Spring Boot 3 microservices:
- `catalog-service`: product discovery and stock lookup
- `cart-service`: cart management
- `order-service`: order placement and order lookup

## Functional Requirements

### Catalog
1. List products with stable in-memory test data.
2. Get a product by ID.
3. Prevent invalid or unknown product stock operations.

### Cart
1. Create or retrieve a cart.
2. Add, update, and remove cart items.
3. Reject negative or zero quantities.
4. Reject additions that exceed available catalog stock.

### Order
1. Place an order only from a non-empty cart.
2. Verify stock and return a conflict when stock is insufficient.
3. Get an order by ID.
4. Reject missing or unknown orders with 404.

## Acceptance Criteria
- Valid requests return `200`, `201`, or `204` as specified by the API contract.
- Invalid quantity and malformed input return `400`.
- Missing products, carts, and orders return `404`.
- Insufficient stock returns `409`.
- Data may be in-memory for v1; no database or external network dependency is required.
- No authentication is required for v1.

## Out of Scope
- Payments, OAuth, external identity providers, shipping, tax calculation, and third-party integrations.
- Persistent storage and distributed transactions.

## Assumptions and Open Questions
- Catalog, cart, and order state are independent in-memory stores for v1.
- Order placement clears the cart only after a successful stock reservation.
- Product IDs and cart/order IDs are string values.
