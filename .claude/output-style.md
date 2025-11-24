# Documentation Output Style Configuration

Refer to the root `advanced_ia_doc_workflow.md` for the full version. This file scopes the core rules for this Java Spring Boot boilerplate.

## Structure Standards

### Document Hierarchy
```
# Primary Title (H1) - Document Purpose
## Major Section (H2) - Key Topics
### Subsection (H3) - Specific Concepts
#### Detail Section (H4) - Implementation Details
```

### Required Elements
- Introduction, Prerequisites, Main Content, Code Examples, Configuration, Troubleshooting, Next Steps

## Content Guidelines
- Complete, runnable Java code examples with syntax highlighting
- Spring Boot configuration snippets (YAML/Properties)
- Active voice, present tense; define Spring/Java terms on first use
- Use tables for dependency versions, configuration options, and comparisons
- Include Maven dependencies and version information
- Show complete class structures with proper package declarations

## Java Spring Boot Specifics
- Always include package declarations in code examples
- Show complete class structures with imports
- Include Maven/Gradle dependency configurations
- Provide application.yml/application.properties examples
- Document REST endpoints with HTTP methods and response codes
- Include proper exception handling examples
- Show both unit and integration test examples

## MCP Tool Integration
- Always check existing docs before suggesting changes
- Maintain consistent naming conventions for files
- Follow Java package naming conventions in documentation

## Context Efficiency
- Summarize long technical details; link to references in `docs/`
- Use reusable configuration snippets where possible
- Reference Spring Boot documentation for detailed framework features
