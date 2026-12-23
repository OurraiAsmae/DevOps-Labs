# Validation du Lab 11 — Containerisation Spring Boot avec Docker

## Informations GitHub
- **Dépôt** : https://github.com/OurraiAsmae/DevOps-Labs | **Branche** : `main` | **Dossier** : `Lab11-Docker-SpringBoot/`

## Vérification des exigences
- [x] Projet Spring Boot 3.2.5 / Java 17 créé (`DemoApplication.java`, `HelloController.java`, `pom.xml`, `application.properties`).
- [x] Endpoints `/hello` et `/greet` (`@Value("${GREETING:Bonjour}")`) implémentés.
- [x] Dockerfile multi-stage (`maven:3.9-eclipse-temurin-17` → `eclipse-temurin:17-jre-alpine`) et `.dockerignore` créés.
- [x] Image construite réellement (`docker build -t lab11-spring-boot-demo:2.0 .`, `88.4MB` content).
- [x] Tests HTTP validés (`/hello`, `/greet` défaut, `/greet` avec `-e GREETING=Salut`) et `docker logs` inspectés.
- [x] Nettoyage effectué et documentation complète créée.

## Résultats des tests

| Test | Résultat attendu | Résultat observé | Statut |
|------|------------------|------------------|--------|
| Build multi-stage | `BUILD SUCCESS` + image JRE Alpine | `BUILD SUCCESS`, `88.4MB` content | PASS |
| `GET /hello` | `Bonjour depuis Spring Boot!` | Exact | PASS |
| `GET /greet` (défaut) | `Bonjour depuis Spring Boot!` | Exact | PASS |
| `GET /greet` (`-e GREETING=Salut`) | `Salut depuis Spring Boot!` | Exact | PASS |

## Conclusion
**Statut technique final : VALIDÉ.**
