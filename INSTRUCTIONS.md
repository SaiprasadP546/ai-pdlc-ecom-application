# Global Factory Instructions

Applies to all agents and skills in the Java 21 + Spring Boot 3 Ecommerce Microservices Factory.

## Standard Stack & Conventions
- **Java & Framework:** Java 21 (`record` DTOs, clear types), Spring Boot 3 (`3.5.x`), Maven multi-module build under `workspace/src/`.
- **Microservices & Ports:**
  - `catalog-service` -> port `8081` (`/api/products/**`)
  - `cart-service` -> port `8082` (`/api/cart/**`)
  - `order-service` -> port `8083` (`/api/orders/**`)
- **Base Packages:** `com.ecommerce.catalog`, `com.ecommerce.cart`, `com.ecommerce.order`.

## Execution & Token Discipline
- Do not require pre-created `workspace/` or `pom.xml` files; create them dynamically during execution.
- Generate **one microservice at a time** in `developer.md`.
- Hand control back to `orchestrator` (`"return_to": "orchestrator"`) at the end of each worker stage.
- Pass compact summaries and relevant file excerpts instead of repeating full workspace contents. Persist artifacts to disk and return concise file/status manifests.

## Security & Scope Guardrails
- Write generated artifacts under `workspace/` and `memory/decisions.md`; the orchestrator's live execution state is the explicit exception and belongs in repository-root `state.json`.
- Never hardcode secrets, API keys, passwords, or external paid service credentials.
- Validate all inputs (`@Valid`, positive quantities, non-empty carts, stock checks) and return clean HTTP status codes.

## State & Memory Management
- Maintain live execution state in repository-root `state.json` (`stage`, `build_queue`, `completed_services`, `current_target`, `rework_count`, `max_rework`, `last_status`, `open_issues`).
- Append durable architectural choices, issue root causes, and rework resolutions to `memory/decisions.md`.
- Always read repository-root `state.json` and `memory/decisions.md` before choosing the next action so resumed runs never repeat completed work blindly.

## Developer Self-Verification & Restructure Rule
- While scaffolding or updating a microservice, `developer.md` must verify its own output against `workspace/specs/architecture.md`, `workspace/specs/api-contracts.md`, and `INSTRUCTIONS.md` (Maven module alignment, ports, DTO/record fields, `@Valid` / stock / quantity rules, no hardcoded secrets).
- If `developer.md` identifies a structural, contract, or code issue during self-check—or receives rework instructions—it must restructure/fix the affected files for the target service, record what changed in `decision_note` (for `memory/decisions.md`), and return control to `orchestrator` (`"return_to": "orchestrator"`).