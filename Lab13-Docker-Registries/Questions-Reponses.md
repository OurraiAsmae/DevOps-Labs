# Lab 13 — Maîtriser les Registres Docker : Docker Hub et GHCR

> **Note de transparence :** La section du Lab 13 (pages 204–219) ne contient pas de questions numérotées `Q1..Qn`. Ci-dessous figurent les questions présentes dans les titres du PDF suivies des notions clés pour l'oral.

---

## Questions présentes dans le texte du PDF

### 1. Qu'est-ce qu'un Registre Docker et pourquoi c'est important ? *(p. 205–206)*
Un registre Docker est un serveur centralisé de stockage, de versionnement et de distribution d'images (`registry/namespace/repository:tag`). Il garantit la **reproductibilité** : l'image déployée en production est exactement le même artefact immuable que celui testé en développement/CI.

### 2. Comment marche `docker tag` ? *(p. 209–210)*
`docker tag` ne duplique pas les données sur le disque : il crée un **alias (pointeur)** vers le même `IMAGE ID` dans le cache local.

### 3. Qu'est-ce que GHCR et pourquoi l'utiliser ? *(p. 215)*
**GitHub Container Registry (`ghcr.io`)** est le registre intégré nativement à GitHub. Il s'appuie directement sur les tokens et permissions GitHub (`GITHUB_TOKEN` dans GitHub Actions), offre un stockage public gratuit illimité et relie chaque image à son dépôt de code source.

### 4. Pourquoi éviter les secrets dans les images Docker et comment faire ? *(p. 218–219)*
Tout secret écrit dans un `Dockerfile` (`ENV DB_PASSWORD=...`) reste gravé dans les couches de l'image et peut être extrait via `docker history` ou `docker inspect`. Il faut toujours injecter les secrets **au runtime** (`docker run -e`, Kubernetes Secrets, Vault, GitHub Secrets).

---

## Notions clés pour l'oral
- **Stratégie de tags** : versionnement sémantique (`1.0.0`, `1.1.0`) + hash de commit (`a1b2c3d`) en production ; ne jamais déployer `latest` aveuglément.
- **Erreurs courantes de `docker push`** : `unauthorized` (login/token manquant ou expiré), `repository not found` (dépôt inexistant), `denied` (permissions/scope `write:packages` manquant).
