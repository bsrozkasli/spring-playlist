# Group2 Songs API — Simple REST API with Swagger (In‑Memory H2)

A small CRUD API for managing songs (playlist). Built with Spring Boot 3 and documented with Swagger UI. Data is stored in an in‑memory H2 database and resets on each restart.

## Live URLs
- Swagger UI: https://spring-playlist-production.up.railway.app/swagger-ui/index.html
- OpenAPI JSON: https://spring-playlist-production.up.railway.app/v3/api-docs

## Tech Stack
- Java 17
- Spring Boot 3.5
- H2 (in‑memory) + Spring Data JPA
- springdoc‑openapi (Swagger UI)

## Features
- CRUD for `Song`
- Validation on input
- Consistent errors using Spring `ProblemDetail`
- 3 sample songs added on startup

## API Quick Summary
Base path: `/api/group2/songs`

Endpoints:
- `POST /api/group2/songs` — Create (201)
- `GET /api/group2/songs` — List all
- `GET /api/group2/songs/{id}` — Get one
- `PUT /api/group2/songs/{id}` — Update
- `DELETE /api/group2/songs/{id}` — Delete (204)

Validation:
- `title`, `artist` must be non‑blank
- `durationSeconds` must be >= 1

## Run Locally
Requirements: Java 17+, Maven (or Maven Wrapper).

Windows PowerShell:
```
.\mvnw.cmd spring-boot:run
```
macOS/Linux:
```
./mvnw spring-boot:run
```
App: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- API root: `http://localhost:8080/api/group2/songs`
- H2 Console (dev): `http://localhost:8080/h2-console` (JDBC: `jdbc:h2:mem:playlist`, user: `sa`, password: empty)

## Example Requests
Create:
```
curl -X POST http://localhost:8080/api/group2/songs \
  -H "Content-Type: application/json" \
  -d '{"title":"Fix You","artist":"Coldplay","durationSeconds":295}'
```
List:
```
curl http://localhost:8080/api/group2/songs
```

## Deployment
I tried deploying to Azure App Service, but I couldn’t finish because of region/tier limits on the Free (F1) plan. In my subscription/regions, the pricing tier wasn’t available or there were capacity/quota errors. After a few attempts, I decided to deploy to Railway instead.

Railway
- Build: `./mvnw -DskipTests package`
- Start: `java -jar target/SimpleAPIDeployment-0.0.1-SNAPSHOT.jar`
- Notes: The app already supports `PORT` via `server.port=${PORT:8080}`. After deploy, open `/swagger-ui/index.html`.

## Deliverables
- Code: <ADD_YOUR_GITHUB_REPO_URL_HERE>
- Deployment (Swagger UI): https://spring-playlist-production.up.railway.app/swagger-ui/index.html
- OpenAPI JSON: https://spring-playlist-production.up.railway.app/v3/api-docs

## Troubleshooting (short)
- If `/v3/api-docs` returns 500 → global exception handler uses Spring `ProblemDetail`, which fixes common OpenAPI scan issues.
- Port binding in prod → `server.port=${PORT:8080}` already set.
- H2 Console should be used only in local/dev.

