---
applyTo: ".github/workflows/**/*.yml,.github/workflows/**/*.yaml"
---
# CI and release-governance review
- Verify least-privilege GITHUB_TOKEN permissions and no privileged execution of untrusted PR code.
- Preserve required unit tests, SpotBugs, Trivy and Gitleaks status checks.
- Flag unpinned dependencies, unsafe secret handling, unauthorized ruleset changes, and approval bypasses.
- Preserve immutable artifact promotion and human approval gates.
