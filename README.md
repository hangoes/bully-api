<p align="center">
    <img src="./docs/assets/logo.png" alt="Bully">
    <h1 align="center"> Bully Scholarship Edition API </h1>
    <p align="center" style="font-style:italic;"><i>So here I am, at probably the worst school in the country, whose alumni are nothing but arms dealers, serial killers, and corporate lawyers. — Jimmy Hopkins </i></p>
</p>


<p align="center">
  <img src="https://img.shields.io/badge/Java-21-E76F00?style=flat-square">
  <img src="https://img.shields.io/badge/Spring%20Boot-4-6DB33F?style=flat-square&logo=springboot&logoColor=white">
  <img src="https://img.shields.io/badge/PostgreSQL-4169E1?style=flat-square&logo=postgresql&logoColor=white">
  <img src="https://img.shields.io/badge/Docker-2496ED?style=flat-square&logo=docker&logoColor=white">
  <img src="https://img.shields.io/badge/Flyway-CC0200?style=flat-square&logo=flyway&logoColor=white">
</p>
<p align="center">
<a href="https://bully-api-mc0q.onrender.com/api/characters">Live API</a> · <a href="https://bully-api-mc0q.onrender.com/docs/fonts/index.html#"> Interactive documentation </a>
</p>
<br/>
<p align="center"> An unofficial, read-only REST API inspired by Rockstar Games' <b>Bully: Scholarship Edition</b>. Explore the characters and cliques of Bullworth Academy through a searchable character database.</p>

![Live API](./docs/assets/cap.png)
**[Live API](https://bully-api-mc0q.onrender.com/api/characters) · [Interactive documentation](https://bully-api-mc0q.onrender.com/docs/fonts/index.html#/)**

> The API is hosted on a free Render instance. The first request after a period of inactivity may take longer while the service starts.

## Features

- 158 cataloged characters, including 60 students.
- Character lookup by unique alias.
- Combinable filters by character type, faction and gender.
- Character portraits served as WebP resources.
- Support for character descriptions and related dialogues (content to be expanded in future releases).
- Interactive OpenAPI documentation with a custom Bullworth-inspired interface.
- Versioned database migrations and containerized deployment.

## API reference

Base URL: `https://bully-api-mc0q.onrender.com`

| Method | Endpoint | Description |
| --- | --- | --- |
| GET | `/api/characters` | List all characters; supports optional filters. |
| GET | `/api/characters/{alias}` | Retrieve a character by alias. |
| GET | `/api/characters/{alias}/dialogues` | Retrieve a character's dialogues. |
| GET | `/v3/api-docs` | Retrieve the OpenAPI specification. |

### Filtering

The character collection supports the following optional query parameters:

| Parameter | Example | Description |
| --- | --- | --- |
| `type` | `STUDENT` | Character classification. |
| `faction` | `NERDS` | Character faction or clique. |
| `gender` | `FEMALE` | Character gender. |

Parameters may be used independently or combined. Enum values are uppercase.

```bash
# List all students
curl 'https://bully-api-mc0q.onrender.com/api/characters?type=STUDENT'

# Filter by type, faction and gender
curl 'https://bully-api-mc0q.onrender.com/api/characters?type=STUDENT&faction=NERDS&gender=FEMALE'

# Retrieve Jimmy Hopkins
curl 'https://bully-api-mc0q.onrender.com/api/characters/jimmy'
```

### Example response

An illustrative response for a character lookup (field order may vary):

```json
{
  "id": 473,
  "alias": "jimmy",
  "name": "Jimmy ",
  "description": null,
  "imageUrl": "/images/NONCLIQUE/Jimmy.webp",
  "faction": "NON_CLIQUE",
  "gender": "MALE",
  "type": "STUDENT",
  "dialogues": []
}
```

Image paths are relative to the API base URL. Descriptions may be `null`, and dialogue lists may be empty while the catalog is being expanded.

## Architecture

The application follows a layered architecture, separating HTTP handling, business logic and persistence.

```mermaid
flowchart TD
    A[API clients / Swagger UI] --> B[REST Controller]
    B --> C[Service]
    C --> D[Repository / Spring Data JPA]
    D --> E[(PostgreSQL / Neon)]
    F[Flyway migrations] --> E
```

| Technology | Purpose |
| --- | --- |
| Java 21 / Spring Boot | REST API and application runtime |
| Spring Data JPA / Hibernate | Object-relational mapping and persistence |
| PostgreSQL | Relational database |
| Flyway | Database schema and seed-data versioning |
| Springdoc / Swagger UI | Interactive API documentation |
| Maven | Dependency management and builds |
| Docker | Reproducible application packaging |
| Render / Neon | API and database hosting |

The Docker image includes the application, migrations, character portraits and custom documentation. Database credentials are supplied at runtime through environment variables, not embedded in the source code or container image.

<details>
<summary>Running locally</summary>

### Prerequisites

- Docker Engine.
- A running PostgreSQL server and an empty database owned by your application database user, or an existing database already managed by the project's Flyway migrations.

```
git clone https://github.com/hangoes/bully-api/tree/main
```

Create a local `.env` file alongside the `Dockerfile`:

```dotenv
DB_URL=jdbc:postgresql://localhost:5432/bully_api_dev
DB_USER=your_database_user
DB_PASSWORD=your_database_password
```

Replace the example values with your local PostgreSQL connection details. Never commit this file.

Build and run the image:

```bash
docker build -t bully-api:1.0 .

docker run --rm \
  --name bully-api \
  --network host \
  --env-file .env \
  -e SERVER_ADDRESS=127.0.0.1 \
  -e PORT=8080 \
  bully-api:1.0
```

These commands use Linux host networking to connect to PostgreSQL running on the host. Adjust the networking configuration for other environments. Depending on your Docker installation, you may need `sudo`.

On first startup against an empty database, Flyway creates the schema and seeds the character catalog. Hibernate validates the resulting schema.

Local endpoints:

- API: `http://localhost:8080/api/characters`
- Documentation: `http://localhost:8080/docs/fonts/index.html`

</details>

## Roadmap

- [x] Character catalog and REST endpoints
- [x] Combined character filtering
- [x] Database migrations and initial dataset
- [x] Custom interactive API documentation
- [x] Docker packaging and public deployment
- [ ] Expand character descriptions
- [ ] Populate character dialogues
- [ ] Publish the companion Yearbook frontend

## Disclaimer

This is an independent, unofficial fan project for educational purposes. It is not affiliated with or endorsed by Rockstar Games or Take-Two Interactive. Bully and its related characters, artwork, logos and trademarks belong to their respective rights holders.

Made with love for the Bully community.
