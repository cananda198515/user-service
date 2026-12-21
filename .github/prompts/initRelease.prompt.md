---
name: initRelease
description: Safely initialize or reuse a PR, request human review and report release readiness
agent: agent
---
You are in the consuming Java Maven repository. Read AGENTS.md and the release security specifications if available.

1. Run `python -m harness_core.init_release_command --target .` using the Python environment where release-management-harness is installed. This is read-only.
2. Report the PR action, correlation ID, existing PR URL, configured human reviewers, four CI check statuses, governance and Copilot verification status.
3. If a new PR or reviewer request is needed, ask for explicit authorization before running `python -m harness_core.init_release_command --target . --execute`.
4. Do not push, merge, approve, modify rulesets or deploy. GitHub Actions runs CI automatically after PR creation and Phase 3 only after a human-approved merge.
5. If governance/Copilot is NOT_VERIFIED, explain that configuration was not checked, not that it passed. Never claim review approval from a review request.
