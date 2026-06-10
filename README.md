# Land Route Finder

A Spring Boot service that calculates the shortest land route between two countries by fewest border crossings.

## Prerequisites

- **Java 17+** (ensure `JAVA_HOME` points to a Java 17+ JDK)
- Maven 3.9+ (or use the included `mvnw` wrapper)

## Build

```bash
./mvnw clean package
```

On Windows:
```cmd
.\mvnw.cmd clean package
```

## Run

Using the Spring Boot plugin:
```bash
./mvnw spring-boot:run
```

Or run the packaged JAR:
```bash
java -jar target/developer-test-0.0.1-SNAPSHOT.jar
```

The service starts on `http://localhost:8080`.

## Usage

```
GET /routing/{origin}/{destination}
```

Both `origin` and `destination` are [ISO 3166-1 alpha-3](https://en.wikipedia.org/wiki/ISO_3166-1_alpha-3) country codes (e.g. `CZE`, `AUT`, `ITA`).

> **Windows note:** PowerShell's built-in `curl` is an alias for `Invoke-WebRequest`, which throws
> on 4xx responses and hides the body. Use `curl.exe` (ships with Windows 10 1803+) instead.

### Example — shortest land route from Czech Republic to Italy

Linux / macOS / Git Bash:
```bash
curl http://localhost:8080/routing/CZE/ITA
```

Windows PowerShell:
```powershell
curl.exe http://localhost:8080/routing/CZE/ITA
```

Response (`200 OK`):
```json
{
  "route": ["CZE", "AUT", "ITA"]
}
```

### Error responses (`400 Bad Request`)

Unknown country code:

Linux / macOS / Git Bash:
```bash
curl http://localhost:8080/routing/XXX/ITA
```

Windows PowerShell:
```powershell
curl.exe http://localhost:8080/routing/XXX/ITA
```

```json
{
  "status": 400,
  "detail": "Unknown country code: XXX"
}
```

No land route exists (e.g. island nations):

Linux / macOS / Git Bash:
```bash
curl http://localhost:8080/routing/CZE/USA
```

Windows PowerShell:
```powershell
curl.exe http://localhost:8080/routing/CZE/USA
```

```json
{
  "status": 400,
  "detail": "No land route exists between CZE and USA"
}
```

## Code formatting

The project uses [Google Java Format](https://github.com/google/google-java-format) via `fmt-maven-plugin`. Run it manually to reformat all source files:

```bash
./mvnw fmt:format
```

(Requires Java 17+ as active JDK — same as the build itself.)

## Tests

```bash
./mvnw test
```

Runs 10 tests across three layers:
- **Unit tests** (`LandGraphServiceTest`) — 5 scenarios, no Spring context
- **Web layer tests** (`RoutingExceptionHandlerTest`) — 2 scenarios, mocked service
- **Integration tests** (`LandRouteControllerIntegrationTest`) — 3 scenarios, full context
