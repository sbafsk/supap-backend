# Session Resumption Checklist

> Use this checklist when resuming work on the Java Spring Boot boilerplate.

## Quick Context Load

### 1. Review Current Status
- [ ] Read `docs/status/progress.yaml` for overall progress
- [ ] Check `docs/status/priorities.md` for current priorities
- [ ] Review `docs/session-management/session-notes.md` for recent work

### 2. Understand Project State
- [ ] Check what phase the project is in
- [ ] Identify what was completed in last session
- [ ] Note any blockers or open questions
- [ ] Review decisions made and their rationale

### 3. Technical Context
- [ ] Review `.ai/context.yaml` for project metadata
- [ ] Check `docs/index.md` for project overview
- [ ] Review relevant architecture documentation
- [ ] Check if any dependencies were added

### 4. Code State
- [ ] Run `mvn clean install` to verify build
- [ ] Check for any compilation errors
- [ ] Review recent git commits
- [ ] Check if tests are passing (`mvn test`)

### 5. Environment Check
- [ ] Verify Java version (should be 21+)
- [ ] Verify Maven version (should be 3.8+)
- [ ] Check if PostgreSQL is running (if needed)
- [ ] Verify Redis is running (if implemented)

## Pre-Work Questions

Before starting work, answer these questions:

1. **What was the last thing completed?**
   - Answer: [Check session-notes.md]

2. **What's the next priority?**
   - Answer: [Check priorities.md]

3. **Are there any blockers?**
   - Answer: [Check session-notes.md]

4. **What decisions were made that affect current work?**
   - Answer: [Check session-notes.md]

5. **What files were recently modified?**
   - Answer: Run `git status` and `git log -5`

## Resumption Steps

### For Documentation Work
1. [ ] Check which documentation files are incomplete
2. [ ] Review documentation standards in `standards/documentation.md`
3. [ ] Check relevant templates in `docs/templates/`
4. [ ] Update `progress.yaml` after completing documentation

### For Code Implementation
1. [ ] Review coding standards in `standards/coding.md`
2. [ ] Review patterns in `standards/patterns.md`
3. [ ] Check `rules/java-spring-boot-rules.md` for framework rules
4. [ ] Review existing code structure
5. [ ] Write tests before or alongside implementation
6. [ ] Update documentation after code changes

### For Architecture Work
1. [ ] Review `docs/architecture/overview.md`
2. [ ] Check existing architectural decisions
3. [ ] Review `standards/patterns.md` for applicable patterns
4. [ ] Document any new architectural decisions
5. [ ] Update relevant diagrams if architecture changes

### For Testing Work
1. [ ] Check existing test structure
2. [ ] Review testing standards
3. [ ] Ensure tests follow naming conventions
4. [ ] Verify test coverage with `mvn verify`
5. [ ] Update test documentation

## Common Resumption Scenarios

### Scenario 1: Starting New Feature

1. [ ] Check `priorities.md` for feature priority
2. [ ] Review related architecture documentation
3. [ ] Check if similar features exist for reference
4. [ ] Plan implementation following layered architecture
5. [ ] Create/update relevant documentation
6. [ ] Implement following TDD approach
7. [ ] Update `progress.yaml` and `session-notes.md`

### Scenario 2: Fixing Issues

1. [ ] Reproduce the issue
2. [ ] Check error logs and stack traces
3. [ ] Review relevant code sections
4. [ ] Check if tests exist for the failing scenario
5. [ ] Fix issue following coding standards
6. [ ] Add/update tests to prevent regression
7. [ ] Document the fix in session notes

### Scenario 3: Completing Documentation

1. [ ] Check which docs are incomplete in `progress.yaml`
2. [ ] Review relevant templates
3. [ ] Check existing similar documentation for consistency
4. [ ] Complete documentation following standards
5. [ ] Update cross-references
6. [ ] Mark as complete in `progress.yaml`

### Scenario 4: Refactoring

1. [ ] Ensure tests exist and pass before refactoring
2. [ ] Review patterns documentation for best approaches
3. [ ] Make incremental changes
4. [ ] Run tests after each change
5. [ ] Update documentation if interfaces change
6. [ ] Document refactoring decisions

## Post-Work Updates

After completing work, update these files:

1. [ ] `docs/status/progress.yaml` - Update completion percentages
2. [ ] `docs/status/priorities.md` - Mark completed priorities
3. [ ] `docs/session-management/session-notes.md` - Add session summary
4. [ ] Relevant documentation files - Keep docs in sync with code
5. [ ] Git commit with clear message

## Context for AI Assistants

When resuming work with AI assistance:

1. **Load Project Context**:
   ```
   Read .ai/context.yaml for project overview
   Read docs/status/progress.yaml for current status
   Read docs/session-management/session-notes.md for recent work
   ```

2. **Understand Standards**:
   ```
   Read standards/coding.md for code style
   Read standards/patterns.md for architectural patterns
   Read rules/java-spring-boot-rules.md for framework specifics
   ```

3. **Check Current Task**:
   ```
   Read docs/status/priorities.md for what to work on
   Review relevant architecture docs
   Check for any blockers or decisions
   ```

## Quick Reference

### File Locations
- **Project status**: `docs/status/progress.yaml`
- **Current priorities**: `docs/status/priorities.md`
- **Session history**: `docs/session-management/session-notes.md`
- **Architecture**: `docs/architecture/overview.md`
- **Coding standards**: `standards/coding.md`
- **Patterns**: `standards/patterns.md`
- **Java/Spring rules**: `rules/java-spring-boot-rules.md`

### Commands
```bash
# Build project
mvn clean install

# Run tests
mvn test

# Run with coverage
mvn verify

# Run application
mvn spring-boot:run

# Check code style
mvn checkstyle:check

# Generate JavaDoc
mvn javadoc:javadoc
```

---

**Remember**: Always update session notes and progress tracking after completing work!

**Last Updated**: 2025-10-08
