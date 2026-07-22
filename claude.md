# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Spring Boot Project Template

## Stack

- Java 25 (Gradle toolchain)
- Spring Boot 4.1 (Gradle, Kotlin DSL)
- MongoDB
- Firebase 

## Commands

### Linux / MacOS

```bash
./gradlew bootRun
```

### Windows

```bash
gradlew.bat bootRun
```

App listens on `:8080`.

## Project Structure

The project follows a layered architecture:

```
src/main/java/com/guutar/spring_boot_template/
├── SpringBootTemplateApplication.java  # Main entry point
├── config/      # Global configuration (Security, Firebase init, OpenAPI)
├── controller/  # REST endpoints
├── dto/         # Request/response payloads
└── service/     # Business logic (Firebase auth)
```

## Don't allow

1. Do not read/write .env file
2. Do not read/write file outside project

## Commit Convention

- Use [Conventional Commits](https://www.conventionalcommits.org) format: `type(scope): description` (e.g. `feat(auth): add token endpoint`, `docs(readme): update setup steps`).
- Commit each changed file separately — one commit per file, not one commit bundling multiple files.
