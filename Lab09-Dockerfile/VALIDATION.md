# Validation du Lab 09 — Maîtriser la création d'images Docker avec Dockerfile

## Informations GitHub

- **Dépôt GitHub** : https://github.com/OurraiAsmae/DevOps-Labs
- **Branche** : `main`
- **Dossier du lab** : `Lab09-Dockerfile/`

## Vérification des exigences

- [x] Application Flask créée (`docker-lab/application.py` avec `/` et `/health`) et dépendances verrouillées (`requirements.txt`).
- [x] `Dockerfile` optimisé créé (`python:3.11-slim`, `COPY requirements.txt` avant `COPY . .`, `--no-cache-dir` + `rm -rf /root/.cache/pip`, `ENV`, `EXPOSE`, `CMD`).
- [x] `.dockerignore` créé et vérifié (contexte de build réduit à `487B`).
- [x] Build initial `lab09-ma-application:1.0` exécuté avec succès (`51.4MB` content / `212MB` disk).
- [x] Gestion des tags vérifiée (`docker tag` vers `:stable`, `docker images`, `docker rmi`).
- [x] Exécution `v1.0` (`-d -p 8080:5000`), tests HTTP `/` et `/health` et `docker logs` validés.
- [x] Modification de `application.py` (`Hello, Docker Optimisé!`) et rebuild `v1.1` validant la réutilisation du cache (`CACHED` sur `WORKDIR`, `COPY requirements.txt` et `RUN pip install`, build en `1.2s`).
- [x] Exécution `v1.1` avec surcharge `-e APP_VERSION=1.1` validée en HTTP `200`.
- [x] Inspection des couches via `docker history` et nettoyage ciblé des conteneurs/images `lab09-*`.
- [x] Documentation complète créée (`README.md`, `Questions-Reponses.md`, `VALIDATION.md`, `logs/lab09-execution.log`).

## Résultats des tests

| Test | Commande / Cible | Résultat attendu | Résultat observé | Statut |
|------|------------------|------------------|------------------|--------|
| Build `v1.0` | `docker build -t lab09-ma-application:1.0 .` | Image construite sans erreur | Image `598d52fee193` (`51.4MB` content), contexte `487B` | PASS |
| Test HTTP `v1.0` | `GET /` et `GET /health` (`8080:5000`) | `Hello, Docker! Version 1.0` / `OK` | Exact (`HTTP 200`), logs Flask vérifiés | PASS |
| Rebuild `v1.1` (cache) | `docker build -t lab09-ma-application:1.1 .` | Couche `pip install` `CACHED` | `#6`, `#7`, `#8` `CACHED`, build `1.2s` | PASS |
| Test HTTP `v1.1` | `GET /` (`-e APP_VERSION=1.1`) | `Hello, Docker Optimisé! Version 1.1` | Exact (`HTTP 200`) | PASS |
| Inspection couches | `docker history lab09-ma-application:1.1` | Tailles par couche affichées | `COPY . .` = `12.3kB`, `pip install` = `18.4MB` | PASS |

## Difficultés rencontrées

- **Incompatibilité `flask==2.3.0` + Werkzeug 3.x** : corrigée en verrouillant `Werkzeug==2.3.8` dans `requirements.txt`.

## Actions restantes

- Validation explicite de l'utilisateur (`APPROVED LAB 09`).

## Conclusion

**Statut technique final : VALIDÉ.** Toutes les constructions, tests HTTP, démonstrations de cache, `.dockerignore`, `docker history` et nettoyages ont été exécutés réellement sur Docker Engine `29.9.2`.
