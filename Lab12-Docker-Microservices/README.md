# Lab 12 — Containerisation d'une Architecture Microservices avec Docker

## 1. Objectifs

- Concevoir et containeriser 3 microservices Spring Boot indépendants (`user-service`, `product-service`, `order-service`).
- Mettre en place la communication inter-services HTTP/REST (`RestTemplate`) via un **réseau Docker dédié** (`microservices-net`) et la résolution DNS interne.
- Injecter dynamiquement les URLs des services en amont via des variables d'environnement (`USER_SERVICE_URL`, `PRODUCT_SERVICE_URL`).
- Orchestrer l'ensemble avec Docker Compose et vérifier l'**isolation de panne**.

## 2. Architecture Microservices

```mermaid
flowchart LR
    CLI["Client REST"] -->|":8081"| US["user-service<br/>Spring Boot :8081"]
    CLI -->|":8082"| PS["product-service<br/>Spring Boot :8082"]
    CLI -->|":8083"| OS["order-service<br/>Spring Boot :8083"]
    OS -->|"DNS: http://user-service-container:8081"| US
    OS -->|"DNS: http://product-service-container:8082"| PS
```

## 3. Implémentation

- [microservices-lab/user-service/](microservices-lab/user-service/) : API `/api/users` (port `8081`), Dockerfile multi-stage + cache BuildKit `/root/.m2`.
- [microservices-lab/product-service/](microservices-lab/product-service/) : API `/api/products` (port `8082`).
- [microservices-lab/order-service/](microservices-lab/order-service/) : API `/api/orders` (port `8083`) validant l'utilisateur et le produit via `RestTemplate`.
- [microservices-lab/docker-compose.yml](microservices-lab/docker-compose.yml) : réseau bridge `microservices-net`, variables d'environnement et `depends_on`.

## 4. Résultats attendus vs observés

| Test | Résultat attendu | Résultat observé |
|------|------------------|------------------|
| `POST /api/users` (`:8081`) | Création utilisateur `id: 1` | `{"id":1,"name":"Jean Dupont","email":"jean@example.com"}` |
| `POST /api/products` (`:8082`) | Création produit `id: 1` | `{"id":1,"name":"Ordinateur Portable","price":1200.0}` |
| `POST /api/orders` (`:8083`) | Validation inter-services + commande `id: 1` | `{"id":1,"userId":1,"productId":1,"createdAt":"..."}` |
| Panne `product-service` | `user-service` reste UP, `order-service` rejette la commande | `GET /api/users` HTTP 200, `POST /api/orders` HTTP 400 |

## 5. Adaptations documentées par rapport au PDF

- **`openjdk:17-jdk-slim` dépréciée (PDF p. 196)** : remplacée par un build multi-stage `maven:3.9-eclipse-temurin-17` (avec `--mount=type=cache,target=/root/.m2`) → `eclipse-temurin:17-jre-alpine`.
- **`OrderController.createOrder`** : ajout de `order.setCreatedAt(LocalDateTime.now())` et `ResponseStatusException` HTTP `400`/`404` pour des codes HTTP REST propres.

## 6. Reproduction

```powershell
Set-Location Lab12-Docker-Microservices/microservices-lab
docker compose up -d --build
# Tester user (8081), product (8082), order (8083), puis nettoyer :
docker compose down --rmi local
```

## 7. Documentation complémentaire

- [Questions-Reponses.md](Questions-Reponses.md) | [VALIDATION.md](VALIDATION.md) | [logs/lab12-execution.log](logs/lab12-execution.log)
