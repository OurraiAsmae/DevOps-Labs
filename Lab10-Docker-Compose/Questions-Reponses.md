# Lab 10 — Docker Compose : Déploiement d’une application multi-conteneurs

> **Note de transparence :** La section du Lab 10 (pages 154–169) ne contient pas de questions numérotées `Q1..Qn`. Ci-dessous figurent les questions présentes dans les titres du PDF, suivies des notions clés pour l'oral.

---

## Questions présentes dans le texte du PDF

### 1. Pourquoi Docker Compose ? *(p. 155)*

**Réponse :**

`docker run` nécessite une commande séparée par conteneur et une gestion manuelle des réseaux, volumes, ports et variables d'environnement. **Docker Compose** décrit toute l'architecture multi-conteneurs dans un fichier YAML déclaratif (`docker-compose.yml`), versionnable dans Git, reproductible et démarrable en une seule commande (`docker compose up -d`).

---

### 2. Pourquoi les volumes sont essentiels ? *(p. 166)*

**Réponse :**

Sans volume nommé (`pgdata:/var/lib/postgresql/data`), toutes les tables et données stockées dans PostgreSQL seraient détruites dès un `docker compose down`. Le volume nommé stocke les fichiers sur l'hôte en dehors du conteneur et survit aux redémarrages et recréations (prouvé dans ce lab avec la table `test`).

---

## Notions clés pour l'oral

- **Résolution DNS interne** : sur le réseau `appnet`, chaque conteneur joint les autres par leur nom de service (`DB_HOST=db`, `http://api:5000`) sans exposer le port de la base sur l'hôte.
- **`docker compose stop` vs `down` vs `down --volumes`** : `stop` arrête les conteneurs en les gardant ; `down` supprime conteneurs et réseau mais **conserve** les volumes nommés (`pgdata`) ; `down --volumes` supprime aussi les volumes (perte de données).
- **`depends_on` + `healthcheck`** : `depends_on` seul n'attend que le démarrage du processus ; ajouter `condition: service_healthy` garantit que PostgreSQL est réellement prêt avant de lancer l'API.
- **Limites du scaling (`--scale`)** : un port hôte fixe (`8080:80`) ne peut pas être bindé par 3 conteneurs simultanément ; en production, on place un reverse proxy (Nginx/Traefik) ou on utilise Kubernetes.
