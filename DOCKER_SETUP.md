# Docker Setup

Runtime: Docker Engine through Colima.

PostgreSQL:
```bash
docker run --name lakeshore-postgres   -e POSTGRES_DB=lakeshore   -e POSTGRES_USER=postgres   -e POSTGRES_PASSWORD=postgres   -p 5432:5432   -d postgres:16
```

Build:
```bash
./mvnw clean package -DskipTests
docker build -t lakeshore-member-service .
```

Dockerfile:
```dockerfile
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/lakeshore-member-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Do not put `target/` in `.dockerignore`.
