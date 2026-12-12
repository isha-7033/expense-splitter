# Smart Expense Splitter

Split group expenses and see who pays whom.

**Tech:** Java 17, Spring Boot 3, Spring Data JPA, H2, JUnit 5, HTML/JS

## Highlights
- Greedy settlement with priority queues, O(n log n), at most n-1 payments
- Money stored as integer paise
- Request validation and unit tests

## Run
    mvn test
    mvn spring-boot:run
Open http://localhost:8080

## API
- GET/POST /api/groups/{group}/expenses
- GET /api/groups/{group}/settlements

## Future scope
Login with Spring Security, unequal splits, MySQL, Docker
