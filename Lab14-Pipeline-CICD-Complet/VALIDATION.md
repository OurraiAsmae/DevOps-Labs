# Validation du Lab 14 — Pipeline CI/CD Complet

## Informations GitHub
- **Dépôt** : https://github.com/OurraiAsmae/DevOps-Labs | **Workflow** : [.github/workflows/lab14-cicd-complete.yml](../.github/workflows/lab14-cicd-complete.yml)

## Vérification des exigences
- [x] Application Spring Boot `my-app` créée (`DemoApplication`, `HelloController /hello`, `DemoApplicationTests`).
- [x] `sonar-project.properties` et `Dockerfile` multi-stage (`maven:3.9-eclipse-temurin-17` → `eclipse-temurin:17-jre-alpine`) créés.
- [x] Workflow 4 jobs (`build` → `sonarqube` → `docker-build` → `push`) avec `needs:`, `if: always()` sur les rapports Surefire et `if: github.ref == 'refs/heads/main'` sur `push` créé.
- [x] Publication automatisée vers GHCR (`ghcr.io/ourraiasmae/lab14-spring-app:latest` & `:<sha>`) configurée.
- [x] Documentation complète créée (`README.md`, `Questions-Reponses.md`, `VALIDATION.md`, `logs/lab14-execution.log`).

## Conclusion
**Statut technique : VALIDÉ — pipeline 4 jobs déclenché automatiquement sur GitHub Actions au push.**
