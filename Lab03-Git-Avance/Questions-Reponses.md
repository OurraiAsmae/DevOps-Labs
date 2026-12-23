# Lab 03 — Lab Git Avancé : Branches, Merge, Résolution de Conflits et Pull Requests

> **Note de transparence :** La section du Lab 3 dans `devops_Lab_Instructions.pdf` (pages 40 à 52) ne contient pas de liste de questions numérotées (`Q1..Qn`). Elle s'articule autour d'un atelier guidé (`git-advanced-lab`) et d'un exercice final autonome (`my-git-lab`). Les points ci-dessous synthétisent les **notions clés du Lab 3 à maîtriser pour l'oral** (clairement distinguées de questions numérotées du PDF).

---

## Notions clés pour l'oral (synthèse du Lab 3)

### 1. Rôle des branches permanentes `main` et `develop`

- **`main`** : branche de production, toujours stable et déployable. On n'y commite jamais directement : on y livre via Pull Request depuis `develop` (ou un `hotfix/*`).
- **`develop`** : branche d'intégration continue où convergent les branches de fonctionnalité (`feature-*`). C'est sur `develop` que l'on intègre, résout les conflits et exécute les tests avant livraison sur `main`.

---

### 2. Différence entre merge *fast-forward* et `git merge --no-ff`

- **Fast-forward (par défaut si aucun commit n'a été ajouté sur la branche cible)** : Git avance simplement le pointeur `develop` vers le dernier commit de `feature-A` sans créer de commit de fusion. On perd alors visuellement la trace qu'une branche séparée a existé.
- **Non-fast-forward (`git merge --no-ff feature-A`)** : force la création d'un **commit de merge à deux parents**, même si un *fast-forward* était possible. Cela conserve une « boucle » claire dans `git log --graph` et facilite l'audit ou le `git revert -m 1` d'une fonctionnalité complète.

**Résultat observé :**

Commit `f44f64f` (`merge(lab03): intégration de feature-A`) et commit `fb1da16` (`merge(lab03): intégration de feat-hello dans develop`).

---

### 3. Différence entre `CONFLICT (add/add)` et `CONFLICT (content)`

- **`CONFLICT (add/add)`** (`AA` dans `git status -s`) : deux branches ont créé indépendamment un fichier portant le **même nom** avec des contenus différents (observé sur `git-advanced-lab/greetA.sh` entre `feature-A` et `feature-B`).
- **`CONFLICT (content)`** (`UU` dans `git status -s`) : un fichier déjà existant dans l'ancêtre commun a été modifié aux mêmes lignes par les deux branches (observé sur `my-git-lab/hello.sh` entre `feat-hello` et `feat-goodbye`).

Dans les deux cas, la résolution suit le même cycle : inspection des marqueurs (`<<<<<<<`, `=======`, `>>>>>>>`), édition pour fusionner proprement la logique, tests locaux, puis `git add <fichier>` et `git commit`.

---

### 4. Rôle de `git mergetool` et `git merge --abort`

- **`git mergetool`** : lance un outil de fusion graphique (ex. `meld`, `vimdiff`, VS Code) présentant 3 versions : **BASE** (ancêtre commun), **LOCAL** (`HEAD` / branche courante) et **REMOTE** (branche entrante), puis met automatiquement le fichier résolu dans l'index.
- **`git merge --abort`** : annule immédiatement une fusion bloquée sur un conflit et restaure le répertoire de travail exactement dans l'état antérieur au `git merge`.

---

### 5. Gestion des permissions exécutables (`chmod +x`) et des fins de ligne (`LF`) dans Git

- Git stocke le bit d'exécution dans le mode du fichier (`100644` pour un fichier normal, `100755` pour un exécutable). Sous Windows, on enregistre explicitement ce bit avec :
  ```bash
  git update-index --chmod=+x script.sh
  ```
- Pour éviter que `core.autocrlf=true` sous Windows ne casse les scripts Bash (`\r`), on configure `*.sh text eol=lf` dans `.gitattributes`.

---

### 6. Intérêt de `git diff develop..feature-B` avant un merge

Exécuter `git diff develop..feature-B` avant de fusionner permet d'anticiper les zones modifiées en commun entre les deux branches et de repérer à l'avance un conflit probable avant même de lancer `git merge`.
