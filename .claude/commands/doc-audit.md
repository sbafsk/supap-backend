# Documentation Audit Command

> Rationale: Regular audits identify gaps, outdated content, and improvement opportunities in Java Spring Boot documentation.

## When to Use
- Quarterly documentation reviews
- Before major releases
- After significant codebase changes
- When onboarding new team members

## Step-by-Step
1. Coverage Analysis: verify all modules, services, and endpoints are documented
2. Accuracy Check: validate code examples compile and run
3. Completeness: ensure configuration, security, testing are covered
4. Consistency: check naming conventions, code style, terminology
5. Accessibility: evaluate navigation, search, examples
6. Dependencies: verify all Maven dependencies are documented with versions

## Example Invocation
- "/doc-audit: analyze documentation coverage and quality"
- "/doc-audit: check for outdated examples and configurations"

## Output
Generate `docs/_working/audit-report-[date].md` with:
- Coverage gaps by module
- Outdated content list
- Missing configuration examples
- API documentation completeness
- Recommended improvements
