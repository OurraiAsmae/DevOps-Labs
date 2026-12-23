# Lab 02 — Workflow Git Collaboratif : De la branche au Pull Request

> **Note de transparence :** Contrairement au Lab 1 (qui comporte une section `Exercices (Q1…Q29)`), la section du Lab 2 dans `devops_Lab_Instructions.pdf` (pages 23 à 40) ne contient pas de liste de questions numérotées. Ci-dessous figurent d'abord les **questions originales posées dans le texte du PDF**, suivies d'une section distincte résumant les **notions clés pour l'oral**.

---

## Questions présentes dans le texte du PDF

### 1. Pourquoi utiliser des branches ? *(p. 27)*

**Réponse :**

Travailler directement sur la branche principale `main` est risqué : toute erreur, fonctionnalité incomplète ou régression impacte immédiatement toute l'équipe et compromet la stabilité du code déployable. Les branches permettent d'isoler chaque nouvelle fonctionnalité (`feature/*`) ou correction (`fix/*`, `hotfix/*`) dans un espace indépendant jusqu'à ce qu'elle soit testée, relue (Code Review) et prête à être intégrée.

Techniquement, une branche Git n'est qu'un simple **pointeur léger vers un commit** : créer une branche ne duplique pas les fichiers et ne coûte quasiment aucune ressource.

**Commande ou exemple :**

```bash
git checkout -b feature/salutation
git branch
```

---

### 2. Le Développeur 2 a poussé une nouvelle branche sur GitHub. Comment le savoir ? Comment récupérer ses changements ? *(p. 31)*

**Réponse :**

Parce que Git est décentralisé, le dépôt local du Développeur 1 ne connaît pas automatiquement ce qui a été poussé par un collègue sur GitHub.

- **Pour le savoir sans risque (`git fetch`)** : on exécute `git fetch origin`, qui télécharge les nouvelles références distantes (`branches`, `tags`) et les objets Git sans modifier la branche locale ni le répertoire de travail. On liste ensuite les branches distantes avec `git branch -r`.
- **Pour récupérer et intégrer les changements (`git pull` ou `git merge`)** : `git pull` équivaut à `git fetch` suivi de `git merge` dans la branche courante. On peut aussi rester prudent en faisant `git fetch origin` puis un `git merge origin/<branche>` explicite.

**Commande ou exemple :**

```bash
git fetch origin
git branch -r
# Intégration contrôlée :
git merge origin/feature/compteur
```

**Résultat observé :**

```text
From https://github.com/OurraiAsmae/DevOps-Labs
 * [new branch]      feature/compteur -> origin/feature/compteur
```

---

## Notions clés pour l'oral (compléments hors questions explicites du PDF)

### A. Différence entre `git fetch` et `git pull`

- **`git fetch`** : opération **sûre** (lecture seule sur le répertoire de travail). Met à jour les références distantes (`origin/*`) pour inspecter ce qui a changé sur GitHub.
- **`git pull`** : exécute `git fetch` + `git merge` automatiquement dans la branche active. Peut immédiatement déclencher des conflits si la branche locale a divergé.

### B. Résolution d'un conflit de fusion

Un conflit survient lorsque deux branches modifient les mêmes lignes d'un fichier. Git interrompt la fusion (`UU <fichier>`) et insère trois marqueurs :
- `<<<<<<< HEAD` : version de la branche courante.
- `=======` : séparateur.
- `>>>>>>> <branche_fusionnée>` : version entrante.

Pour résoudre : éditer le fichier afin de conserver le code souhaité, supprimer **tous** les marqueurs, tester le code (`node app.js`), puis valider avec `git add <fichier>` et `git commit`.

### C. Les trois stratégies de fusion d'une Pull Request sur GitHub

| Stratégie | Effet sur l'historique de `main` | Cas d'usage |
|-----------|----------------------------------|-------------|
| **Create a merge commit** | Conserve tous les commits de la branche + crée un commit de fusion à 2 parents. | Transparence et traçabilité complète (méthode choisie dans ce lab). |
| **Squash and merge** | Regroupe tous les commits de la branche en un seul commit propre sur `main`. | Historique linéaire et concis (élimine les commits intermédiaires). |
| **Rebase and merge** | Réapplique les commits un par un au sommet de `main` sans commit de merge. | Historique strictement linéaire (à utiliser avec précaution). |

### D. Conventions de nommage et nettoyage

- **Branches** : `type/description-courte` (ex. `feature/salutation`, `fix/null-pointer`, `hotfix/critical-bug`).
- **Commits (*Conventional Commits*)** : `type(scope): description courte` (`feat`, `fix`, `docs`, `style`, `refactor`, `test`, `chore`, `merge`).
- **Nettoyage post-merge** : supprimer la branche sur GitHub (*Delete branch*), puis localement avec `git branch -d <branche>` (sécurisé : refuse si non fusionnée, contrairement à `-D`).
