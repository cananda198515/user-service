---
applyTo: "**/*.java"
---
# Java/Maven-specific review
- Check Java 21 and Maven compatibility, exception mapping, input validation, and concurrency.
- Flag unsafe mutable state exposure (SpotBugs EI_EXPOSE_REP and EI_EXPOSE_REP2), with defensive-copy suggestions when appropriate.
- Verify duplicate-email constraints, persistence transactions, REST status codes and serialization behavior.
- Ensure Surefire unit tests run before merge; post-deployment `*IT` tests belong after DEV deployment unless the service is deliberately started during testing.
