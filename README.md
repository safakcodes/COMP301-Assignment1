# Vehicle Service Management – COMP301 Assignment 1

Vehicle Service Management application for COMP301 Assignment 1, demonstrating synchronous microservice communication using Java 21, Spring Boot, Maven, Spring Data JPA, H2 and RestClient.

## Run locally (no Docker)
1. Start instructor `parts-inventory-service` at port 8081.
2. Run `mvn spring-boot:run` here. Vehicle service listens on port 8080.
3. Health check: `GET http://localhost:8080/api/health`.
4. H2 console: `http://localhost:8080/h2-console`; JDBC URL `jdbc:h2:mem:vehiclesdb`, user `sa`, blank password.

## Testing
- Customer and vehicle registration
- Appointment creation and retrieval
- Multiple-part price calculation
- Customer and vehicle appointment queries
- HTTP 400, 404, 409 and 503 error handling
- Total verification following rejected appointments

Runtime tests were performed using curl.

## Provided Starter Template
- Customer, Vehicle, ServiceAppointment and AppointmentItem entity skeletons with relationships
- JPQL and Named Query repository declarations
- Customer and vehicle registration/list endpoints
- `RestClient` wrapper skeleton and appointment service/controller TODOs

## Assignment Requirements
Complete appointment creation and retrieval; remote part lookup and availability checks; error mapping (404, 409, 503, 400); server-side prices/totals; all required endpoints; `@RestControllerAdvice`; tests; and JSON-safe DTO responses (avoid bidirectional entity serialization recursion). Refer to the lab handout for full requirements.
