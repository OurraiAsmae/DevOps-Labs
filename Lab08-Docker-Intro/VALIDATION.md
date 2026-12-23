# Validation du Lab 08 — Lab d’introduction à Docker : création, exécution et gestion des conteneurs

## Informations GitHub

- **Dépôt GitHub** : https://github.com/OurraiAsmae/DevOps-Labs
- **Branche** : `main`
- **Dossier du lab** : `Lab08-Docker-Intro/`

## Vérification des exigences

- [x] Installation Docker vérifiée (`Docker 29.9.2`, `Docker Compose v5.6.1`, 16 Go RAM).
- [x] Recherche et téléchargement sur Docker Hub vérifiés (`docker search nginx`, `docker pull nginx:latest`, `docker images nginx`).
- [x] Exécution en mode détaché (`-d`), nommage (`--name`), port mapping (`-p 8080:80`) et accès HTTP `200` (`Welcome to nginx!`) validés.
- [x] Cycle de vie complet testé (`docker ps`, `docker stop`, `docker start`, `docker rm -f`).
- [x] Volume nommé (`lab08-volume`) créé, monté (`-v`), peuplé via `docker cp`, et **persistance prouvée** après suppression et recréation du conteneur (`8081:80`).
- [x] Bind mount local (`site/index.html`) monté en lecture seule (`8082:80`) et vérifié en HTTP `200`.
- [x] Variables d'environnement (`-e NGINX_HOST=example.com -e NGINX_PORT=80`), `docker inspect`, `docker exec ... nginx -t` et `docker logs` exécutés et validés (`8083:80`).
- [x] Nettoyage ciblé effectué : tous les conteneurs et volumes `lab08-*` supprimés sans toucher aux ressources d'autres projets.
- [x] Documentation complète créée (`README.md`, `Questions-Reponses.md`, `VALIDATION.md`, `logs/lab08-execution.log`).

## Résultats des tests

| Test | Commande / Cible | Résultat attendu | Résultat observé | Statut |
|------|------------------|------------------|------------------|--------|
| Pull `nginx:latest` | `docker pull nginx:latest` | Image présente localement | `sha256:d7651a0b...` (`66.9MB`) | PASS |
| Nginx défaut (`8080`) | `Invoke-WebRequest http://localhost:8080` | HTTP 200 + `Welcome to nginx!` | HTTP `200`, `<h1>Welcome to nginx!</h1>` | PASS |
| Persistance volume (`8081`) | Recréation conteneur sur `lab08-volume` | Page personnalisée conservée | `<h1>Hello from Docker Volume</h1>` | PASS |
| Bind mount (`8082`) | `Invoke-WebRequest http://localhost:8082` | Contenu de `site/index.html` | `<h1>Hello from Docker Bind Mount (Lab 08)</h1>` | PASS |
| Env + `inspect` (`8083`) | `docker inspect` sur `lab08-nginx-env` | `NGINX_HOST=example.com`, `NGINX_PORT=80` | Variables présentes dans `.Config.Env` | PASS |
| Diagnostic interne | `docker exec lab08-nginx-env nginx -t` | Configuration valide | `syntax is ok`, `test is successful` | PASS |
| Logs d'accès | `docker logs --tail 5 lab08-nginx-env` | Requête HTTP enregistrée | `"GET / HTTP/1.1" 200 896` | PASS |

## Difficultés rencontrées

- `jq` non installé sous Windows : remplacé proprement par le template Go natif de `docker inspect --format`.

## Actions restantes

- Validation explicite de l'utilisateur (`APPROVED LAB 08`).

## Conclusion

**Statut technique final : VALIDÉ.** L'ensemble des exercices Docker du Lab 8 a été exécuté réellement sur Docker Desktop, vérifié par des requêtes HTTP et nettoyé proprement.
