# PolicyCenter Integration API Simulator

## Project Overview

A Spring Boot REST API simulator inspired by Guidewire PolicyCenter concepts. This project demonstrates insurance account management, policy creation, policy lifecycle management, request validation, and centralized exception handling.

**Note:** This is an independent simulator built to demonstrate integration development concepts. It is not an actual Guidewire PolicyCenter implementation.

## Technologies Used

- Java 21
- Spring Boot 4.2.1
- Spring MVC (REST APIs)
- Bean Validation
- Maven
- JUnit 5
- Mockito
- MockMvc
- Swagger / OpenAPI
- ConcurrentHashMap for in-memory storage

## Application Architecture

The application follows a layered architecture:

- **Controller:** Exposes REST endpoints and handles HTTP requests.
- **Service:** Implements business logic and policy lifecycle rules.
- **Request:** Contains incoming API request models and validation rules.
- **Response:** Defines API response models.
- **Exception:** Contains custom exceptions and centralized exception handling.
- **Config:** Contains CORS and OpenAPI configuration.

## Account APIs

Base path: `/api/v1/accounts`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/` | Create an account |
| GET | `/{accountId}` | Retrieve an account |
| PUT | `/{accountId}` | Update account phone number |
| PUT | `/{accountId}/deactivate` | Deactivate an account |

### Account Business Rules

- Email addresses must be unique.
- New accounts are created with ACTIVE status.
- Only active accounts can have their phone number updated.
- Deactivated accounts cannot be used to create new policies.

## Policy APIs

Base path: `/api/v1/policies`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/` | Create a policy |
| GET | `/{policyId}` | Retrieve a policy |
| GET | `/api/v1/accounts/{accountId}/policies` | Retrieve policies for an account |
| PUT | `/{policyId}/quote` | Quote a policy |
| PUT | `/{policyId}/bind` | Bind a policy |
| PUT | `/{policyId}/cancel` | Cancel a bound policy |

### Policy Lifecycle

The simulator implements the following simplified lifecycle:

`DRAFT → QUOTED → BOUND → CANCELLED`

### Policy Business Rules

- A policy can only be created for an existing ACTIVE account.
- Premium must be greater than zero.
- Effective date must be before expiration date.
- Only DRAFT policies can be quoted.
- Only QUOTED policies can be bound.
- Only BOUND policies can be cancelled.
- Invalid lifecycle transitions are rejected.

## Exception Handling

Centralized exception handling provides consistent API error responses.

Examples include:

- `400 Bad Request` – Invalid request or validation failure.
- `404 Not Found` – Account or policy does not exist.
- `409 Conflict` – Duplicate email or invalid business state.
- `405 Method Not Allowed` – Unsupported HTTP method.

## Testing

The project includes:

- Service-layer unit tests using JUnit 5.
- Exception and business-rule tests.
- Controller-layer tests using MockMvc.
- Mockito for isolating controller tests from service implementation.

Run tests using:

```bash
mvn clean test
```

## Running the Application

Start the application:

```bash
mvn spring-boot:run