---
name: spring-security-audit
description: Audit Spring Boot 3 microservices for input validation, error handling, stock/cart consistency, secrets, and API contract alignment.
---

# Spring Boot Security & Quality Audit Skill

## When to Use
Use during the **Reviewer** stage to produce `workspace/reports/review-report.json` and decide whether the build is `APPROVED` or requires `CHANGES_REQUESTED`.

## Audit Checklist
1. **Secrets & Credentials:** Confirm zero hardcoded API keys, passwords, tokens, or external paid service credentials in source or config files.
2. **Input & Boundary Validation:** Check that request bodies and parameters validate positive quantities, non-null IDs, and stock availability rather than trusting raw client input.
3. **Contract & Story Alignment:** Verify endpoints, DTO fields, and HTTP status codes match `workspace/specs/api-contracts.md` and `workspace/specs/stories.json`.
4. **Verdict Rule:** Set `status` to `"CHANGES_REQUESTED"` (never `"APPROVED"`) if `test-report.json` has `passed: false` or any `CRITICAL` or `HIGH` issue is found, naming exact files and rework target (`developer` or `architect`).