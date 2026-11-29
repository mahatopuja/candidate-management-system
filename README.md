# Candidate Management Application

A Java Spring Boot application that manages candidate profiles with CRUD operations, search, multi-criteria filtering, persistence, and automated tests.

## Tech Stack

- Java 17
- Spring Boot 3.3
- Spring Web
- Spring Data JPA
- Bean Validation
- H2 database (file-based persistence)
- JUnit 5 + Spring Boot Test + MockMvc

## Features

- Create candidate information
- View candidate information
- Update candidate information
- Delete candidate information
- Search candidates with keyword
- Filter candidates by multiple criteria:
  - `skill`
  - `city`
  - `country`
  - `minExperience`
  - `maxExperience`
- Validation and error handling for invalid input
- Persistent storage in local H2 file database
- Automated integration tests

## Project Structure

- `src/main/java/com/assignment/candidate/controller` - REST API layer
- `src/main/java/com/assignment/candidate/service` - business logic and search specifications
- `src/main/java/com/assignment/candidate/repository` - data access
- `src/main/java/com/assignment/candidate/model` - JPA entities
- `src/main/java/com/assignment/candidate/dto` - API request/response objects
- `src/main/java/com/assignment/candidate/exception` - centralized exception handling
- `src/test/java/com/assignment/candidate` - automated tests

## How To Run

### Prerequisites

- Java 17+
- Maven 3.9+

### Start Application

```bash
mvn spring-boot:run
```

Application starts on `http://localhost:8080`.

### Run Tests

```bash
mvn test
```

## API Endpoints

Base path: `/api/candidates`

### Create Candidate

`POST /api/candidates`

Example request body:

```json
{
  "firstName": "Ava",
  "lastName": "Stone",
  "email": "ava.stone@example.com",
  "phone": "+1 202 555 0198",
  "skills": "java,spring,sql",
  "yearsOfExperience": 5,
  "currentCompany": "TechWorks",
  "desiredRole": "Senior Backend Engineer",
  "city": "Berlin",
  "country": "Germany"
}
```

### Get Candidate

`GET /api/candidates/{id}`

### Update Candidate

`PUT /api/candidates/{id}`

### Delete Candidate

`DELETE /api/candidates/{id}`

### Search/Filter Candidates

`GET /api/candidates`

Supported query params:

- `keyword`
- `skill`
- `city`
- `country`
- `minExperience`
- `maxExperience`
- Standard pageable params: `page`, `size`, `sort`

Example:

```http
GET /api/candidates?keyword=java&city=Berlin&minExperience=5&maxExperience=10
```

## Persistence

Data is persisted to a file-based H2 database:

- JDBC URL: `jdbc:h2:file:./data/candidatesdb;AUTO_SERVER=TRUE`

H2 console is enabled:

- URL: `http://localhost:8080/h2-console`

## Notes

- This environment did not have Maven installed, so command execution could not be run here. The code compiles cleanly in editor diagnostics and includes test coverage.
