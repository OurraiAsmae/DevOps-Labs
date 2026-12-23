# Lab 10 — Docker Compose : Déploiement d’une application multi-conteneurs

## 1. Objectifs

- Comprendre les avantages de **Docker Compose** par rapport à des appels `docker run` manuels.
- Orchestrer une architecture 3-tiers (**Web Node.js**, **API Python Flask**, **Base PostgreSQL 15**) via un fichier `docker-compose.yml`.
- Configurer un réseau bridge interne (`appnet`), la résolution DNS entre services (`db`, `api`), les variables d'environnement et les dépendances (`depends_on` + `healthcheck`).
- Prouver la persistance des données PostgreSQL via un volume nommé (`pgdata`) à travers un cycle `down` / `up`.

## 2. Contexte et problématique

Dès qu'une application repose sur plusieurs services interconnectés, gérer manuellement les réseaux, volumes, ports et variables d'environnement avec `docker run` devient fragile et non reproductible. Docker Compose centralise toute la topologie dans un fichier YAML déclaratif versionnable dans Git.

## 3. Prérequis & Outils

- Docker Engine `29.9.2` & Docker Compose `v5.6.1`.
- Images : `node:18-alpine`, `python:3.11-slim`, `postgres:15-alpine`.

## 4. Architecture multi-conteneurs

```mermaid
flowchart LR
    HOST["Hôte (localhost)"] -->|":8080 -> :80"| WEB["Service web<br/>Node.js / Express"]
    HOST -->|":5000 -> :5000"| API["Service api<br/>Python / Flask"]
    WEB -.->|"DNS: http://api:5000<br/>(réseau appnet)"| API
    API -->|"DNS: db:5432<br/>(réseau appnet)"| DB["Service db<br/>PostgreSQL 15 Alpine"]
    DB --- VOL[("Volume nommé<br/>pgdata")]
```

## 5. Implémentation

- [docker-compose-lab/web/](docker-compose-lab/web/) : `Dockerfile`, `package.json`, `server.js` (Express sur port 80).
- [docker-compose-lab/api/](docker-compose-lab/api/) : `Dockerfile`, `requirements.txt` (`flask==2.3.0`, `Werkzeug==2.3.8`, `psycopg2-binary==2.9.9`), `app.py` (`/`, `/hello`, `/data` interrogeant `SELECT version()` sur PostgreSQL).
- [docker-compose-lab/docker-compose.yml](docker-compose-lab/docker-compose.yml) : réseau `appnet`, volume `pgdata`, `healthcheck` `pg_isready` sur `db` et `depends_on: condition: service_healthy` sur `api`.

## 6. Résultats attendus vs observés

| Test | Résultat attendu | Résultat observé |
|------|------------------|------------------|
| `docker compose config --quiet` | Exit code 0 | Exit code `0` |
| `GET http://localhost:8080/` | `Hello from the Web container!` | `Hello from the Web container!` |
| `GET http://localhost:5000/` & `/hello` | JSON messages API | `Hello from the API container!` / `Hello from updated API!` |
| `GET http://localhost:5000/data` | Version PostgreSQL depuis `db` | `PostgreSQL 15.20 on x86_64-pc-linux-musl...` |
| Persistance `pgdata` après `down` + `up` | Ligne `(1, 'Docker')` conservée | `1 | Docker (1 row)` |

## 7. Problèmes rencontrés et adaptations

- **`depends_on` sans `healthcheck` (PDF p. 161)** : sans `healthcheck`, `api` peut démarrer avant que PostgreSQL accepte les connexions. L'ajout de `healthcheck: pg_isready` et `condition: service_healthy` garantit un démarrage fiable.
- **Scaling `--scale web=3` avec port hôte fixe `"8080:80"` (PDF p. 169)** : sur un même hôte, mapper un port fixe unique `"8080:80"` sur 3 réplicas provoque un conflit de port. Pour scaler réellement un service exposé, on utilise une plage de ports (`"8080-8082:80"`) ou un reverse proxy (Nginx/Traefik) en façade.
- **Clé `version: '3.9'` obsolète** : omise pour Docker Compose v2/v5.

## 8. Reproduction

```powershell
Set-Location Lab10-Docker-Compose/docker-compose-lab
docker compose up -d --build
Invoke-WebRequest -UseBasicParsing http://localhost:8080/
Invoke-WebRequest -UseBasicParsing http://localhost:5000/data
docker compose down --volumes --rmi local
```

## 9. Documentation complémentaire

- [Questions-Reponses.md](Questions-Reponses.md) | [VALIDATION.md](VALIDATION.md) | [logs/lab10-execution.log](logs/lab10-execution.log)
