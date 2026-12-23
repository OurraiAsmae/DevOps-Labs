# Lab 11 — Containerisation d’une application Spring Boot avec Docker

> **Note de transparence :** La section du Lab 11 (pages 169–183) ne contient pas de questions numérotées `Q1..Qn`. Ci-dessous figurent les questions originales présentes dans les titres du PDF, suivies des notions clés pour l'oral.

---

## Questions présentes dans le texte du PDF

### 1. Pourquoi un Dockerfile ? *(p. 174)*
Le `Dockerfile` automatise et fige la transformation du JAR Spring Boot en une image Docker reproductible, indépendante de l'OS hôte, contenant exactement le runtime Java attendu et la commande de démarrage (`ENTRYPOINT`).

### 2. Pourquoi un build multi-stage ? *(p. 179)*
Un build simple embarquant Maven et le JDK complet produit une image lourde (plusieurs centaines de Mo) et augmente la surface d'attaque. Le **multi-stage build** compile le JAR dans une première image (`maven:3.9-eclipse-temurin-17 AS builder`) puis copie **uniquement** le JAR final (`COPY --from=builder`) dans une image runtime légère (`eclipse-temurin:17-jre-alpine`).

---

## Notions clés pour l'oral

- **Forme JSON `ENTRYPOINT ["java", "-jar", "/app/app.jar"]`** (*exec form*) : lance la JVM directement en PID 1 (sans shell intermédiaire `/bin/sh`), garantissant la réception propre de `SIGTERM` lors d'un `docker stop` (*graceful shutdown*).
- **Injection de variables d'environnement dans Spring Boot** : `@Value("${GREETING:Bonjour}")` lit automatiquement la variable d'environnement `GREETING` passée via `-e GREETING=Salut` (de même pour `SPRING_DATASOURCE_URL` en production).
- **Sécurité** : ne jamais coder de mots de passe en dur ; préférer un utilisateur non-root et des images JRE Alpine / distroless maintenues à jour.
