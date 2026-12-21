# User Role API

Spring Boot 4, Java 25, Spring Data JPA and PostgreSQL.

## Run locally

Create a PostgreSQL database named `app_db` and ensure the configured user can create and update tables. The default connection is `jdbc:postgresql://localhost:5432/app_db` with username and password `postgres`. Override these with `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` environment variables.

Run `./mvnw spring-boot:run`. Open [Swagger UI](http://localhost:8080/swagger-ui/index.html).

Hibernate updates the schema at startup. Existing tables with the previous names are not automatically renamed or migrated.

## Endpoints

Each resource supports POST and GET at its collection URL, GET/PUT/DELETE at `/{id}), and GET at `/page?page=0&size=10`.

- `/api/users`
- `/api/roles`
- `/api/permissions`
- `/api/role-users`
- `/api/role-permissions`
- `/api/role-menus`

Additional lookups are available at `/api/roles/user/{userId}` and `/api/permissions/role/{roleId}`.

User requests require `username` and `password`. Responses omit `password`. Omitted or null account flags default to true on create and update. Join requests use IDs, for example `{"roleId":1,"userId":2}`, `{"roleId":1,"permissionId":3}`, and `{"roleId":1,"menuId":4}`.

Run `./mvnw test` for automated tests. Tests use an in-memory H2 database in PostgreSQL compatibility mode.
