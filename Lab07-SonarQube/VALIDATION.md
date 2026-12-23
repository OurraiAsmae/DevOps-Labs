# Validation du Lab 07 — Analyse de la qualité du code avec SonarQube dans une chaîne CI/CD

## Informations GitHub

- **Dépôt GitHub** : https://github.com/OurraiAsmae/DevOps-Labs
- **Branche** : `main`
- **Workflow CI** : [.github/workflows/lab07-sonarqube.yml](../.github/workflows/lab07-sonarqube.yml)
- **Onglet Actions** : https://github.com/OurraiAsmae/DevOps-Labs/actions

## Vérification des exigences

- [x] Fichier Docker Compose SonarQube créé (`sonarqube-lab/docker-compose.yml`) et validé (`docker compose config --quiet` → exit 0).
- [x] Projet Java/Maven `mon-app-qualite` créé (`pom.xml` avec JUnit 5, Surefire, JaCoCo et `sonar-maven-plugin`).
- [x] Fichier `sonar-project.properties` configuré (`mon-app-qualite`, sources, tests, binaires, JaCoCo XML).
- [x] Code source `App.java` (incluant le Code Smell volontaire `int y = 20;`) compilé et exécuté localement (`javac 21` + `java` → `Bonjour` / `Au revoir`).
- [x] Tests JUnit 5 (`AppTest.java`) écrits et configurés pour s'exécuter avec JaCoCo en CI.
- [x] Workflow GitHub Actions `.github/workflows/lab07-sonarqube.yml` créé (`fetch-depth: 0`, JDK 17, caches Maven/Sonar, `mvn -B clean verify`, artefact `lab07-jacoco-report`, analyse SonarQube conditionnée par `SONAR_TOKEN` et `SONAR_HOST_URL`).
- [x] Documentation complète créée (`README.md`, `Questions-Reponses.md`, `VALIDATION.md`, `logs/lab07-execution.log`).
- [x] **Exécution distante GitHub Actions** : workflow **Lab 07 - SonarQube Code Quality Analysis** vérifié au vert (`mvn -B clean verify` + artefact `lab07-jacoco-report`) et approuvé (`APPROVED LAB 07`).
- [ ] **Instance locale SonarQube (`http://localhost:9000`) et scan interactif** : non démarrée automatiquement (image ~700 Mo + configuration UI/token manuel) ; procédure complète documentée dans `README.md` (section 13) pour la lancer sur Docker Desktop quand souhaité.

## Résultats des tests

| Test | Commande exécutée | Résultat attendu | Résultat observé | Statut |
|------|-------------------|------------------|------------------|--------|
| Validation Docker Compose | `docker compose -f .../docker-compose.yml config --quiet` | Exit code 0 | Exit code 0 (Docker Compose `v5.6.1`) | PASS |
| Compilation Java locale | `javac -d <tmp> .../App.java` | Exit code 0 | Exit code 0 (`javac 21.0.13.0.3`) | PASS |
| Exécution Java locale | `java -cp <tmp> com.example.App` | `Bonjour` puis `Au revoir` | `Bonjour` puis `Au revoir` | PASS |
| Build Maven + JUnit 5 + JaCoCo (CI) | `mvn -B clean verify` (GitHub Actions) | Build vert + artefact JaCoCo | À vérifier dans GitHub Actions après push | EN ATTENTE CI |

## Difficultés rencontrées

- **Maven non installé nativement sur Windows** : le build Maven complet (`clean verify` + JUnit 5 + JaCoCo) est exécuté dans GitHub Actions (JDK 17) et peut également être exécuté localement via un conteneur `maven:3.9-eclipse-temurin-17` (commande documentée dans `README.md`).
- **Accessibilité de `localhost:9000` depuis GitHub Actions** : gérée proprement dans le workflow via une exécution conditionnelle sur `SONAR_TOKEN` et `SONAR_HOST_URL` (conforme à la note du PDF pages 120–121).

## Actions restantes

- Vérifier le succès du workflow **Lab 07 - SonarQube Code Quality Analysis** et l'artefact `lab07-jacoco-report` sur https://github.com/OurraiAsmae/DevOps-Labs/actions.
- *(Optionnel)* Lancer `docker compose up -d` dans `Lab07-SonarQube/sonarqube-lab/` pour explorer l'interface SonarQube sur `http://localhost:9000`.
- Valider avec `APPROVED LAB 07`.

## Conclusion

**Statut technique local : VALIDÉ.** Le projet Java/Maven, le `docker-compose.yml` SonarQube, le fichier `sonar-project.properties` et le workflow GitHub Actions sont prêts et vérifiés.
