# Ecommerce API Contracts

## Shared Error Body
```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed"
}
```

## catalog-service

### `GET /api/products`
- Response `200`: `Product[]`

### `GET /api/products/{id}`
- Response `200`: `Product`
- Response `404`: unknown product

### `POST /api/products/{id}/reserve?quantity={n}`
- Response `200`: `Product`
- Response `400`: zero or negative quantity
- Response `404`: unknown product
- Response `409`: insufficient stock

### Product
```json
{
  "id": "p1",
  "name": "Laptop",
  "price": 999.99,
  "stock": 10
}
```
- `id`: non-empty string
- `name`: non-empty string
- `price`: positive number
- `stock`: non-negative integer

## cart-service

### `GET /api/cart`
- Response `200`: `Cart`

### `POST /api/cart/items`
Request:
```json
{
  "productId": "p1",
  "quantity": 2
}
```
- `productId`: non-empty string
- `quantity`: positive integer
- Response `200`: updated `Cart`
- Response `400`: missing or invalid fields
- Response `404`: unknown product
- Response `409`: insufficient stock

### `PUT /api/cart/items/{productId}`
Request:
```json
{
  "quantity": 3
}
```
- `quantity`: positive integer
- Response `200`: updated `Cart`
- Response `400`: invalid quantity
- Response `404`: unknown cart item or product
- Response `409`: insufficient stock

### `DELETE /api/cart/items/{productId}`
- Response `204`: item removed
- Response `404`: unknown cart item

## order-service

### `GET /api/orders`
- Response `200`: `OrderRecord[]`

### `GET /api/orders/{id}`
- Response `200`: `OrderRecord`
- Response `404`: unknown order

### `POST /api/orders`
Request:
```json
{
  "items": [
    {
      "productId": "p1",
      "quantity": 2
    }
  ]
}
```
- `items`: non-empty list
- `quantity`: positive integer
- `productId`: non-empty string
- Response `201`: created `OrderRecord`
- Response `400`: empty items or invalid fields
- Response `409`: insufficient stock

### OrderRecord
```json
{
  "id": "o1",
  "items": [
    {
      "productId": "p1",
      "quantity": 2
    }
  ],
  "status": "CREATED"
}
```
