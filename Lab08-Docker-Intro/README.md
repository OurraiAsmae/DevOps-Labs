# Lab 08 — Lab d’introduction à Docker : création, exécution et gestion des conteneurs

## 1. Objectifs

- Vérifier l'installation et le fonctionnement de **Docker Engine** (`docker --version`, `docker info`).
- Distinguer **image Docker** (artefact immuable en couches) et **conteneur** (instance exécutable isolée).
- Rechercher et télécharger des images depuis **Docker Hub** (`docker search`, `docker pull`, `docker images`).
- Maîtriser le cycle de vie complet d'un conteneur (`docker run -d`, `docker ps`, `stop`, `start`, `rm -f`).
- Exposer un service Web **Nginx** via le **port mapping** (`-p`).
- Assurer la persistance des données via un **volume nommé** (`docker volume create`, `-v`) et un **bind mount** local.
- Injecter des **variables d'environnement** (`-e`), inspecter un conteneur (`docker inspect`), lire ses journaux (`docker logs`) et exécuter des commandes internes (`docker exec`).

## 2. Contexte et problématique

La conteneurisation avec Docker permet d'exécuter des applications dans des environnements isolés, reproductibles et légers. Ce lab pratique couvre toutes les manipulations fondamentales autour de l'image officielle **Nginx**, depuis le téléchargement jusqu'au déploiement personnalisé avec persistance et diagnostic.

## 3. Prérequis

- **Docker Desktop** (Windows avec backend WSL 2) installé et démarré.
- Connexion Internet pour Docker Hub.
- Terminal PowerShell.

## 4. Outils et technologies utilisés

| Outil / Technologie | Version observée | Rôle |
|---------------------|------------------|------|
| Docker Engine | `29.9.2` | Moteur d'exécution de conteneurs |
| Image `nginx:latest` | `NGINX 1.31.11` (`sha256:d7651a0b...`) | Serveur Web cible pour tous les exercices |
| PowerShell (`Invoke-WebRequest`) | Windows OS | Vérification HTTP des conteneurs exposés |

## 5. Architecture et cycle de vie Docker

```mermaid
flowchart LR
    HUB["Docker Hub<br/>(nginx:latest)"] -->|"docker pull"| IMG["Image Locale<br/>(immuable, couches)"]
    IMG -->|"docker run -d -p 8080:80"| RUN["Conteneur Actif<br/>(Up)"]
    RUN -->|"docker stop"| STOP["Conteneur Arrêté<br/>(Exited)"]
    STOP -->|"docker start"| RUN
    STOP -->|"docker rm"| DEL["Supprimé"]
    VOL["Volume nommé /<br/>Bind mount"] -.->|"-v"| RUN
```

## 6. Installation et configuration

Docker Desktop `29.9.2` est déjà opérationnel sur la machine hôte (16 Go de RAM disponibles). Une page HTML personnalisée a été préparée dans [site/index.html](site/index.html) pour démontrer le **bind mount**.

## 7. Implémentation étape par étape

1. **Docker Hub & images** : `docker search nginx --limit 5`, `docker pull nginx:latest`, `docker images nginx`.
2. **Cycle de vie & port mapping (`8080:80`)** : lancement de `lab08-nginx-demo`, vérification HTTP `200` (`Welcome to nginx!`), `docker stop`, `docker start`, puis `docker rm -f`.
3. **Volume nommé & preuve de persistance (`8081:80`)** : création de `lab08-volume`, montage dans `lab08-nginx-perso`, copie de `index.html` (`<h1>Hello from Docker Volume</h1>`), vérification HTTP, **suppression du conteneur**, création d'un nouveau conteneur `lab08-nginx-perso2` sur le même volume et confirmation que la page personnalisée est toujours servie, puis nettoyage.
4. **Bind mount local (`8082:80`)** : montage en lecture seule de [site/index.html](site/index.html) dans `lab08-nginx-dev`, vérification HTTP `<h1>Hello from Docker Bind Mount (Lab 08)</h1>`, puis nettoyage.
5. **Variables d'environnement, `inspect`, `exec` et `logs` (`8083:80`)** : lancement de `lab08-nginx-env` avec `-e NGINX_HOST=example.com -e NGINX_PORT=80`, vérification via `docker inspect`, validation de configuration interne via `docker exec lab08-nginx-env nginx -t`, requête HTTP `200`, consultation de `docker logs`, puis nettoyage.

