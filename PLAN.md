# PLAN

## 1. Overall goals and system scope

Short goal: Define the system scope, target users, and primary objectives.

Work checklist:
- [x] Write the system goals and target audience
- [x] Define scope: read-only API, no CRUD
- [x] Define API versioning (v1)

Output checklist:
- [x] Clear goals and scope documented
- [x] Scope limited to provinces/wards data

Git commit message:
- docs: define project goals and scope

## 2. JSON data source and import strategy

Short goal: Define the JSON source file and how it is imported into the DB.

Work checklist:
- [x] Confirm default DATA_FILE_PATH
- [x] Confirm supported JSON format
- [x] Define import flow on application startup

Output checklist:
- [x] DataLoader reads the correct JSON file
- [x] DB contains data after startup

Git commit message:
- feat: define json data source and import flow

## 3. JSON change detection and safe reload

Short goal: Safely and automatically reload data when the JSON file changes (either path or content).

Work checklist:
- [ ] Add config `app.data.file-path` in replacement of hardcoded `DATA_FILE_PATH` (resolving classpath files)
- [ ] Create `DataLoaderMetadata` entity and repository to store path and SHA-256 hash of imported JSON file, keeping historic logs of all successful imports
- [ ] Implement SHA-256 hashing utility in `DataLoader`
- [ ] Update `DataLoader` on startup to compare current file path and hash with the latest record from DB metadata
- [ ] Perform auto-reload (delete old data in wards/provinces, re-import, and insert new metadata log entry) only when differences are detected

Output checklist:
- [ ] Database automatically syncs when JSON file changes (path or content)
- [ ] Start-up is fast when JSON file remains unchanged (no re-imports)
- [ ] Reload logic works safely on app startup

Git commit message:
- feat: add automatic database update on json file change detection

## 4. API endpoints design (province/ward)

Short goal: Define read-only endpoints for provinces and wards.

Work checklist:
- [x] GET /api/v1/address/provinces
- [x] GET /api/v1/address/province?code=...
- [x] GET /api/v1/address/province?codeName=...
- [x] GET /api/v1/address/wards?code=...

Output checklist:
- [x] Endpoints work and return correct data
- [x] Query params are disambiguated

Git commit message:
- feat: implement address lookup endpoints

## 5. Response standardization and error handling

Short goal: Return consistent responses and clear errors.

Work checklist:
- [x] ApiResponse returns success, data, message
- [x] ErrorCode for province/ward not found
- [x] GlobalExceptionHandler returns correct HTTP status

Output checklist:
- [x] Response format is consistent
- [x] Errors include message and status

Git commit message:
- feat: standardize api responses and errors

## 6. API key authentication

Short goal: Restrict access to the API using API keys via custom filter.

Work checklist:
- [ ] Create `ApiKeyFilter` extending `OncePerRequestFilter` to validate `X-API-KEY` header without full Spring Security dependency
- [ ] Bypass Swagger-UI, Actuator health check endpoint `/actuator/health`, and static resources from authentication
- [ ] Configure active API key via application configuration (support ENV var `API_KEY` to share among personal projects)
- [ ] Add `UNAUTHORIZED` error code to `ErrorCode.java` and handle via JSON response when key is missing or invalid

Output checklist:
- [ ] Requests without valid API key are rejected with 401 Unauthorized JSON response
- [ ] Requests with valid API key succeed

Git commit message:
- feat: add custom api key filter authentication

## 7. CORS for frontend access

Short goal: Allow browser-based frontend apps to call the API.

Work checklist:
- [ ] Configure allowed origins dynamically via config `app.cors.allowed-origins` in `application.yml`
- [ ] Allow API key header `X-API-KEY`
- [ ] Allow required methods (`GET`, `OPTIONS`)

Output checklist:
- [ ] Frontend can call the API
- [ ] CORS is not overly permissive

Git commit message:
- feat: configure cors for frontend access

## 8. Swagger/OpenAPI documentation

Short goal: Provide Swagger docs for easy API lookup and testing with API Key support.

Work checklist:
- [x] Configure OpenAPI metadata
- [x] Document endpoints, params, responses
- [x] Add response examples
- [ ] Add `@SecurityScheme` and `@SecurityRequirement` to `OpenApiConfig` to support API Key input directly in Swagger UI (Authorize button)

Output checklist:
- [ ] Swagger UI shows complete docs
- [ ] Examples are visible
- [ ] Developers can authorize and test endpoints with API Key directly in Swagger UI

Git commit message:
- docs: enrich swagger documentation with api key security support

## 9. Environment configuration (dev/prod)

Short goal: Separate configuration for different environments.

Work checklist:
- [x] Use ENV vars for DB credentials
- [ ] Configure API Key (`app.security.api-key`), allowed origins (`app.cors.allowed-origins`), and data file path (`app.data.file-path`) in `application.yml`
- [x] Split dev/prod config if needed
- [x] Document env setup

Output checklist:
- [ ] Runs in both dev and prod
- [x] No sensitive info hardcoded

Git commit message:
- chore: add environment-based configuration

## 10. Database setup and connection

Short goal: Ensure stable DB setup and connectivity.

Work checklist:
- [x] Provide Docker command/compose for Postgres
- [x] Verify app DB connectivity
- [x] Configure connection pool basics if needed

Output checklist:
- [x] App connects to DB successfully
- [x] DB is stable under load

Git commit message:
- chore: document database setup

## 11. Monitoring/healthcheck (actuator)

Short goal: Provide a health endpoint for monitoring.

Work checklist:
- [ ] Add spring-boot-starter-actuator to `pom.xml`
- [ ] Expose health endpoint `/actuator/health` only
- [ ] Ensure health endpoint is publicly accessible without API Key authentication

Output checklist:
- [ ] /actuator/health returns status 200/UP
- [ ] Can be used for deploy/monitor

Git commit message:
- feat: add actuator health endpoint

## 12. Minimal testing (smoke tests)

Short goal: Ensure core endpoints work via basic tests.

Work checklist:
- [x] Test provinces endpoint returns 200 (locally before API key addition)
- [ ] Update tests to include valid API key in headers
- [ ] Add test for unauthorized requests (without API key)
- [ ] Add test for public access of `/actuator/health`

Output checklist:
- [ ] Tests pass locally
- [ ] Test instructions are documented

Git commit message:
- test: add basic api smoke tests with security coverage
