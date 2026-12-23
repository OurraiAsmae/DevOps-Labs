# Lab 11 — Containerisation d’une application Spring Boot avec Docker

## 1. Objectifs

- Créer une API REST Spring Boot (`GET /hello` et `GET /greet` avec variable d'environnement `GREETING`).
- Packager l'application en JAR autonome (Tomcat embarqué) avec Maven.
- Rédiger un **Dockerfile multi-stage** (`maven:3.9-eclipse-temurin-17` → `eclipse-temurin:17-jre-alpine`) et un `.dockerignore`.
- Comparer l'approche image simple (JDK) vs image optimisée multi-stage (JRE Alpine).
- Injecter des variables d'environnement (`-e GREETING=Salut`), consulter les logs Spring Boot et nettoyer les ressources.

## 2. Architecture multi-stage

```mermaid
flowchart LR
    SRC["Code Spring Boot 3.2.5<br/>(pom.xml + HelloController.java)"] --> S1["Stage 1 : builder<br/>maven:3.9-eclipse-temurin-17<br/>mvn -B package -DskipTests"]
    S1 -->|"COPY --from=builder app.jar"| S2["Stage 2 : runtime minimal<br/>eclipse-temurin:17-jre-alpine<br/>(88.4 Mo compressé)"]
    S2 -->|"docker run -p 8080:8080<br/>-e GREETING=Salut"| APP["API Spring Boot<br/>/hello & /greet"]
```

## 3. Fichiers implémentés

- [spring-boot-docker-lab/pom.xml](spring-boot-docker-lab/pom.xml) : Spring Boot `3.2.5`, Java `17`, `spring-boot-starter-web`.
- [DemoApplication.java](spring-boot-docker-lab/src/main/java/com/example/demo/DemoApplication.java) & [HelloController.java](spring-boot-docker-lab/src/main/java/com/example/demo/HelloController.java) (`/hello` et `/greet`).
- [Dockerfile](spring-boot-docker-lab/Dockerfile) : build multi-stage Maven → `eclipse-temurin:17-jre-alpine`, `ENTRYPOINT ["java", "-jar", "/app/app.jar"]`.
- [.dockerignore](spring-boot-docker-lab/.dockerignore) : exclut `target/`, `.git`, `README.md`, `.idea/`.

## 4. Résultats attendus vs observés

| Test | Résultat attendu | Résultat observé |
|------|------------------|------------------|
| Build multi-stage Docker | JAR compilé + image JRE Alpine | `BUILD SUCCESS`, image `88.4MB` content (`303MB` disk) |
| `GET /hello` | `Bonjour depuis Spring Boot!` | `Bonjour depuis Spring Boot!` |
| `GET /greet` (défaut) | `Bonjour depuis Spring Boot!` | `Bonjour depuis Spring Boot!` |
| `GET /greet` (`-e GREETING=Salut`) | `Salut depuis Spring Boot!` | `Salut depuis Spring Boot!` (`Started in 1.965s`) |

## 5. Correction documentée par rapport au PDF

- **Java 11 vs Spring Boot 3.2.0 (PDF p. 170–171)** : Spring Boot 3.x exige **Java 17 minimum** (Java 11 est incompatible avec Spring Boot 3). Nous avons utilisé **Java 17** (`<java.version>17</java.version>`) de manière cohérente avec l'image `eclipse-temurin:17-jre-alpine` du PDF.

## 6. Reproduction

```powershell
Set-Location Lab11-Docker-SpringBoot/spring-boot-docker-lab
docker build -t spring-boot-demo:2.0 .
docker run -d --name spring-demo -p 8080:8080 -e GREETING=Salut spring-boot-demo:2.0
Invoke-WebRequest -UseBasicParsing http://localhost:8080/hello
Invoke-WebRequest -UseBasicParsing http://localhost:8080/greet
docker rm -f spring-demo
```

## 7. Documentation complémentaire

- [Questions-Reponses.md](Questions-Reponses.md) | [VALIDATION.md](VALIDATION.md) | [logs/lab11-execution.log](logs/lab11-execution.log)
