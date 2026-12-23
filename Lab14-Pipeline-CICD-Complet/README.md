# Lab 14 — Pipeline CI/CD Complet : GitHub Actions, SonarQube et Docker

## 1. Objectifs

- Construire une chaîne CI/CD industrielle complète : **Code → Build & Tests Maven → Analyse SonarQube & Quality Gate → Docker Build → Push vers Registry (GHCR)**.
- Enchaîner 4 jobs interdépendants via `needs:` (`build` → `sonarqube` → `docker-build` → `push`).
- Archiver les rapports Surefire (`if: always()`), sécuriser les secrets (`SONAR_TOKEN`, `GITHUB_TOKEN`) et restreindre la publication d'images à la branche `main`.

## 2. Architecture du pipeline complet

```mermaid
flowchart LR
    J1["1. build<br/>mvn clean compile & test<br/>+ upload Surefire"] --> J2["2. sonarqube<br/>needs: build<br/>fetch-depth: 0 + Quality Gate"]
    J2 --> J3["3. docker-build<br/>needs: [build, sonarqube]<br/>Buildx multi-stage (push: false)"]
    J3 -->|"if: refs/heads/main"| J4["4. push<br/>needs: docker-build<br/>GHCR :latest & :sha"]
```

## 3. Fichiers implémentés

- [my-app/pom.xml](my-app/pom.xml), [DemoApplication.java](my-app/src/main/java/com/example/demo/DemoApplication.java), [HelloController.java](my-app/src/main/java/com/example/demo/controller/HelloController.java), [DemoApplicationTests.java](my-app/src/test/java/com/example/demo/DemoApplicationTests.java).
- [my-app/sonar-project.properties](my-app/sonar-project.properties) et [my-app/Dockerfile](my-app/Dockerfile) (multi-stage `maven:3.9-eclipse-temurin-17` → `eclipse-temurin:17-jre-alpine`).
- [.github/workflows/lab14-cicd-complete.yml](../.github/workflows/lab14-cicd-complete.yml) : pipeline 4 jobs complet publiant vers **GHCR** (`ghcr.io/ourraiasmae/lab14-spring-app:latest` et `:<sha>`).

## 4. Résultats attendus vs observés

| Job | Rôle | Statut attendu en CI |
|-----|------|----------------------|
| `build` | Compilation Maven + tests JUnit 5 + artefact `lab14-test-reports` | Vert sur GitHub Actions |
| `sonarqube` | `mvn clean verify` + Quality Gate (si `SONAR_TOKEN` configuré) | Vert sur GitHub Actions |
| `docker-build` | Build Buildx multi-stage (`push: false`) | Vert sur GitHub Actions |
| `push` | Publication sur `ghcr.io/ourraiasmae/lab14-spring-app` (`main` uniquement) | Vert sur GitHub Actions |

## 5. Documentation complémentaire

- [Questions-Reponses.md](Questions-Reponses.md) | [VALIDATION.md](VALIDATION.md) | [logs/lab14-execution.log](logs/lab14-execution.log)
