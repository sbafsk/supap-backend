# Documentation Review Cycle Command

> Rationale: A repeatable review cycle ensures Java Spring Boot documentation stays accurate, up-to-date, and accessible.

## When to Use
- Before releases
- After major documentation changes
- After Spring Boot version upgrades
- When API contracts change

## Step-by-Step
1. Technical Accuracy: validate Maven dependencies, configuration files, code snippets, REST endpoints
2. Content Quality: clarity, grammar, tone, completeness, Spring Boot best practices
3. UX Review: navigation, headings, scannability, API documentation, code examples
4. Maintenance: ensure SSOT, remove duplicates, add cross-references
5. Version Check: verify Spring Boot version compatibility, dependency versions
6. Security Review: ensure security best practices are documented

## Example Invocation
- "/review-cycle: run a full review and summarize findings"
- "/review-cycle: validate API documentation accuracy"
- "/review-cycle: check Spring Boot 3.x compatibility"

## Output
Generate `docs/_working/review-report-[date].md` with:
- Findings and action items
- Deprecated dependency warnings
- Security recommendations
- API documentation gaps
- Configuration validation results
