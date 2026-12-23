# Lab 07 — Analyse de la qualité du code avec SonarQube dans une chaîne CI/CD

## 1. Objectifs

- Comprendre le rôle de l'**analyse statique** du code dans une chaîne CI/CD (DevSecOps).
- Déployer une instance locale **SonarQube Community** avec **Docker Compose**.
- Préparer un projet Java/Maven (`mon-app-qualite`) avec `sonar-project.properties`, tests **JUnit 5** et couverture **JaCoCo**.
- Interpréter les **4 piliers de qualité** (Bugs, Vulnérabilités, Code Smells, Security Hotspots) et le concept de **Quality Gate** (*Sonar way*).
- Intégrer l'analyse SonarQube dans **GitHub Actions** en sécurisant le token (`SONAR_TOKEN`).

## 2. Contexte et problématique

Les tests unitaires vérifient le comportement fonctionnel, mais ne détectent ni les failles de sécurité, ni la dette technique, ni les mauvaises pratiques (variables inutilisées, duplications, divisions par zéro potentielles). **SonarQube** complète la CI en analysant statiquement le code source et les classes compilées, et peut bloquer une Pull Request si le **Quality Gate** n'est pas respecté.

## 3. Prérequis

- **Java 17+** (`javac 21.0.13.0.3` en local ; JDK 17 Temurin en CI GitHub Actions).
- **Docker** (`29.9.2`) et **Docker Compose** (`v5.6.1`), avec au moins 4 Go de RAM disponibles (16 Go disponibles sur la machine).
- Compte GitHub actif (`OurraiAsmae/DevOps-Labs`).

## 4. Outils et technologies utilisés

| Outil / Technologie | Version | Rôle |
|---------------------|---------|------|
| SonarQube Community | `sonarqube:community` (Docker) | Serveur d'analyse statique et Quality Gates |
| Maven + JUnit 5 + JaCoCo | JUnit `5.10.2` / JaCoCo `0.8.12` | Build Java, tests unitaires et rapport de couverture XML |
| `sonar-maven-plugin` | `4.0.0.4121` | Envoi des métriques et de la couverture à SonarQube |
| GitHub Actions | `ubuntu-latest` + JDK `17` | Exécution CI (`mvn -B clean verify` + analyse SonarQube conditionnelle) |

## 5. Architecture de la chaîne qualité CI/CD

```mermaid
flowchart LR
    DEV["Code Java / Maven<br/>(App.java + AppTest.java)"] --> CI["GitHub Actions (JDK 17)<br/>mvn clean verify"]
    CI --> JACOCO["Rapport JaCoCo XML<br/>(artefact lab07-jacoco-report)"]
    CI -->|"SONAR_TOKEN + SONAR_HOST_URL"| SQ["Serveur SonarQube<br/>(Analyse statique)"]
    SQ --> QG["Quality Gate (Sonar way)<br/>Bugs / Vulnérabilités / Smells / Coverage"]
```

## 6. Installation et configuration

- **Déploiement local SonarQube** : [sonarqube-lab/docker-compose.yml](sonarqube-lab/docker-compose.yml) (port `9000:9000`, `SONAR_ES_BOOTSTRAP_CHECKS_DISABLE: "true"`, volumes persistants `sonarqube_data`, `sonarqube_logs`, `sonarqube_extensions`).
- **Projet Java/Maven** : [mon-app-qualite/](mon-app-qualite/) :
  - [pom.xml](mon-app-qualite/pom.xml) : Java 17, JUnit 5, Surefire, JaCoCo et `sonar-maven-plugin`.
  - [sonar-project.properties](mon-app-qualite/sonar-project.properties) : clé `mon-app-qualite`, sources, tests, binaires `target/classes` et rapport JaCoCo.
  - [App.java](mon-app-qualite/src/main/java/com/example/App.java) : contient volontairement la variable inutilisée `int y = 20;` (Code Smell détecté par SonarQube).
  - [AppTest.java](mon-app-qualite/src/test/java/com/example/AppTest.java) : tests JUnit 5 couvrant `App`.
- **Workflow CI** : [.github/workflows/lab07-sonarqube.yml](../.github/workflows/lab07-sonarqube.yml).

## 7. Implémentation étape par étape

1. **Docker Compose SonarQube** : création et validation syntaxique (`docker compose config --quiet` → exit code `0`).
2. **Application Java/Maven** : création de `pom.xml`, `sonar-project.properties`, `App.java` et `AppTest.java`.
3. **Validation locale Java** : compilation avec `javac 21.0.13.0.3` et exécution `java com.example.App` (`Bonjour` / `Au revoir`).
4. **Pipeline GitHub Actions** : configuration de `.github/workflows/lab07-sonarqube.yml` avec `fetch-depth: 0`, JDK 17, caches Maven et `~/.sonar/cache`, `mvn -B clean verify`, upload de l'artefact `lab07-jacoco-report` et étape `mvn sonar:sonar` conditionnée par la présence de `SONAR_TOKEN` (Secret) et `SONAR_HOST_URL` (Variable).

