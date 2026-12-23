# Validation du Lab 02 — Workflow Git Collaboratif : De la branche au Pull Request

## Informations GitHub

- **Dépôt GitHub** : https://github.com/OurraiAsmae/DevOps-Labs
- **Branches impliquées** :
  - `main` (base : `d381581`)
  - `feature/compteur` (Développeur 2 : `d2c0492`, poussée sur `origin`)
  - `feature/salutation` (Développeur 1 + résolution de conflit + revue : `3496628` + documentation, poussée sur `origin`)
- **Pull Request à ouvrir/valider par l'utilisateur** : `feature/salutation` → `main`

## Vérification des exigences

- [x] Configuration Git vérifiée (`OurraiAsmae` / `ourrasmae@gmail.com`).
- [x] Fichier initial `mon-projet-collaboratif/app.js` créé, testé avec Node.js et poussé sur `main` (`d381581`).
- [x] Branche `feature/salutation` créée (`git checkout -b`), fonction `saluer(nom)` implémentée, testée et committée (`80b3577`).
- [x] Simulation Développeur 2 réalisée dans un clone indépendant isolé : branche `feature/compteur`, fonction `compterMots(texte)` implémentée, testée, committée (`d2c0492`) et poussée sur GitHub.
- [x] Synchronisation distante vérifiée avec `git fetch origin` et `git branch -r` (`origin/feature/compteur` détectée).
- [x] Conflit de fusion réel déclenché sur `app.js` (`UU`), résolu en conservant les deux fonctions, testé et committé (`cda6a55`).
- [x] Amélioration de revue de code appliquée (commentaires JSDoc ajoutés, commit `3496628`).
- [x] Documentation complète créée (`README.md`, `Questions-Reponses.md`, `VALIDATION.md`, `logs/lab02-execution.log`).
- [x] **Pull Request sur GitHub** : PR #1 (`feature/salutation` → `main`) créée, relue et fusionnée (`ad10f27` — *Merge pull request #1 from OurraiAsmae/feature/salutation*).
- [x] **Nettoyage local post-merge** : retour sur `main`, `git pull origin main` (`d381581..ad10f27`), suppression de la branche locale `feature/salutation` (`git branch -d`), et vérification `node app.js` sur `main` (`Bonjour, Alice !` / `Nombre de mots : 3`).

## Résultats des tests

| Test | Commande exécutée | Résultat attendu | Résultat observé | Statut |
|------|-------------------|------------------|------------------|--------|
| App initiale (`main`) | `node Lab02-Git-Collaboratif/mon-projet-collaboratif/app.js` | `Bonjour depuis l'application !` | `Bonjour depuis l'application !` | PASS |
| Dev 1 (`feature/salutation`) | `node Lab02-Git-Collaboratif/mon-projet-collaboratif/app.js` | `Bonjour, Alice !` et `Bonjour, Bob !` | `Bonjour, Alice !` et `Bonjour, Bob !` | PASS |
| Dev 2 (`feature/compteur`) | `node Lab02-Git-Collaboratif/mon-projet-collaboratif/app.js` | `Nombre de mots : 3` | `Nombre de mots : 3` | PASS |
| Détection branche distante | `git fetch origin` + `git branch -r` | `origin/feature/compteur` listée | `origin/feature/compteur` listée | PASS |
| Déclenchement conflit réel | `git merge origin/feature/compteur` | `CONFLICT (content)` sur `app.js` | `UU Lab02-Git-Collaboratif/mon-projet-collaboratif/app.js` | PASS |
| App après résolution + JSDoc | `node Lab02-Git-Collaboratif/mon-projet-collaboratif/app.js` | `Bonjour, Alice !` et `Nombre de mots : 3` | `Bonjour, Alice !` et `Nombre de mots : 3` | PASS |

## Difficultés rencontrées

- **Ordre des fusions dans le PDF (pages 32–33)** : le PDF décrit un conflit lors de `git merge main` alors que `feature/compteur` n'a pas encore été fusionnée dans `main`. Pour reproduire le conflit réel sans fusionner prématurément dans `main`, la fusion conflictuelle a été exécutée via `git merge origin/feature/compteur` depuis `feature/salutation`.
- **BOM UTF-8 PowerShell** : nettoyé lors de la résolution du conflit dans `app.js`.

## Actions restantes (intervention utilisateur sur GitHub)

1. Ouvrir la Pull Request sur GitHub via :
   https://github.com/OurraiAsmae/DevOps-Labs/compare/main...feature/salutation?expand=1
   - **Base** : `main` ← **Compare** : `feature/salutation`
   - **Titre** : `feat(lab02): ajout de la fonction saluer et intégration collaboratif`
2. Relire les fichiers (`Files changed`), puis cliquer sur **Merge pull request** (**Create a merge commit**) et **Delete branch**.
3. Supprimer également `feature/compteur` sur GitHub si souhaité, puis synchroniser en local :
   ```powershell
   git checkout main
   git pull origin main
   git branch -d feature/salutation
   ```
4. Valider le lab avec `APPROVED LAB 02`.

## Conclusion

**Statut technique : PRÊT POUR PULL REQUEST / REVUE UTILISATEUR.**
Tous les exercices locaux, la simulation multi-développeurs, le conflit réel, la résolution, les tests Node.js et la documentation sont terminés et vérifiés. Seules la création/fusion de la Pull Request sur GitHub et le nettoyage post-merge restent à effectuer par l'utilisateur.
