# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Spring Boot 4.0.4 application with GraphQL and Web MVC support, using Java 21.

**Package**: `com.dennispo.testingclaude`

## Build & Run Commands

```bash
# Build the project
./mvnw clean install

# Run the application
./mvnw spring-boot:run

# Run tests
./mvnw test

# Run a single test class
./mvnw test -Dtest=ClassName

# Run a single test method
./mvnw test -Dtest=ClassName#methodName

# Package the application
./mvnw package
```

## Key Technologies

- **Spring Boot 4.0.4** with DevTools for hot reload
- **GraphQL** via spring-boot-starter-graphql
- **Spring Web MVC** for REST endpoints
- **Testcontainers** for integration testing
- **Lombok** for reducing boilerplate
- **Docker Compose** integration (requires service configuration in compose.yaml)

## Architecture Notes

- GraphQL schemas should be placed in `src/main/resources/graphql/` (currently empty)
- Docker Compose support is configured but `compose.yaml` currently has no services defined
- Testcontainers is configured for integration tests but no container images are specified yet
- Lombok annotation processing is enabled; use Lombok annotations for getters, setters, builders, etc.

## Development Setup

- Java 21 required
- Maven wrapper (mvnw) is included; no separate Maven installation needed
- DevTools enables automatic restart on classpath changes