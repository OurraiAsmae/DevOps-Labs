# Lab 09 — Maîtriser la création d'images Docker avec Dockerfile

## 1. Objectifs

- Comprendre le rôle, l'architecture en couches et la structure d'un **Dockerfile**.
- Maîtriser les instructions clés : `FROM`, `WORKDIR`, `COPY`, `RUN`, `ENV`, `EXPOSE`, `CMD`.
- Construire, taguer (`docker tag`), exécuter (`docker run -p`) et diagnostiquer (`docker logs`, `docker history`) des images Docker personnalisées.
- Optimiser les temps de build grâce à l'ordre des couches (**cache Docker**) et au fichier **`.dockerignore`**.
- Réduire la taille de l'image finale (`python:3.11-slim`, `--no-cache-dir`, nettoyage du cache pip).

## 2. Contexte et problématique

Pour packager une application de manière reproductible, légère et portable, on définit son environnement d'exécution dans un **Dockerfile**. Ce lab dockerise une application Web **Python / Flask** (`application.py`, exposant `/` et `/health`), démontre concrètement l'efficacité du cache Docker lors d'une itération `1.0` → `1.1`, et applique les bonnes pratiques d'optimisation (`.dockerignore`, image `slim`, nettoyage pip).

## 3. Prérequis

- Docker Desktop (`29.9.2`) en cours d'exécution.
- Connexion Internet pour télécharger l'image de base `python:3.11-slim` et Flask.
- Terminal PowerShell.

## 4. Outils et technologies utilisés

| Outil / Technologie | Version observée | Rôle |
|---------------------|------------------|------|
| Docker Engine / BuildKit | `29.9.2` | Construction et exécution des images |
| Image de base `python:3.11-slim` | Python `3.11.18` | Base légère (~51 Mo compressé) |
| Flask + Werkzeug | `flask==2.3.0`, `Werkzeug==2.3.8` | Application Web cible (`/` et `/health`) |

## 5. Architecture des couches du Dockerfile (optimisation du cache)

```mermaid
flowchart TD
    L1["1. FROM python:3.11-slim<br/>(Couche de base — CACHED)"] --> L2["2. WORKDIR /app<br/>(CACHED)"]
    L2 --> L3["3. COPY requirements.txt .<br/>(CACHED tant que dépendances inchangées)"]
    L3 --> L4["4. RUN pip install --no-cache-dir ...<br/>(18.4 Mo — CACHED lors des modifs de code!)"]
    L4 --> L5["5. COPY . .<br/>(12.3 Ko — Seule couche reconstruite en v1.1)"]
    L5 --> L6["6. ENV / EXPOSE 5000 / CMD<br/>(Métadonnées 0B)"]
```

## 6. Installation et configuration

Les fichiers du projet sont dans [docker-lab/](docker-lab/) :
- [application.py](docker-lab/application.py) : application Flask exposant `/` (`Hello, Docker Optimisé! Version {version}`) et `/health` (`200 OK`).
- [requirements.txt](docker-lab/requirements.txt) : dépendances verrouillées (`flask==2.3.0`, `Werkzeug==2.3.8`).
- [Dockerfile](docker-lab/Dockerfile) : build optimisé sur `python:3.11-slim` avec `COPY requirements.txt` avant `COPY . .` et nettoyage `/root/.cache/pip`.
- [.dockerignore](docker-lab/.dockerignore) : exclut `__pycache__`, `venv/`, `.env`, `*.md`, `.git/`, `Dockerfile`, etc.

## 7. Implémentation étape par étape

1. Création de `application.py` (v1.0), `requirements.txt`, `Dockerfile` et `.dockerignore`.
2. **Build `1.0`** : `docker build -t lab09-ma-application:1.0 .` (contexte envoyé réduit à `487B` grâce à `.dockerignore`, taille finale `51.4MB` content / `212MB` disk).
3. **Gestion des tags** : `docker tag lab09-ma-application:1.0 lab09-ma-application:stable` puis `docker rmi lab09-ma-application:stable`.
4. **Exécution & validation `v1.0`** : `docker run -d -p 8080:5000 --name lab09-conteneur-v1 lab09-ma-application:1.0` → `GET /` renvoie `Hello, Docker! Version 1.0`, `GET /health` renvoie `OK`, logs Flask vérifiés via `docker logs`.
5. **Itération & démonstration du cache (`v1.1`)** : modification de `application.py` (`Hello, Docker Optimisé!`), rebuild `docker build -t lab09-ma-application:1.1 .` → les étapes `WORKDIR`, `COPY requirements.txt` et `RUN pip install` sont toutes **`CACHED`** (rebuild en **1,2 s**).
6. **Exécution `v1.1` avec surcharge `ENV`** : `docker run -d -p 8080:5000 -e APP_VERSION=1.1 ...` → `Hello, Docker Optimisé! Version 1.1`.
7. **Inspection des couches & nettoyage** : `docker history lab09-ma-application:1.1`, puis suppression propre des conteneurs et images `lab09-*`.

