# Copilot PR code review guidance
Review changes for correctness, security, error handling and maintainability.
- Correctness: validate edge cases, API contracts, data consistency, transactions and tests.
- Security: check authorization, injection, sensitive data, secret handling and unsafe logging.
- Error handling: check exception mapping, status codes, timeouts, retries and safe diagnostics.
- Maintainability: flag unnecessary complexity, duplication, brittle coupling and missing regression tests.
Give specific evidence, file/line, impact and a focused fix. Do not invent findings or waive CI gates. Copilot review is advisory; human approval remains mandatory.

<!-- release-harness:copilot-review-guidance:start -->
# GitHub Copilot PR Code Review Guidance

Review pull requests for **correctness, security, error handling, and maintainability**. Prioritize actionable findings with specific file/line references, evidence, impact, a minimal fix, and a regression test. Distinguish confirmed defects from possible risks; do not invent findings.

## Correctness
- Validate business rules, API contracts, null and boundary inputs, duplicate handling, transactions, concurrency, and backward compatibility.
- Check tests cover changed behavior and negative scenarios.

## Security
- Check authentication, authorization, input validation, injection, data exposure, credentials, dependency changes and logging.
- Never suggest disabling SpotBugs, Trivy, Gitleaks or mandatory checks to make a PR pass.

## Error handling
- Check exception translation, HTTP status codes, safe error responses, retries, timeouts, resource cleanup and observable failures.
- Do not expose stack traces or confidential implementation details to API clients.

## Maintainability
- Check naming, readability, cohesion, duplication, brittle coupling, configuration and testability.
- Prefer focused changes over unrelated rewrites.

Copilot review is advisory and does not replace independent human approval. Required GitHub rulesets and deterministic CI checks remain authoritative.
<!-- release-harness:copilot-review-guidance:end -->
