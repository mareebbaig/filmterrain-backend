# 🎬 FilmTerrain Backend

A Spring Boot application backed by a PostgreSQL database. This project uses Docker Compose for easy local development.

---

## Running the App Locally

### 1. Build the JAR File (Not required anymore, docker includes build)

Use the included Maven wrapper to package your Spring Boot application:

```bash
./mvnw clean package
```

> This creates a `.jar` file in the `target/` directory.

---

### 🐳 2. Start with Docker Compose

Bring up the application and PostgreSQL database:

```bash
docker compose up
```

To run in the background (detached mode):

```bash
docker compose up -d
```

---

## Stopping the App

To stop and remove containers, networks, and volumes created by `docker compose up`:

```bash
docker compose down
```

