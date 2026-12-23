# Validation du Lab 10 — Docker Compose

## Informations GitHub
- **Dépôt** : https://github.com/OurraiAsmae/DevOps-Labs | **Branche** : `main` | **Dossier** : `Lab10-Docker-Compose/`

## Vérification des exigences
- [x] Services `web` (Node.js Express), `api` (Python Flask + `psycopg2`), `db` (`postgres:15-alpine`) créés.
- [x] Fichier `docker-compose.yml` avec réseau `appnet`, volume `pgdata`, `healthcheck` et `depends_on` validé (`docker compose config --quiet`).
- [x] Build et démarrage complet (`docker compose up -d --build`) réussis.
- [x] Tests HTTP validés : `web` (`8080`), `api` (`/`, `/hello`, `/data` retournant la version PostgreSQL 15.20).
- [x] Persistance PostgreSQL prouvée après `docker compose down` + `docker compose up -d` (`SELECT * FROM test` → `1 | Docker`).
- [x] Nettoyage complet (`docker compose down --volumes --rmi local`).
- [x] Documentation complète créée (`README.md`, `Questions-Reponses.md`, `VALIDATION.md`, `logs/lab10-execution.log`).

## Résultats des tests

| Test | Résultat attendu | Résultat observé | Statut |
|------|------------------|------------------|--------|
| `docker compose config` | Exit 0 | Exit 0 | PASS |
| `GET http://localhost:8080/` | `Hello from the Web container!` | Exact | PASS |
| `GET http://localhost:5000/hello` | `Hello from updated API!` | Exact | PASS |
| `GET http://localhost:5000/data` | JSON `postgres_version` | `PostgreSQL 15.20 ...` | PASS |
| Persistance `pgdata` (`down`/`up`) | `1 \| Docker` conservé | `1 \| Docker (1 row)` | PASS |

## Conclusion
**Statut technique final : VALIDÉ.**
