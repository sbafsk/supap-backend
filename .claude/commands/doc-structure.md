# Documentation Structure Command

> Rationale: Designing the structure first prevents duplication and ensures consistent navigation for Java Spring Boot projects.

## When to Use
- At project start or major feature kickoff
- After a doc audit that identified gaps
- When adding new microservices or modules

## Inputs
- Requirements and audience notes (developers, DevOps, architects)
- Existing docs index and status files
- Available templates in `docs/templates/`
- Spring Boot version and dependencies

## Step-by-Step
1. Identify personas and their top tasks (backend developer, API consumer, DevOps engineer)
2. Draft IA: index, status, architecture, guides, API docs, and cross-links
3. Map each section to a template (API, tutorial, how-to, configuration)
4. Define acceptance criteria and examples per section
5. Validate against SSOT: avoid duplicating information
6. Ensure proper coverage of layered architecture (Controller, Service, Repository, Model)

## Example Invocation
- "/doc-structure: propose an IA and section plan for the new authentication feature"
- "/doc-structure: plan documentation for new microservice module"

## Output
Generate `docs/_working/structure-plan.md` with:
- Outline and navigation
- Cross-reference map
- Template assignments
- Acceptance criteria and example lists
- API endpoint documentation plan
- Configuration reference plan
