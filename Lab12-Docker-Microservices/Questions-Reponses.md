# Lab 12 — Containerisation d'une Architecture Microservices avec Docker

> **Note de transparence :** La section du Lab 12 (pages 184–204) ne contient pas de questions numérotées `Q1..Qn`. Ci-dessous figure la question présente dans le texte du PDF suivie des notions clés pour l'oral.

---

## Question présente dans le texte du PDF

### 1. Pourquoi cette architecture (microservices) ? *(p. 186)*
En découpant l'application en services indépendants (`user-service`, `product-service`, `order-service`), chaque équipe peut développer, déployer et scaler son service séparément, et les **pannes sont isolées** : lorsque `product-service` a été arrêté dans notre test, `user-service` a continué à répondre normalement.

---

## Notions clés pour l'oral

- **Pourquoi ne pas utiliser `localhost` entre conteneurs ?** Dans un conteneur, `localhost` désigne le conteneur lui-même, pas la machine hôte ni un autre conteneur. Sur un réseau Docker dédié (`microservices-net`), le **DNS interne** résout directement le nom de service/conteneur (`http://user-service-container:8081`).
- **Diagnostic d'une `UnknownHostException`** : vérifier que tous les conteneurs appartiennent au même réseau avec `docker network inspect microservices-net` et vérifier les variables injectées via `docker exec order-service-container env`.
- **Externalisation de la configuration** : ne jamais coder en dur les URLs dans le code Java ; toujours les injecter par variables d'environnement (`@Value("${USER_SERVICE_URL}")`).
