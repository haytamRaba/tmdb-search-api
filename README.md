# TMDB API

Spring Boot 4 WebFlux project that wraps part of The Movie Database (TMDB) search API and returns simplified movie results.

## Stack

- Java 21
- Spring Boot 4
- Spring WebFlux
- Maven Wrapper
- Lombok
- Jackson

## Project Structure

```text
src/main/java/com/haytam/tmdb/tmdbapi
|- client        # Calls TMDB endpoints with WebClient
|- config        # WebClient and TMDB configuration
|- controller    # REST endpoints exposed by this app
|- dto           # Response DTOs
|- service       # Application service layer
|- util          # Mapping TMDB JSON to DTOs
```

## Configuration

Current application settings are in [`src/main/resources/application.properties`](C:\Users\admin\Downloads\projectDoctorat\tmdbapi\src\main\resources\application.properties).

Important properties:

```properties
tmdb.base.url=https://api.themoviedb.org/3
tmdb.api.key=tmdb_api_key
server.port=8080
```


## Run

Start the application with the Maven wrapper:

```powershell
.\mvnw spring-boot:run
```

Or build the jar first:

```powershell
.\mvnw clean package
java -jar target/tmdbapi-0.0.1-SNAPSHOT.jar
```

The application runs on `http://localhost:8080`.

## Implemented Endpoint

### Search Movies

`GET /api/movies`

Query parameters:

- `query` required, movie title or keyword
- `page` optional, defaults to `1`

Example:

```http
GET http://localhost:8080/api/movies?query=inception&page=1
```

Example response shape:

```json
{
  "page": 1,
  "totalPages": 1,
  "totalResults": 1,
  "results": [
    {
      "id": 27205,
      "title": "Inception",
      "overview": "A thief who steals corporate secrets...",
      "releaseDate": "2010-07-15",
      "voteAverage": 8.4,
      "genres": null,
      "posterPath": "/poster.jpg"
    }
  ]
}
```


