# Group2 Songs API — Simple REST API with Swagger (In-Memory)



## Tech Stack
- Java 17
- Spring Boot 3.5
- springdoc-openapi (Swagger UI)

## API Summary
Base path: `/api/group2/songs`

Endpoints:
- `POST /api/group2/songs` — Create (201)
- `GET /api/group2/songs` — List all
- `GET /api/group2/songs/{id}` — Get one
- `PUT /api/group2/songs/{id}` — Update
- `DELETE /api/group2/songs/{id}` — Delete (204)

Validation:
- `title`, `artist` required (non-blank)
- `durationSeconds` required and must be >= 1

Standardized error responses provided for validation errors (400), malformed JSON (400), and not found (404).

## How to Run Locally
Prereqs: Java 17+, Maven or the included Maven Wrapper.

- On Windows PowerShell:
```
./mvnw.cmd spring-boot:run
```
- On macOS/Linux:
```
./mvnw spring-boot:run
```

App starts on `http://localhost:8080`.
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- API root: `http://localhost:8080/api/group2/songs`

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

Get one:
```
curl http://localhost:8080/api/group2/songs/1
```

Update:
```
curl -X PUT http://localhost:8080/api/group2/songs/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Yellow","artist":"Coldplay","durationSeconds":270}'
```

Delete:
```
curl -X DELETE http://localhost:8080/api/group2/songs/1
```

