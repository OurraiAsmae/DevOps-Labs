# Lab 08 — Lab d’introduction à Docker : création, exécution et gestion des conteneurs

> **Note de transparence :** La section du Lab 8 dans `devops_Lab_Instructions.pdf` (pages 123 à 136) ne contient pas de liste de questions numérotées (`Q1..Qn`). Ci-dessous figurent les **questions originales présentes dans les titres du PDF**, suivies d'une section distincte de **notions clés pour l'oral**.

---

## Questions présentes dans le texte du PDF

### 1. Pourquoi la distinction entre image et conteneur est-elle importante ? *(p. 126)*

**Réponse :**

- Une **image Docker** est un **artefact immuable** en lecture seule composé de couches (*layers*).
- Un **conteneur** est une **instance exécutable** de cette image, dotée de sa propre couche fine en lecture-écriture, de son réseau et de ses processus (PID 1).

Comprendre cette distinction évite de croire qu'une modification faite dans un conteneur met à jour l'image : dès que le conteneur est supprimé, ses modifications locales disparaissent. Pour rendre un changement permanent, il faut soit **reconstruire l'image** via un `Dockerfile`, soit **persister les données dans un volume**.

---

### 2. Pourquoi les volumes ? *(p. 133)*

**Réponse :**

Parce que les conteneurs sont **éphémères** : leur système de fichiers en lecture-écriture est détruit avec le conteneur (`docker rm`). Un **volume** dissocie le cycle de vie des données de celui du conteneur, permettant de :
- conserver les données lors des redémarrages, mises à jour ou recréations de conteneurs (prouvé dans ce lab avec `lab08-volume`) ;
- partager des fichiers entre plusieurs conteneurs ou entre l'hôte et le conteneur (*bind mount*).

---

## Notions clés pour l'oral (compléments hors questions explicites du PDF)

### A. Différence entre `docker run -it` et `docker run -d`
- **`-it`** (interactif + pseudo-TTY) : attache le terminal au conteneur, utile pour ouvrir un shell (`bash` ou `sh` sur Alpine) et explorer/déboguer.
- **`-d`** (*detached*) : lance le conteneur en arrière-plan et rend immédiatement la main au terminal, idéal pour les serveurs (`nginx`, bases de données).

### B. Différence entre volume nommé et bind mount
- **Volume nommé** (`-v lab08-volume:/usr/share/nginx/html`) : géré directement par Docker dans son répertoire interne, portable, recommandé en production.
- **Bind mount** (`-v /chemin/hote:/chemin/conteneur`) : monte directement un dossier de la machine hôte, très pratique en développement local pour voir les modifications en temps réel.

### C. Différence entre `docker stop` et `docker kill` (et `docker rm -f`)
- `docker stop` envoie **`SIGTERM`** (arrêt propre) puis **`SIGKILL`** après 10 secondes si le processus ne s'est pas arrêté.
- `docker rm` ne supprime qu'un conteneur arrêté ; `docker rm -f` force l'arrêt puis la suppression.
- `docker rmi` supprime une image uniquement si aucun conteneur (même arrêté) ne la référence.
