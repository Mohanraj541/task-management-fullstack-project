# Task Management Backend (Spring Boot)

### Run (H2 in-memory)
```bash
mvn spring-boot:run
```
H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:taskdb`)

### Switch to MySQL
- Update `application.properties` (uncomment MySQL, set credentials)
- Create DB `taskdb`
- Restart the app
