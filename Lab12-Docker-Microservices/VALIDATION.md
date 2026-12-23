# Validation du Lab 12 — Microservices avec Docker

## Informations GitHub
- **Dépôt** : https://github.com/OurraiAsmae/DevOps-Labs | **Branche** : `main` | **Dossier** : `Lab12-Docker-Microservices/`

## Vérification des exigences
- [x] `user-service` (port 8081), `product-service` (port 8082), `order-service` (port 8083) créés avec Spring Boot 3.2.5 / Java 17.
- [x] Dockerfiles multi-stage + `docker-compose.yml` avec réseau dédié `microservices-net` créés.
- [x] Build et lancement réel des 3 conteneurs validés (`docker compose up -d --build`).
- [x] Variables `USER_SERVICE_URL` et `PRODUCT_SERVICE_URL` vérifiées via `docker exec`.
- [x] Communication REST inter-services validée (création user → product → order).
- [x] Isolation de panne testée (arrêt `product-service`, `user-service` toujours actif, `order-service` retourne 400).
- [x] Nettoyage complet (`docker compose down --rmi local`) et documentation rédigée.

## Résultats des tests

| Test | Résultat attendu | Résultat observé | Statut |
|------|------------------|------------------|--------|
| `POST /api/users` | User `id=1` créé | `{"id":1,"name":"Jean Dupont",...}` | PASS |
| `POST /api/products` | Product `id=1` créé | `{"id":1,"name":"Ordinateur Portable",...}` | PASS |
| `POST /api/orders` | Order `id=1` validé via DNS interne | `{"id":1,"userId":1,"productId":1,...}` | PASS |
| Isolation de panne | `user-service` UP, `order-service` 400 | HTTP 200 (`users`) / HTTP 400 (`orders`) | PASS |

## Conclusion
**Statut technique final : VALIDÉ.**
