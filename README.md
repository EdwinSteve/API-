Mini GitHub-like API (Spring Boot + Postgres)

How to run:
1. Ensure Java 17 and Maven are installed.
2. Create database: `createdb mini_github` (or change application.properties).
3. Update src/main/resources/application.properties with your Postgres credentials and jwt.secret.
4. From project root:
   mvn clean package
   mvn spring-boot:run

Endpoints:
- POST /api/auth/register  -> register {username,email,password}
- POST /api/auth/login     -> login {username,password} returns JWT
- GET  /api/users          -> list users (auth required)
- POST /api/files/upload   -> upload multipart file (auth required)
- GET  /api/files          -> list all files (auth required)
- GET  /api/files/{id}     -> download file by id (auth required)
- GET  /api/files/by-user-id/{userId}
- GET  /api/files/by-username/{username}