## 8. Commandes clés utilisées et explications

| Commande | Explication |
|----------|-------------|
| `docker build -t ma-application:1.0 .` | Construit l'image à partir du `Dockerfile` du répertoire courant (`.`) avec le tag `1.0`. |
| `docker build --no-cache -t ... .` | Force la reconstruction de toutes les couches en ignorant le cache Docker. |
| `docker tag img:1.0 img:stable` | Crée un alias de tag pointant vers la même image sans la dupliquer. |
| `docker run -d -p 8080:5000 -e APP_VERSION=1.1 ...` | Lance le conteneur en arrière-plan, mappe `8080 → 5000` et surcharge la variable `APP_VERSION`. |
| `docker history ma-application:1.1` | Affiche chaque couche de l'image et sa taille exacte pour cibler les optimisations. |

## 9. Résultats attendus vs résultats observés

| Test | Résultat attendu | Résultat observé |
|------|------------------|------------------|
| Build `v1.0` + `.dockerignore` | Image légère construite, contexte minimal | Contexte `487B`, image `51.4MB` content (`212MB` disk) |
| `GET /` et `/health` (`v1.0`) | `Hello, Docker! Version 1.0` et `OK` | Exact (`HTTP 200`), logs Flask vérifiés |
| Rebuild `v1.1` après modif code | Couche `pip install` réutilisée (`CACHED`) | `#6`, `#7`, `#8` marqués `CACHED`, build en `1.2s` |
| `GET /` (`v1.1`, `-e APP_VERSION=1.1`) | `Hello, Docker Optimisé! Version 1.1` | `Hello, Docker Optimisé! Version 1.1` (`HTTP 200`) |
| `docker history` | Couche applicative minime vs couche dépendances | `COPY . .` = `12.3kB`, `pip install` = `18.4MB` |

## 10. Tests et validation

- Checklist complète : [VALIDATION.md](VALIDATION.md)
- Questions et réponses : [Questions-Reponses.md](Questions-Reponses.md)
- Traces réelles : [logs/lab09-execution.log](logs/lab09-execution.log)

## 11. Problèmes rencontrés et solutions (correction du PDF)

- **Compatibilité `flask==2.3.0` avec Werkzeug 3.x (PDF p. 138)** :
  - *Problème* : le PDF ne fixe que `flask==2.3.0` sans verrouiller `Werkzeug`. Pip installe alors Werkzeug 3.x, ce qui provoque `ImportError: cannot import name 'url_quote' from 'werkzeug.urls'` au démarrage de Flask 2.3.0.
  - *Solution* : verrouillage explicite de `Werkzeug==2.3.8` aux côtés de `flask==2.3.0` dans [requirements.txt](docker-lab/requirements.txt).

## 12. Structure du dossier

```text
Lab09-Dockerfile/
├── README.md
├── Questions-Reponses.md
├── VALIDATION.md
├── logs/
│   └── lab09-execution.log
└── docker-lab/
    ├── .dockerignore
    ├── Dockerfile
    ├── application.py
    └── requirements.txt
```

## 13. Instructions pour reproduire le lab

```powershell
Set-Location Lab09-Dockerfile/docker-lab
docker build -t ma-application:1.1 .
docker run -d -p 8080:5000 -e APP_VERSION=1.1 --name mon-conteneur ma-application:1.1
Invoke-WebRequest -UseBasicParsing http://localhost:8080/
Invoke-WebRequest -UseBasicParsing http://localhost:8080/health
docker rm -f mon-conteneur
```

## 14. Conclusion

Ce lab a permis de maîtriser la création et l'optimisation de Dockerfiles professionnels : séparation `COPY requirements.txt` / `COPY . .` pour exploiter le cache (rebuild en 1,2 s), `.dockerignore` pour sécuriser et alléger le contexte (`487B`), image `slim`, inspection par `docker history` et exécution vérifiée de l'API Flask.
