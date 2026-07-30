# Pokemon Battle API

A turn-based Pokemon battle system where players build teams, choose moves, and battle against AI-controlled bots. Data is sourced from the [PokeAPI](https://pokeapi.co/) — no manual Pokemon data entry required.

---

## Stack

| Layer       | Technology                          |
|-------------|-------------------------------------|
| API         | Java 21 + Spring Boot 4             |
| Database    | PostgreSQL 16                       |
| Auth        | JWT (jjwt 0.12.6)                   |
| External API| [PokeAPI v2](https://pokeapi.co/)   |
| Docs        | SpringDoc OpenAPI 3 (Swagger UI)    |
| Container   | Docker + Docker Compose             |

---

## Current Features (MVP)

- **Authentication** — register and login with JWT-based auth
- **Pokemon data** — fetch Pokemon details (stats, types, sprites, moves) via PokeAPI
- **Database schema** — users, teams (up to 6 Pokemon), moves per slot (up to 4)
- **Generation 1** — 151 Pokemon seeded and available for team building

---

## Planned Roadmap

### MVP — Player vs Bot

| Phase | Feature             | Description                                                                   |
|-------|---------------------|-------------------------------------------------------------------------------|
| 1     | Team Management     | Create/edit teams with up to 6 Gen 1 Pokemon, assign 1–4 moves per slot      |
| 2     | Bot Battles         | Start a battle against an AI bot; each turn the player picks a move           |
| 3     | Damage Calculation  | Use real base stats (attack, defense, sp. atk, sp. def, speed) from PokeAPI  |
| 4     | Frontend            | Web interface to play matches against bots                                    |

### Future — Player vs Player

| Phase | Feature                | Description                                                        |
|-------|------------------------|--------------------------------------------------------------------|
| 5     | PvP Battles            | Challenge other registered users to a turn-based battle            |
| 6     | Ranking / Leaderboard  | Win/loss record, ELO-style ranking                                 |
| 7     | Real-time Battles      | WebSocket support for live turn-by-turn PvP                        |
| 8     | More Generations       | Expand beyond Gen 1                                                |

---

## Getting Started

### Prerequisites

- Docker & Docker Compose
- Java 21
- Maven

### Setup

**1. Clone the repository**

```bash
git clone https://github.com/DanL0pes/pokemon-battle.git
cd pokemon-battle
```

**2. Configure environment variables**

```bash
cd pokemon-battle-api
cp .env.example .env
```

Edit `.env` with your values:

```env
DB_USER=your_db_user
DB_PASSWD=your_db_password
DB_PORT=5432
DB_URL=localhost:5432/pokeDB

JWT_SECRET=your_jwt_secret_key
JWT_EXPIRATION_TIME=86400000
```

**3. Start the database**

```bash
docker compose up -d
```

This starts PostgreSQL, runs `database/script.sql` (creates schema + seeds Gen 1 Pokemon), and persists data in a named volume.

**4. Run the API**

```bash
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`.

---

## API Endpoints

### Auth

| Method | Path             | Description              | Auth required |
|--------|------------------|--------------------------|---------------|
| POST   | `/auth/register` | Create a new user        | No            |
| POST   | `/auth/login`    | Login and receive a JWT  | No            |

### Pokemon

| Method | Path            | Description                          | Auth required |
|--------|-----------------|--------------------------------------|---------------|
| GET    | `/pokemon/{id}` | Get Pokemon details from PokeAPI     | Yes           |

### API Docs

Swagger UI is available at: `http://localhost:8080/swagger-ui.html`

---

## Project Structure

```
pokemon-battle/
└── pokemon-battle-api/
    ├── database/
    │   └── script.sql          # Schema + Gen 1 seed data
    ├── src/main/java/.../
    │   ├── client/             # PokeAPI HTTP client
    │   ├── config/             # Security configuration
    │   ├── controller/         # REST controllers
    │   ├── dto/                # Request/response DTOs
    │   ├── entity/             # JPA entities
    │   ├── exception/          # Custom exceptions + global handler
    │   ├── filter/             # JWT auth filter
    │   ├── mapper/             # Entity <-> DTO mappers
    │   ├── repository/         # Spring Data JPA repositories
    │   └── service/            # Business logic
    ├── docker-compose.yml
    └── .env.example
```

---

## Database Schema

```
users           → id, name, email, password
pokemon         → pokeapi_id (FK to PokeAPI)
team            → id, name, user_id (FK users)
team_pokemon    → team_id, pokeapi_id, slot (1–6)
team_pokemon_move → team_id, slot, move_pokeapi_id, move_slot (1–4)
```

---

## Documentation

| Document | Description |
|----------|-------------|
| [Battle System](docs/battle-system.md) | Damage formula, turn order, type effectiveness, critical hits, and bot AI |
| [Decisions](docs/decisions.md) | Log of key architecture and design decisions with context and rationale |
| [Contributing](CONTRIBUTING.md) | Branching strategy, commit conventions, and PR workflow |

---

## License

This project is open source. Pokemon data is provided by [PokeAPI](https://pokeapi.co/) under their [fair use policy](https://pokeapi.co/about).
