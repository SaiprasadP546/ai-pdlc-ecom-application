---
name: ba-requirements-modeling
description: Decompose ecommerce feature requests into scoped user stories, acceptance criteria, service ownership, and explicit assumptions for catalog-service, cart-service, and order-service.
---

# BA Requirements & User Story Modeling Skill

## When to Use
Use during the **BA** stage to generate `workspace/specs/prd.md` and `workspace/specs/stories.json` before `architect.md` defines technical contracts.

## Modeling Rules
1. **Service-Aligned User Stories:** Map every user story (`US-1`, `US-2`, etc.) to a single owning microservice (`catalog-service`, `cart-service`, or `order-service`) so downstream architecture and one-service-per-turn development stay clean.
2. **Given / When / Then Acceptance Criteria:** Write concrete, testable acceptance criteria covering both happy paths (list products, add/update/remove cart items, place order) and negative business rules (zero/negative quantity, empty cart checkout, insufficient stock).
3. **Explicit Scope & Assumptions:** Separate **In-Scope (v1)** from **Out-of-Scope** (real payment gateways, external auth/OAuth secrets, third-party shipping APIs) and list open questions explicitly instead of guessing.
4. **Compact Output:** Keep `prd.md` and `stories.json` concise so downstream agents (`architect.md`, `developer.md`, `tester.md`, `reviewer.md`) can read them efficiently.