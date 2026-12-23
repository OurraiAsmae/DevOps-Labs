# Lab 09 — Maîtriser la création d'images Docker avec Dockerfile

> **Note de transparence :** La section du Lab 9 dans `devops_Lab_Instructions.pdf` (pages 136 à 154) ne contient pas de liste de questions numérotées (`Q1..Qn`). Ci-dessous figurent les **questions originales posées dans les titres du PDF**, suivies d'une section distincte de **notions clés pour l'oral**.

---

## Questions présentes dans le texte du PDF

### 1. Qu'est-ce qu'un Dockerfile ? *(p. 139)*

**Réponse :**

Un `Dockerfile` est un fichier texte (sans extension) décrivant étape par étape la « recette » de construction d'une image Docker. Chaque instruction (`FROM`, `WORKDIR`, `COPY`, `RUN`, `ENV`, `EXPOSE`, `CMD`) est exécutée séquentiellement et crée une **couche immuable** pouvant être mise en cache par Docker.

---

### 2. Pourquoi utiliser un Dockerfile ? *(p. 139)*

**Réponse :**

- **Reproductibilité** : garantit la construction d'une image identique sur n'importe quel poste ou serveur CI/CD.
- **Versioning** : le `Dockerfile` se versionne dans Git au même titre que le code source.
- **Optimisation** : contrôle fin des dépendances, de la taille et de la sécurité de l'image.
- **Documentation vivante** : décrit de manière exécutable l'environnement requis par l'application.

---

### 3. Comment fonctionne le cache Docker ? *(p. 149)*

**Réponse :**

Pour chaque instruction du `Dockerfile`, Docker calcule une empreinte (hash) basée sur l'instruction elle-même et le contenu des fichiers concernés (pour `COPY`/`ADD`). Si une couche avec le même hash existe déjà dans le cache local, Docker la réutilise instantanément (`CACHED`). Dès qu'une couche change, elle et **toutes les couches suivantes** sont reconstruites.

C'est pourquoi on place `COPY requirements.txt .` et `RUN pip install ...` **avant** `COPY . .` : modifier `application.py` n'invalide pas la couche `pip install` (vérifié dans ce lab : rebuild `v1.1` en **1,2 s**).

---

### 4. Pourquoi utiliser `.dockerignore` ? *(p. 150)*

**Réponse :**

- **Réduire la taille de l'image** en empêchant la copie de fichiers inutiles (`__pycache__`, `venv/`, `tests/`, `*.md`).
- **Améliorer la sécurité** en évitant d'embarquer accidentellement `.env`, des clés privées ou `.git/`.
- **Accélérer le build** en réduisant la taille du contexte envoyé au daemon Docker (ici seulement `487B`).
- **Préserver le cache** en évitant que la modification d'un fichier de documentation ou temporaire n'invalide `COPY . .`.

---

## Notions clés pour l'oral (compléments hors questions explicites du PDF)

### A. `EXPOSE` vs `-p` (`docker run`)
`EXPOSE 5000` dans le `Dockerfile` est purement **documentaire** : il indique le port sur lequel écoute l'application, mais ne publie pas le port sur la machine hôte. Il faut toujours ajouter `-p 8080:5000` lors du `docker run` pour rendre le service accessible depuis l'hôte.

### B. `CMD` vs `ENTRYPOINT`
- **`CMD ["python", "application.py"]`** : définit la commande par défaut au démarrage, facilement surchargeable en passant une commande après le nom de l'image dans `docker run`.
- **`ENTRYPOINT`** : fixe l'exécutable principal du conteneur (les arguments passés à `docker run` s'y ajoutent).

### C. Multi-stage builds
Technique consistant à utiliser plusieurs instructions `FROM` dans un même `Dockerfile` (ex. `FROM golang:1.21 AS builder` pour compiler, puis `FROM alpine:latest` avec `COPY --from=builder` pour l'image finale), afin de livrer des images de production minuscules sans compilateurs ni outils de build.
