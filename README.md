# Pettopia API

A Spring Boot REST API for a pet e-commerce platform, built as a study of clean layered architecture, JPA, and Spring Security. Started as a university assignment, currently being expanded into a portfolio-grade backend service.

[![Build](https://img.shields.io/badge/build-passing-brightgreen)]()
[![Java](https://img.shields.io/badge/Java-25-orange)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.2-brightgreen)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/license-MIT-blue)](LICENSE)

---

## What this is

A backend service exposing REST endpoints for product discovery, inventory risk analysis, and admin operations over a relational pet-products catalog. Modelled on real e-commerce concerns: products, customers, orders, reviews, discounts, and category trees.

The codebase is being expanded in public over a one-week sprint — see [Roadmap](#roadmap) for what's shipping next.

## Architecture

The service follows a strict layered architecture. Each layer has exactly one responsibility and no knowledge of the layers above or below it. A request travels down through the layers; the response travels back up.

```mermaid
flowchart TD
    Client[HTTP Client]
    Controller["ProductDiscoveryController<br/><i>Entry point · @RestController</i>"]
    Service["ProductDiscoveryService<br/><i>Business logic · @Service</i>"]
    Repository["ProductRepository<br/><i>Data access · @Repository</i>"]
    Database[("MySQL database")]

    Client -->|"GET /products/discovery"| Controller
    Controller -->|"service.discoverProducts(sort)"| Service
    Service -->|"repository.findActiveProducts()"| Repository
    Repository -->|"JPQL → SQL via Hibernate"| Database

    Database -.->|"rows"| Repository
    Repository -.->|"Entity (Product)"| Service
    Service -.->|"DTO (ProductDiscoveryDTO)"| Controller
    Controller -.->|"JSON response"| Client
```

### Layer responsibilities

| Layer | Class example | Job | Annotation |
|-------|---------------|-----|------------|
| Controller | `ProductDiscoveryController` | Translate HTTP ↔ method calls. Extract query params, return responses. No business logic. | `@RestController` |
| Service | `ProductDiscoveryService` | Business logic (the *trending score* formula, sorting rules). Coordinates repositories. | `@Service` |
| Repository | `ProductRepository` | Data access. Spring Data JPA generates the implementation from the interface signature. | `@Repository` (implicit) |
| Entity | `Product`, `Customer`, `Order` | JPA-mapped object representing a database row. Internal domain model. | `@Entity` |
| DTO | `ProductDiscoveryDTO` | API contract — the shape returned to clients. Decoupled from the entity. | None |

### Why entities and DTOs are separate

The `Product` entity has 14 fields, two `@OneToMany` relationships, a `@ManyToOne` to `Category`, and is bound to the database schema. The `ProductDiscoveryDTO` has 7 carefully chosen fields and is bound to the API contract. Keeping them separate means database refactors don't break API consumers, and API evolution doesn't force database migrations.

## Tech stack

- **Language:** Java 25
- **Framework:** Spring Boot 4.0.2
- **Web:** Spring MVC (`spring-boot-starter-webmvc`)
- **Security:** Spring Security with HTTP Basic and role-based access (`admin`, `manager`, `staff`)
- **Persistence:** Spring Data JPA + Hibernate
- **Database:** MySQL
- **Serialization:** Jackson (JSON), with XML support via `jackson-dataformat-xml`
- **PDF generation:** iText 7
- **Build:** Maven

## Project structure

```
src/main/java/pettopia/api/com/
├── PettopiaApi2026Application.java   # Spring Boot entry point
├── controller/                        # HTTP layer
│   ├── ProductDiscoveryController.java
│   ├── AdminInventoryController.java
│   └── GlobalExceptionHandler.java
├── service/                           # Business logic layer
│   ├── ProductDiscoveryService.java
│   └── InventoryRiskService.java
├── repository/                        # Data access layer (Spring Data JPA)
│   ├── ProductRepository.java
│   ├── InventoryRiskRepository.java
│   └── AdminUserRepository.java
├── entities/                          # JPA-mapped domain model
│   ├── Product.java
│   ├── Customer.java
│   ├── Order.java
│   ├── OrderItem.java
│   ├── OrderStatus.java
│   ├── Review.java
│   ├── Category.java
│   ├── DiscountCode.java
│   └── AdminUser.java
├── dto/                               # API contract objects
│   ├── ProductDiscoveryDTO.java
│   └── InventoryRiskDTO.java
└── security/                          # Authentication + authorization
    ├── SecurityConfig.java
    └── AdminUserDetailsService.java
```

## Getting started

### Prerequisites

- Java 25
- MySQL 8.x running locally
- Maven (or use the bundled `./mvnw` wrapper)

### Database setup

Create the database and load the seed data:

```bash
mysql -u root -p -e "CREATE DATABASE pettopia;"
mysql -u root -p pettopia < src/main/resources/static/sql/pettopia.sql
```

### Configuration

Update `src/main/resources/application.properties` with your MySQL credentials, or override at runtime:

```bash
SPRING_DATASOURCE_USERNAME=root \
SPRING_DATASOURCE_PASSWORD=yourpassword \
./mvnw spring-boot:run
```

The app starts on `http://localhost:8080`.

### Test credentials

Spring Security is configured with three in-memory users (for development only — see [Roadmap](#roadmap) for production-grade auth):

| Username  | Password    | Role    |
|-----------|-------------|---------|
| admin     | admin123    | admin   |
| manager   | manager123  | manager |
| staff     | staff123    | staff   |

## API endpoints

### Currently implemented

| Method | Path                       | Auth required | Description |
|--------|----------------------------|---------------|-------------|
| GET    | `/products/discovery`      | No            | List active products ranked by a trending score combining rating, recent sales, and review count. Supports `?sort=trending\|top_rated\|most_reviewed\|price_asc\|price_desc`. |
| GET    | `/admin/inventory/risk`    | admin, manager | Identify products at risk of stockout based on recent sales velocity. |

### Example request

```bash
curl http://localhost:8080/products/discovery?sort=top_rated
```

```json
[
  {
    "productId": 1,
    "name": "Premium Dog Food",
    "price": 29.99,
    "averageRating": 4.8,
    "reviewCount": 142,
    "unitsSoldLast30Days": 87,
    "trendingScore": 53.2
  }
]
```

## Roadmap

This service is being expanded over a one-week sprint. Each day ships a single coherent improvement.

- [x] **Day 1 — Documentation foundation:** README, architecture diagram, LICENSE, hygiene.
- [ ] **Day 2 — API documentation:** Springdoc OpenAPI / Swagger UI for live, browsable API docs.
- [ ] **Day 3 — Resource coverage:** Add controllers, services, and repositories for `Customer`, `Order`, `Review`, `Category`.
- [ ] **Day 4 — Validation & error handling:** Bean Validation (`@NotNull`, `@Email`, `@DecimalMin`, etc.) on request DTOs. Expand `GlobalExceptionHandler` to return RFC 7807 `ProblemDetail` error responses.
- [ ] **Day 5 — Pagination & HATEOAS:** Convert list endpoints to `Pageable`. Add hypermedia links to responses using `EntityModel` and `WebMvcLinkBuilder`.
- [ ] **Day 6 — Tests:** Unit tests with JUnit 5 + Mockito. Integration tests with `@SpringBootTest` + MockMvc. JaCoCo coverage reporting.
- [ ] **Day 7 — CI/CD & deployment:** GitHub Actions for build + test on push. Multi-stage Dockerfile. Deploy to Render / Railway free tier.

### Known limitations (being addressed in the roadmap)

- Password storage uses `NoOpPasswordEncoder` (plaintext) — development only. Day 4-5 will introduce BCrypt + JWT.
- Most entities (`Customer`, `Order`, `Review`, `Category`, `DiscountCode`) have no REST endpoints yet — Day 3.
- No request validation — Day 4.
- No automated tests beyond the empty Spring Boot context test — Day 6.

## License

MIT — see [LICENSE](LICENSE).

---

Built by [Ghufran Aslam](https://github.com/gufran0007) — final-year BSc Software Development, TUS Limerick.
