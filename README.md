# Eureka Server Learning — Spring Cloud Microservices Demo

A learning project demonstrating **Netflix Eureka** service discovery with Spring Boot / Spring Cloud,
using a simple real-estate domain. Includes two clients that register with Eureka, expose REST APIs
(documented with Swagger), persist data with H2 + JPA, map with MapStruct, and discover each other
through Eureka.

## Modules

| Module            | Port | Description                                                        |
|-------------------|------|--------------------------------------------------------------------|
| `EurekaServer`    | 8761 | Eureka discovery server (`@EnableEurekaServer`)                    |
| `ServiceAClient`  | 8081 | `Estate` service — CRUD + MapStruct + Swagger, registers in Eureka |
| `ServiceBClient`  | 8082 | `Customer` service — CRUD + MapStruct + Swagger; calls ServiceA through Eureka discovery |

> The root project (`EurekaServerLearning`) is the original generated Spring Boot app and is kept for reference;
> the actual Eureka server lives in the `EurekaServer/` module.

## Tech stack

- Java 24, Spring Boot 4.1, Spring Cloud 2025.1.x
- Spring Cloud Netflix Eureka (server + client)
- Spring Data JPA + H2 (in-memory)
- MapStruct (entity ↔ DTO mapping)
- springdoc-openapi (Swagger UI)
- Lombok

## Running

Start each module in order (Eureka first), from its own folder:

```bash
cd EurekaServer   && ./gradlew bootRun   # http://localhost:8761
cd ServiceAClient && ./gradlew bootRun   # http://localhost:8081
cd ServiceBClient && ./gradlew bootRun   # http://localhost:8082
```

## Endpoints

**Eureka dashboard**
- http://localhost:8761/

**ServiceAClient (Estate)**
- Swagger UI: http://localhost:8081/swagger-ui/index.html
- API: `GET/POST/PUT/DELETE /api/estates`
- H2 console: http://localhost:8081/h2-console (`jdbc:h2:mem:estatedb`, user `sa`)

**ServiceBClient (Customer)**
- Swagger UI: http://localhost:8082/swagger-ui/index.html
- API: `GET/POST/PUT/DELETE /api/customers`
- Discovery call (ServiceB → Eureka → ServiceA): `GET /api/customers/estates`
- H2 console: http://localhost:8082/h2-console (`jdbc:h2:mem:customerdb`, user `sa`)

## Example

```bash
# Create an estate in ServiceA
curl -X POST http://localhost:8081/api/estates \
  -H "Content-Type: application/json" \
  -d '{"name":"Sea View Apartment","price":150000.0,"status":"EMPTY"}'

# Fetch it from ServiceB via Eureka discovery
curl http://localhost:8082/api/customers/estates
```
