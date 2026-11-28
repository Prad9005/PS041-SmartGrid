# PS041 – GridPulse Smart Grid Energy Telemetry & Anomaly Monitoring

## Requirements
- JDK 17, Maven 3.9+, Postman. MySQL is not required for this first local milestone: Meter Service uses H2 in-memory so the APIs can be tested immediately.

## Build
From this directory: `mvn clean package -DskipTests`

## Run (six separate terminals, from project root)
1. `mvn -pl eureka-server spring-boot:run`
2. `mvn -pl auth-service spring-boot:run`
3. `mvn -pl meter-service spring-boot:run`
4. `mvn -pl alert-service spring-boot:run`
5. `mvn -pl usage-service spring-boot:run`
6. `mvn -pl api-gateway spring-boot:run`

Eureka dashboard: http://localhost:8761
Gateway: http://localhost:8080

## Demo credentials
- admin / admin123
- user / user123

POST `/api/auth/login` through gateway with JSON `{"username":"admin","password":"admin123"}`.
POST `/api/meters/readings` with `{"meterId":"MTR-1001","customerId":"CUST-01","readingKwh":1200}` then another reading e.g. 1325.
GET `/api/usage/MTR-1001/report` calculates the difference between first and latest cumulative readings and calls Alert Service with a demo threshold of 100 kWh.
GET `/api/alerts` lists generated high-consumption alerts.

## Important scope/security note
This is a runnable hackathon starter, not production security. The demo login is hard-coded, the JWT secret is for local development, and Gateway routes requests but does not yet validate JWTs. Usage Service currently calls Meter and Alert by localhost ports, and alert threshold is a demo constant. Next implementation milestone: persisted users with BCrypt + role-based JWT validation at Gateway, configurable thresholds, service-discovery-based clients, MySQL persistence, tests, and Docker Compose.
