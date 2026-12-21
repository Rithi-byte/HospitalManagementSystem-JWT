# HospitalManagementSystem-JWT

A small Hospital Management System backend built with Java 21, Spring Boot, Spring Security, JWT and Spring Data JPA.
A user registers and logs in to get a JWT token. The token is needed for every patient API (create, view, update, delete).

## Branches
- main: README only
- develop: all completed steps
- feature/uc1-project-setup: Step 1, create the project and add the dependencies
- feature/uc2-entities: Step 2, User, Role and Patient entities
- feature/uc3-repositories: Step 3, UserRepository and PatientRepository
- feature/uc4-dtos: Step 4, AuthRequest, AuthResponse and PatientDto
- feature/uc5-services: Step 5, AuthService, PatientService and exception handling
- feature/uc6-jwt-security: Step 6, JwtService, JwtAuthenticationFilter and SecurityConfig
- feature/uc7-controllers: Step 7, AuthController and PatientController

## Packages
- config: SecurityConfig, JwtAuthenticationFilter, JwtService
- controller: AuthController, PatientController
- dto: AuthRequest, AuthResponse, PatientDto
- entity: User, Role, Patient
- exception: custom exceptions and GlobalExceptionHandler
- repository: UserRepository, PatientRepository
- service: AuthService, PatientService

## APIs
Public (no token):
- POST /api/auth/register
- POST /api/auth/login (returns the token)

Secured (header `Authorization: Bearer <token>`):
- POST /api/patients
- GET /api/patients
- GET /api/patients/{id}
- PUT /api/patients/{id}
- DELETE /api/patients/{id}

## Run
By default the app uses an H2 in-memory database, so it runs without MySQL.
The H2 console is at http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:hospital_db`, user `sa`).

To use MySQL, set the password and start with the mysql profile (the hospital_db database is created if missing):
```
set DB_PASSWORD=your_mysql_password
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```
Optional environment variables: DB_URL, DB_USERNAME (default root), JWT_SECRET (Base64, at least 256 bits).

## Test with curl
```
curl -X POST http://localhost:8080/api/auth/register -H "Content-Type: application/json" -d "{\"name\":\"Admin User\",\"email\":\"admin@gmail.com\",\"password\":\"Admin@123\"}"
curl -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d "{\"email\":\"admin@gmail.com\",\"password\":\"Admin@123\"}"
curl -X POST http://localhost:8080/api/patients -H "Authorization: Bearer <token>" -H "Content-Type: application/json" -d "{\"name\":\"Rahul Kumar\",\"age\":27,\"gender\":\"Male\",\"disease\":\"Fever\",\"address\":\"Chennai\",\"phoneNumber\":\"9876543210\"}"
curl http://localhost:8080/api/patients -H "Authorization: Bearer <token>"
curl http://localhost:8080/api/patients/1 -H "Authorization: Bearer <token>"
curl -X PUT http://localhost:8080/api/patients/1 -H "Authorization: Bearer <token>" -H "Content-Type: application/json" -d "{\"name\":\"Rahul Kumar\",\"age\":28,\"gender\":\"Male\",\"disease\":\"Viral Fever\",\"address\":\"Chennai\",\"phoneNumber\":\"9876543210\"}"
curl -X DELETE http://localhost:8080/api/patients/1 -H "Authorization: Bearer <token>"
```
Calling a patient API without a token, or with a wrong one, returns 401.
