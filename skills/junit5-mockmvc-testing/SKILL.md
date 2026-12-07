---
name: junit5-mockmvc-testing
description: Write deterministic JUnit 5 and Spring Boot MockMvc tests for happy paths and validation/stock edge cases, run mvn test, and write test-report.json.
---

# JUnit 5 & MockMvc Testing Skill

## When to Use
Use during the **Tester** stage after the target microservices are implemented in `workspace/src/`.

## Testing Rules
1. **Happy Paths & Edge Cases:**
   - Verify normal CRUD/flow behavior for each service (catalog listing, cart add & subtotal, order creation & listing).
   - Verify invalid inputs and error states (`quantity <= 0` or excess stock returning `400 Bad Request`, missing ID returning `404 Not Found`, invalid order payload).
2. **Deterministic Local Execution:** Use `@SpringBootTest` + `@AutoConfigureMockMvc` with no external network calls or paid APIs.
3. **Maven Execution & Report:**
   - Run `mvn test` in `workspace/src/` if shell/Maven execution is available; never claim `mvn test` ran if it was not executed.
   - Write `workspace/reports/test-report.json` with `passed`, `total_tests`, `failed_tests`, `failures`, and `executed_command`.