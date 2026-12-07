---
name: spring-boot-scaffold
description: Scaffold one Java 21 + Spring Boot 3 microservice at a time with Maven POMs, configuration, REST controller, validation, and state store.
---

# Spring Boot 3 Microservice Scaffold Skill

## When to Use
Use during the **Developer** stage when building **one target microservice per turn** (`catalog-service`, `cart-service`, or `order-service`) under `workspace/src/`.

## Scaffolding Rules
1. **One Service Per Turn:** Implement only the target service requested by `orchestrator.md` (and create root `workspace/src/pom.xml` on the first batch if not yet created).
2. **Maven Multi-Module Structure:**
   - Root `workspace/src/pom.xml` sets `<java.version>21</java.version>` and `spring-boot-starter-parent` (`3.5.6`), declaring only the modules in the active build queue. Do not create placeholder modules for services that are not in scope.
   - Each service has its own `pom.xml` with `spring-boot-starter-web`, `spring-boot-starter-validation`, and `spring-boot-starter-test`.
3. **Conventional Maven Directory Layout:** For each service `<service>`, create production code under `workspace/src/<service>/src/main/java/<package>/`, resources under `workspace/src/<service>/src/main/resources/`, and tests under `workspace/src/<service>/src/test/java/<package>/`. Keep `main` and `test` as children of the service's `src/` directory; do not put them directly beside that `src/` directory.
4. **Code Structure:**
   - `src/main/resources/application.yml` with the service's dedicated port and `spring.application.name`.
   - `*Application.java` annotated with `@SpringBootApplication`.
   - Immutable Java `record` models/DTOs, thread-safe store/service class, and `@RestController` with `@Valid` / `@Min` / `@Positive` checks.
5. **Rework Mode:** If invoked for rework, modify only the specific files or endpoints needed to resolve the reported test or review issue.