<p align="center">
  <img src="docs/logo.svg" alt="" width="112">
</p>

<h1 align="center">Phone Book API</h1>

<p align="center">
  <a href="https://github.com/celikgumusdag/phone-book-api/blob/master/pom.xml"><img src="docs/badges/version.svg" alt="Version"></a>
  <a href="https://github.com/celikgumusdag/phone-book-api/blob/master/VERSIONS.md"><img src="docs/badges/version-notes.svg" alt="Version notes"></a>
</p>

<p align="center">
  A small, production-minded REST API for a phone book.<br>
  Contacts with phone numbers, email addresses and birthdays, with search and paging.
</p>

<p align="center">
  <a href="https://codespaces.new/celikgumusdag/phone-book-api"><img src="docs/open.svg" alt="Open it" width="180"></a>
</p>

<p align="center">
  <br>
  <a href="https://github.com/celikgumusdag/phone-book-api/actions/workflows/test.yml"><img src="https://raw.githubusercontent.com/celikgumusdag/phone-book-api/badges/ci.svg" alt="CI status"></a>
  <a href="https://github.com/celikgumusdag/phone-book-api/actions/workflows/deploy.yml"><img src="https://raw.githubusercontent.com/celikgumusdag/phone-book-api/badges/deploy.svg" alt="Deploy status"></a>
  <br>
</p>

<p align="center">
  <a href="https://openjdk.org"><img src="docs/badges/java.svg" alt="Java version"></a>
  <a href="https://spring.io/projects/spring-boot"><img src="docs/badges/spring-boot.svg" alt="Spring Boot version"></a>
  <a href="https://www.postgresql.org"><img src="docs/badges/postgresql.svg" alt="PostgreSQL version"></a>
  <a href="Dockerfile"><img src="docs/badges/docker.svg" alt="Docker"></a>
  <a href="k8s"><img src="docs/badges/kubernetes.svg" alt="Kubernetes"></a>
</p>

## Screenshots

<p align="center">
  <img src="docs/api.png" alt="The API documentation in Swagger UI" width="820">
</p>

<p align="center">
  <img src="docs/search.png" alt="A list of contacts returned by the API" width="820">
</p>

## The API

**Open it** starts the project in GitHub Codespaces and opens the interactive documentation. It needs a GitHub account.

| Method | Path | What it does |
| :--- | :--- | :--- |
| `GET` | `/api/v1/contacts?q=&page=0&size=20` | List contacts, or search by name, phone number or email |
| `GET` | `/api/v1/contacts/{id}` | Get one contact |
| `POST` | `/api/v1/contacts` | Add a contact |
| `PUT` | `/api/v1/contacts/{id}` | Replace a contact |
| `DELETE` | `/api/v1/contacts/{id}` | Delete a contact |

```bash
curl -X POST http://localhost:8080/api/v1/contacts \
  -H 'Content-Type: application/json' \
  -d '{"firstName":"Ada","lastName":"Lovelace","phoneNumbers":["+31 6 0000 0003"]}'
```

- Phone numbers are international (`+31...`) and stored without spaces or dashes.
- Errors are [problem details](https://www.rfc-editor.org/rfc/rfc9457), with a message for each invalid field.
- Health checks are at `/actuator/health`, the OpenAPI document at `/v3/api-docs`.

> There is no sign-in. Do not put it on the internet with real contacts in it.

## Local development

See [REQUIREMENTS.md](REQUIREMENTS.md) for everything you need.

```bash
git clone https://github.com/celikgumusdag/phone-book-api.git
cd phone-book-api
git config core.hooksPath .githooks
mvn spring-boot:run
```

Then open <http://localhost:8080>. This uses an in-memory database with two example contacts.

| Command | What it does |
| :--- | :--- |
| `mvn spring-boot:run` | Runs the API with an in-memory database |
| `mvn verify` | Unit, API and architecture tests, and builds the jar |
| `docker compose up --build` | Runs the API with PostgreSQL |
| `kubectl apply -k k8s` | Deploys to Kubernetes (create the secret below first) |

```bash
kubectl create secret generic phone-book-db \
  --from-literal=DB_URL=jdbc:postgresql://<host>:5432/phonebook \
  --from-literal=DB_USERNAME=<user> \
  --from-literal=DB_PASSWORD=<password>
```

## Architecture

Code is grouped by feature. Inside a feature, the web layer and the database both depend on the domain, and the domain depends on neither. An ArchUnit test keeps it that way.

```mermaid
flowchart LR
  client(("Client")) --> api["api<br>REST, validation"]
  api --> domain["domain<br>Contact, ContactService,<br>ContactRepository"]
  persistence["persistence<br>JPA adapter"] -- implements --> domain
  persistence --> db[("H2 / PostgreSQL<br>Flyway")]
```

### Project structure

```text
src/main/java/io/github/celikgumusdag/phonebook/
├── contact/
│   ├── api/          # Controller and request model
│   ├── domain/       # Contact, service, repository interface
│   └── persistence/  # JPA entity and repository
├── web/              # Error handling, home page
└── config/           # OpenAPI, example data
src/main/resources/db/migration/  # Database schema
k8s/                              # Kubernetes manifests
scripts/                          # Version and badges
```

## Support

<p align="center">Finding it useful? You can support its development.</p>

<p align="center">
  <a href="https://github.com/sponsors/celikgumusdag"><img src="docs/sponsor.svg" alt="Sponsor me" width="180"></a>
</p>
