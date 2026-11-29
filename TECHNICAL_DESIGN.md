# Technical and Design Document

## Problem Statement

Build a candidate management application that supports full CRUD operations, search, filtering by multiple criteria, persistence, and automated testing.

## Architecture Overview

The solution uses a layered architecture:

- **Controller layer**: HTTP request handling and response mapping.
- **Service layer**: business rules, validation beyond bean constraints, and orchestration.
- **Repository layer**: persistence and dynamic querying.
- **Model/DTO separation**: isolates persistence entities from API contracts.
- **Global exception handler**: consistent error responses.

This separation keeps the code maintainable, testable, and easier to evolve.

## Data Model

Main entity: `Candidate`

Key fields:

- Personal identity: firstName, lastName, email, phone
- Professional profile: skills, yearsOfExperience, currentCompany, desiredRole
- Location: city, country
- Metadata: createdAt, updatedAt

Data integrity choices:

- `email` is unique to avoid duplicate candidate profiles
- Required constraints for core fields
- Bean validation enforces format and length constraints at API boundary

## API Design

RESTful endpoints under `/api/candidates`:

- `POST /api/candidates` create
- `GET /api/candidates/{id}` read one
- `PUT /api/candidates/{id}` update
- `DELETE /api/candidates/{id}` delete
- `GET /api/candidates` search + filter + pagination

Search/filter behavior:

- Keyword search across multiple text columns
- Exact city/country match (case-insensitive)
- Skills contains match
- Experience range filtering with guard against invalid ranges
- Pageable response for scalability and UX

## Error Handling Strategy

Validation and domain errors are mapped to clear HTTP statuses:

- `400 Bad Request` for invalid payloads and invalid filter ranges
- `404 Not Found` for missing candidate IDs
- `409 Conflict` for duplicate email scenarios
- `500 Internal Server Error` fallback for unexpected exceptions

Error response includes:

- HTTP status and reason
- Human-readable message
- Validation detail list when applicable

## Persistence Approach

Current solution uses file-based H2 via JPA.

Why this choice:

- Very fast local setup
- No external dependency to run assignment
- Suitable for assignment-scale data

## Testing Strategy

Automated integration tests validate:

- Full CRUD lifecycle
- Search and multi-criteria filtering behavior
- Input validation behavior

Testing through `MockMvc` verifies both controller and service flow and catches serialization/HTTP contract issues.

## Engineering Quality Considerations

- **Code quality**: clear layer boundaries, small focused classes
- **Maintainability**: DTO/entity separation and centralized exception handling
- **Performance**: pagination support, filtered querying in database
- **Security**: request validation and strict error mapping reduce unsafe inputs
- **Scalability-ready API**: pageable endpoints and query criteria model

## How to Evolve for Significant Growth

If users and records increase substantially, evolve in phases:

1. **Database migration**
   - Move from H2 to PostgreSQL (or another production RDBMS)
   - Add indexes on commonly filtered columns (email, city, country, yearsOfExperience)
   - Normalize skills into a join table for precise filtering and indexing

2. **Service scalability**
   - Run multiple stateless app instances behind a load balancer
   - Externalize config and secrets
   - Add connection pooling tuning and query-performance monitoring

3. **Search performance**
   - Offload complex text search to Elasticsearch/OpenSearch for full-text relevance
   - Keep transactional data in RDBMS and sync searchable projections asynchronously

4. **Resilience and observability**
   - Add structured logging and trace IDs
   - Add metrics and dashboards (latency, error rates, DB query timings)
   - Add health checks and readiness probes

5. **Domain and platform evolution**
   - Introduce API versioning as contract expands
   - Split into bounded services only when domain complexity justifies it
   - Add asynchronous workflows (events/queues) for non-blocking side effects

6. **Testing and release rigor**
   - Add contract tests and broader test pyramid
   - Add performance/load tests
   - Use CI/CD pipelines with quality gates

This path keeps current simplicity while providing a clear upgrade route for scale.