## 8. Commandes clés utilisées et explications

| Commande | Rôle |
|----------|------|
| `docker compose up -d` | Lance SonarQube en arrière-plan sur `http://localhost:9000` (identifiants initiaux `admin` / `admin`). |
| `docker logs -f sonarqube` | Suit le démarrage jusqu'au message `SonarQube is up`. |
| `mvn -B clean verify` | Compile le projet Java, exécute les tests JUnit 5 et génère le rapport de couverture JaCoCo. |
| `sonar-scanner -Dsonar.host.url=... -Dsonar.token=...` | Lance l'analyse locale (ou via `docker run --rm -v ... sonarsource/sonar-scanner-cli`). |
| `fetch-depth: 0` (GitHub Actions) | Récupère tout l'historique Git pour permettre à SonarQube d'analyser correctement le *New Code* et le `git blame`. |

## 9. Résultats attendus vs résultats observés

| Vérification | Résultat attendu | Résultat observé |
|--------------|------------------|------------------|
| `docker compose config --quiet` | Fichier Compose valide (exit code 0) | Exit code `0` (Docker Compose `v5.6.1`) |
| `javac` + `java com.example.App` | `Bonjour` puis `Au revoir` | `Bonjour` puis `Au revoir` (exit code `0`) |
| Pipeline CI `mvn -B clean verify` | Build Maven + JUnit 5 + JaCoCo verts | À vérifier dans l'onglet **Actions** après push |
| Instance locale SonarQube (`localhost:9000`) | Tableau de bord + détection du Code Smell `int y = 20;` | Prête à lancer localement via `docker compose up -d` |

## 10. Tests et validation

- Checklist complète : [VALIDATION.md](VALIDATION.md)
- Questions et notions clés : [Questions-Reponses.md](Questions-Reponses.md)
- Journal d'exécution réel : [logs/lab07-execution.log](logs/lab07-execution.log)

## 11. Problèmes rencontrés et solutions (adaptations par rapport au PDF)

1. **`http://localhost:9000` inaccessible depuis un runner cloud GitHub Actions (PDF p. 117 & 120–121)** :
   - *Problème* : un runner `ubuntu-latest` hébergé chez GitHub ne peut pas joindre `localhost:9000` sur votre PC local.
   - *Solution* : dans `.github/workflows/lab07-sonarqube.yml`, l'étape `mvn -B clean verify` (build + JUnit 5 + JaCoCo) s'exécute systématiquement, tandis que `mvn sonar:sonar` s'exécute automatiquement dès que le secret `SONAR_TOKEN` et la variable `SONAR_HOST_URL` (ex. SonarCloud ou serveur SonarQube public) sont configurés.
2. **Clé `version: '3.8'` obsolète dans `docker-compose.yml` (PDF p. 108)** :
   - *Solution* : omise pour respecter Docker Compose v2/v5 sans avertissement de dépréciation.
3. **Absence de Maven local sur Windows** :
   - *Solution* : compilation Java vérifiée localement avec `javac 21`, et build Maven complet (`clean verify` + JUnit 5 + JaCoCo) exécuté réellement dans GitHub Actions (JDK 17).

## 12. Structure du lab

```text
.github/
└── workflows/
    └── lab07-sonarqube.yml
Lab07-SonarQube/
├── README.md
├── Questions-Reponses.md
├── VALIDATION.md
├── logs/
│   └── lab07-execution.log
├── sonarqube-lab/
│   └── docker-compose.yml
└── mon-app-qualite/
    ├── pom.xml
    ├── sonar-project.properties
    └── src/
        ├── main/java/com/example/App.java
        └── test/java/com/example/AppTest.java
```

## 13. Instructions pour reproduire l'analyse SonarQube en local (Docker)

```powershell
# 1. Démarrer SonarQube localement
Set-Location Lab07-SonarQube/sonarqube-lab
docker compose up -d
# Attendre "SonarQube is up" dans : docker logs -f sonarqube
# Ouvrir http://localhost:9000 (admin / admin), créer le projet "mon-app-qualite" et générer un token

# 2. Compiler et analyser avec Maven + SonarScanner via Docker (sans installer Maven localement)
Set-Location ../mon-app-qualite
docker run --rm -v "${PWD}:/usr/src/mymaven" -w /usr/src/mymaven maven:3.9-eclipse-temurin-17 mvn clean verify
docker run --rm --add-host=host.docker.internal:host-gateway `
  -v "${PWD}:/usr/src" `
  -e SONAR_HOST_URL="http://host.docker.internal:9000" `
  -e SONAR_TOKEN="VOTRE_TOKEN_ICI" `
  sonarsource/sonar-scanner-cli:latest
```

## 14. Conclusion

Ce lab met en place l'infrastructure complète d'analyse statique SonarQube (Docker Compose, projet Maven/JUnit 5/JaCoCo, `sonar-project.properties` et workflow GitHub Actions sécurisé par `SONAR_TOKEN`), prête tant pour une analyse locale sur Docker que pour une intégration CI/CD vers un serveur SonarQube ou SonarCloud.
