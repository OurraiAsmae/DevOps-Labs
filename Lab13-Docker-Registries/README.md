# Lab 13 — Maîtriser les Registres Docker : Docker Hub et GHCR

## 1. Objectifs

- Comprendre le rôle d'un **registre Docker** (source de vérité unique des artefacts) et la différence public vs privé.
- Maîtriser le cycle `docker login` → `docker tag` → `docker push` → `docker rmi` → `docker pull`.
- Gérer le versionnement multi-tags (`1.0`, `1.1`, `latest`, hash de commit) et les conventions de nommage.
- Publier automatiquement sur **GitHub Container Registry (GHCR)** via GitHub Actions et `GITHUB_TOKEN`, et maîtriser la procédure **Docker Hub** (Access Token).
- Appliquer les règles de sécurité (ne jamais embarquer de secrets dans une image).

## 2. Architecture de distribution d'images

```mermaid
flowchart LR
    CODE["Dockerfile + index.html<br/>(mon-app-devops)"] --> BUILD["docker build<br/>+ multi-tag (1.0, 1.1, latest, sha)"]
    BUILD -->|"docker push (GITHUB_TOKEN)"| GHCR["GitHub Container Registry<br/>ghcr.io/ourraiasmae/mon-app-devops"]
    BUILD -.->|"docker push (Access Token)"| DH["Docker Hub<br/>docker.io/<user>/mon-app-devops"]
    GHCR -->|"docker pull + test curl"| RUN["Vérification Pull & Run"]
```

## 3. Fichiers implémentés

- [mon-app-devops/Dockerfile](mon-app-devops/Dockerfile) & [mon-app-devops/index.html](mon-app-devops/index.html) : image légère `nginx:alpine` (`28.8MB` content).
- [.github/workflows/lab13-registries.yml](../.github/workflows/lab13-registries.yml) : authentification automatique `ghcr.io` (`permissions: packages: write`), build + push des tags `1.0`, `1.1`, `latest`, `<sha>`, puis `docker rmi`, `docker pull` et test `curl` end-to-end.

## 4. Résultats attendus vs observés

| Test | Résultat attendu | Résultat observé |
|------|------------------|------------------|
| Multi-tagging local (`1.0`, `1.1`, `latest`) | Même `IMAGE ID` partagé | `fc1f735b6f18` identique sur les 3 tags (`28.8MB`) |
| Exécution locale (`8080:80`) | HTTP 200 + `Mon App DevOps` | HTTP 200 vérifié |
| Push + Pull + Run sur GHCR (CI) | Image publiée sur `ghcr.io/ourraiasmae/mon-app-devops` | Exécuté automatiquement par `.github/workflows/lab13-registries.yml` au push |
| Push Docker Hub | Nécessite compte/token Docker Hub personnel | Procédure complète documentée ci-dessous |

## 5. Procédure Docker Hub (avec compte personnel)

```powershell
docker login -u <VOTRE_USER_DOCKERHUB>
docker build -t <VOTRE_USER_DOCKERHUB>/mon-app-devops:1.0 Lab13-Docker-Registries/mon-app-devops
docker push <VOTRE_USER_DOCKERHUB>/mon-app-devops:1.0
```

## 6. Documentation complémentaire

- [Questions-Reponses.md](Questions-Reponses.md) | [VALIDATION.md](VALIDATION.md) | [logs/lab13-execution.log](logs/lab13-execution.log)