## 8. Commandes clés utilisées et explications

| Commande | Explication |
|----------|-------------|
| `docker pull nginx:latest` | Télécharge les couches de l'image officielle Nginx depuis Docker Hub. |
| `docker run -d --name ... -p 8080:80 nginx:latest` | Démarre un conteneur nommé en arrière-plan (`-d`) en mappant le port hôte `8080` vers le port `80` du conteneur. |
| `docker volume create lab08-volume` | Crée un volume géré par Docker survivant à la suppression des conteneurs. |
| `docker cp fichier conteneur:/chemin` | Copie un fichier depuis l'hôte vers un conteneur actif. |
| `docker inspect --format '{{range .Config.Env}}...'` | Inspecte les métadonnées (ici variables d'environnement) sans dépendre de `jq`. |
| `docker exec lab08-nginx-env nginx -t` | Exécute une commande de diagnostic à l'intérieur du conteneur en cours d'exécution. |
| `docker logs --tail 5 lab08-nginx-env` | Affiche les dernières lignes de sortie standard/erreur du processus principal (PID 1). |

## 9. Résultats attendus vs résultats observés

| Test | Résultat attendu | Résultat observé |
|------|------------------|------------------|
| `docker pull nginx:latest` | Image téléchargée et listée | `sha256:d7651a0b...`, `66.9MB` (content) |
| Port mapping `8080:80` | HTTP 200 + `Welcome to nginx!` | HTTP `200`, `<h1>Welcome to nginx!</h1>` |
| Persistance volume `8081:80` | Contenu conservé après suppression/recréation du conteneur | `<h1>Hello from Docker Volume</h1>` avant et après recréation |
| Bind mount `8082:80` | Page locale `site/index.html` servie | `<h1>Hello from Docker Bind Mount (Lab 08)</h1>` |
| `inspect` + `exec` + `logs` (`8083:80`) | `NGINX_HOST=example.com`, `nginx -t` OK, requête loggée | Toutes vérifications validées (`syntax is ok`, `GET / HTTP/1.1" 200`) |

## 10. Tests et validation

- Checklist complète : [VALIDATION.md](VALIDATION.md)
- Questions et réponses : [Questions-Reponses.md](Questions-Reponses.md)
- Traces réelles : [logs/lab08-execution.log](logs/lab08-execution.log)

## 11. Problèmes rencontrés et solutions

- **Adaptation Windows PowerShell (`jq` et `$(pwd)`)** :
  - *Observation* : `jq` n'est pas installé par défaut sous Windows ; de plus, les chemins bind mount nécessitent un chemin Windows explicite.
  - *Solution* : utilisation du formatage Go natif de Docker (`docker inspect --format '{{range .Config.Env}}{{println .}}{{end}}'`) et d'un chemin absolu Windows (`-v "c:\Users\asmae\DevOps-Labs\Lab08-Docker-Intro\site:/usr/share/nginx/html:ro"`).
- **Sécurité du nettoyage** : aucun `docker system prune` global exécuté afin de ne jamais affecter d'autres projets sur la machine ; seuls les conteneurs/volumes préfixés `lab08-*` ont été supprimés.

## 12. Structure du dossier

```text
Lab08-Docker-Intro/
├── README.md
├── Questions-Reponses.md
├── VALIDATION.md
├── logs/
│   └── lab08-execution.log
└── site/
    └── index.html
```

## 13. Instructions pour reproduire le lab

```powershell
# Démarrer Nginx avec le site personnalisé en bind mount
docker run -d --name lab08-nginx-dev -p 8082:80 -v "${PWD}\Lab08-Docker-Intro\site:/usr/share/nginx/html:ro" nginx:latest
# Tester : http://localhost:8082
Invoke-WebRequest -UseBasicParsing http://localhost:8082
# Nettoyer
docker rm -f lab08-nginx-dev
```

## 14. Conclusion

Tous les fondamentaux Docker du Lab 8 (images, cycle de vie des conteneurs, exposition de ports, persistance par volume nommé et bind mount, variables d'environnement, `inspect`, `exec` et `logs`) ont été exécutés réellement sur Docker Engine `29.9.2` et validés de bout en bout.
