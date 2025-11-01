# Songs REST API








### Prerequisites
- Java 17 or higher
- Maven 3.6+ (Maven Wrapper included)

### Running Locally

**Windows:**
```bash
.\mvnw.cmd spring-boot:run
```

**macOS/Linux:**
```bash
./mvnw spring-boot:run
```

### Access Points
- **Swagger UI**: `http://localhost:8080/swagger-ui`
- **OpenAPI JSON**: `http://localhost:8080/v3/api-docs`
- **API Base URL**: `http://localhost:8080/api/group2/songs`

## 📚 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/group2/songs` | Create a new song |
| `GET` | `/api/group2/songs` | Get all songs |
| `GET` | `/api/group2/songs/{id}` | Get song by ID |
| `PUT` | `/api/group2/songs/{id}` | Update a song |
| `DELETE` | `/api/group2/songs/{id}` | Delete a song |

### Example Request

```bash
curl -X POST http://localhost:8080/api/group2/songs \
  -H "Content-Type: application/json" \
  -d '{"title":"Fix You","artist":"Coldplay","durationSeconds":295}'
```

##  Design & Architecture

### Architecture Layers

The application follows a layered architecture pattern:

1. **Controller Layer** (`SongController`)
   - Handles HTTP requests and responses
   - Validates input using Jakarta Bean Validation
   - Returns appropriate HTTP status codes

2. **Service Layer** (`SongService`)
   - Contains business logic
   - Handles entity mapping and transformations
   - Throws custom exceptions for error scenarios

3. **Repository Layer** (`SongRepository`)
   - Extends Spring Data JPA `JpaRepository`
   - Provides automatic CRUD operations
   - No custom queries needed for basic operations

4. **Exception Handling** (`GlobalExceptionHandler`)
   - Centralized error handling using `@RestControllerAdvice`
   - Returns standardized `ProblemDetail` responses (RFC 7807)
   - Handles validation errors, not found errors, and malformed JSON

### Design Decisions

1. **In-Memory Database (H2)**
   - Chosen for simplicity and quick development
   - No external database setup required
   - Data resets on application restart (acceptable for this project scope)

2. **Spring Data JPA**
   - Reduces boilerplate code for database operations
   - Automatic query generation from method names
   - Easy migration to persistent databases if needed

3. **RESTful Design**
   - Follows REST principles with proper HTTP verbs
   - Uses appropriate HTTP status codes (201, 200, 404, 204, 400)
   - Resource-based URL structure (`/api/group2/songs`)

4. **ProblemDetail for Errors**
   - Adopts RFC 7807 standard for error responses
   - Provides structured, machine-readable error information
   - Consistent error format across all endpoints

5. **Swagger/OpenAPI Documentation**
   - Automatic API documentation generation
   - Interactive UI for testing endpoints
   - Schema annotations on models for better documentation

6. **CORS Configuration**
   - Configured to allow cross-origin requests
   - Separate mappings for API endpoints, Swagger UI, and OpenAPI docs
   - Useful for frontend integration

7. **Validation Strategy**
   - Bean Validation annotations on entity (`@NotBlank`, `@NotNull`, `@Min`)
   - Automatic validation at controller level with `@Valid`
   - Clear error messages for validation failures

##  Assumptions

1. **Database Persistence**: Data persistence is not required - in-memory H2 database is sufficient for this project. Data loss on restart is acceptable.

2. **API Scope**: The API focuses on basic CRUD operations for songs. Additional features like search, pagination, or filtering were not required for the initial implementation.

3. **Authentication/Authorization**: No authentication or authorization mechanisms are implemented. The API is publicly accessible (as per requirements).

4. **Port Configuration**: The application supports dynamic port configuration via environment variable (`PORT`), making it deployment-ready for cloud platforms.

5. **Error Handling**: All errors are handled gracefully with meaningful messages. The API never exposes internal implementation details or stack traces.

6. **Data Validation**: Client-side validation is expected, but server-side validation is enforced to ensure data integrity.

7. **Deployment**: The application is designed to be deployed on cloud platforms (Railway, Azure, AWS, Render, etc.) without code changes, only configuration.

##  Issues Encountered & Solutions



### Issue 2: Duplicate OpenAPI Definitions
**Problem**: OpenAPI documentation was not generating correctly due to conflicting definitions.

**Root Cause**: Both `@OpenAPIDefinition` annotation on the main application class and `@Bean` OpenAPI configuration existed simultaneously, causing conflicts.

**Solution**: Removed `@OpenAPIDefinition` annotation from `SimpleApiDeploymentApplication` class and kept only the bean-based configuration in `OpenApiConfig`.

### Issue 3: Port Configuration for Deployment
**Problem**: Initial deployment attempts failed because the application wasn't properly configured to use dynamic ports from cloud platform environment variables.

**Solution**: 
- Used `${PORT:8080}` syntax in `application.properties` to support both environment variables and default value
- Added `server.forward-headers-strategy=framework` for proper handling behind proxies/load balancers

### Issue 4: Azure App Service Deployment Challenges
**Problem**: Attempted to deploy to Azure App Service but encountered region/tier limitations on the Free (F1) plan. The pricing tier wasn't available in the selected regions, and there were capacity/quota errors.

**Solution**: 
- Switched deployment platform to Railway, which provides better support for Java/Spring Boot applications
- Railway automatically handles JAR file deployment and port configuration
- No additional configuration files needed beyond standard Maven build



##  Tech Stack

- **Java 17**
- **Spring Boot 3.5.7**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Springdoc OpenAPI 2.7.0** (Swagger UI)
- **Jakarta Bean Validation**
- **Maven**

##  Building & Deployment

### Build
```bash
.\mvnw.cmd clean package
```

### Deploy to Railway
- **Build Command**: `./mvnw -DskipTests package`
- **Start Command**: `java -jar target/SimpleAPIDeployment-0.0.1-SNAPSHOT.jar`

### Live URLs
- **Swagger UI**: [https://spring-playlist-production.up.railway.app/swagger-ui/index.html](https://spring-playlist-production.up.railway.app/swagger-ui/index.html)
- **OpenAPI JSON**: [https://spring-playlist-production.up.railway.app/v3/api-docs](https://spring-playlist-production.up.railway.app/v3/api-docs)

##  Project Structure

```
src/main/java/org/example/simpleapideployment/
├── config/
│   ├── CorsConfig.java          # CORS configuration
│   └── OpenApiConfig.java       # OpenAPI/Swagger configuration
├── song/
│   ├── Song.java                # Entity model with validation
│   ├── SongController.java      # REST endpoints
│   ├── SongService.java         # Business logic
│   ├── SongRepository.java      # Data access (JPA)
│   ├── SongNotFoundException.java
│   └── GlobalExceptionHandler.java
└── SimpleApiDeploymentApplication.java
```

---

