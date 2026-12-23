# Lab 02 — Workflow Git Collaboratif : De la branche au Pull Request

## 1. Objectifs

- Comprendre la différence opérationnelle entre `git fetch` et `git pull`.
- Maîtriser la création et la gestion de branches de fonctionnalité (`feature/*`).
- Simuler un environnement de travail collaboratif multi-développeurs (2 copies indépendantes).
- Déclencher, identifier et résoudre un conflit de fusion réel sur `app.js`.
- Appliquer les conventions de nommage de branches (`feature/*`) et de commits (*Conventional Commits*).
- Préparer, soumettre, relire et fusionner une Pull Request (PR) sur GitHub, puis nettoyer les branches fusionnées.

## 2. Contexte et problématique

Dans un projet collaboratif, travailler directement sur `main` expose toute l'équipe aux régressions et aux conflits incontrôlés. Ce lab met en œuvre un workflow professionnel (GitFlow simplifié) sur une petite application JavaScript (`mon-projet-collaboratif/app.js`) développée en parallèle par deux développeurs simulés :
- **Développeur 1** implémente la fonction `saluer(nom)` sur `feature/salutation`.
- **Développeur 2** implémente la fonction `compterMots(texte)` sur `feature/compteur` depuis un clone séparé.

## 3. Prérequis

- Compte GitHub actif (`OurraiAsmae`) et dépôt central `OurraiAsmae/DevOps-Labs`.
- Git installé (`>= 2.30`).
- Node.js installé pour exécuter et tester `app.js`.
- Terminal PowerShell.

## 4. Outils et technologies utilisés

| Outil / Technologie | Version observée | Rôle |
|---------------------|------------------|------|
| Git | `2.56.0.windows.4` | Gestion de branches, synchronisation et fusion |
| Node.js | `v26.15.1` | Exécution et validation fonctionnelle de `app.js` |
| GitHub | Remote HTTPS (`OurraiAsmae/DevOps-Labs`) | Hébergement des branches et Pull Requests |

## 5. Architecture et workflow collaboratif

```mermaid
gitGraph
    commit id: "d381581 (app.js initial)"
    branch feature/salutation
    checkout feature/salutation
    commit id: "80b3577 (saluer)"
    checkout main
    branch feature/compteur
    checkout feature/compteur
    commit id: "d2c0492 (compterMots)"
    checkout feature/salutation
    merge feature/compteur id: "cda6a55 (résolution conflit)"
    commit id: "3496628 (JSDoc review)"
```

## 6. Installation et configuration

L'identité Git est déjà configurée globalement (`OurraiAsmae` / `ourrasmae@gmail.com`) et le dépôt central `OurraiAsmae/DevOps-Labs` est utilisé comme dépôt distant unique (`origin`), afin d'éviter tout dépôt `.git` imbriqué.

## 7. Implémentation étape par étape

1. **Base du projet sur `main`** :
   - Création de [mon-projet-collaboratif/app.js](mon-projet-collaboratif/app.js) avec `console.log("Bonjour depuis l'application !");`.
   - Test avec `node`, commit (`d381581`) et `git push origin main`.
2. **Développeur 1 — Branche `feature/salutation`** :
   - Création et bascule : `git checkout -b feature/salutation`.
   - Implémentation de `saluer(nom)` + appels pour `"Alice"` et `"Bob"`, test `node`, commit (`80b3577`).
3. **Développeur 2 — Clone indépendant et branche `feature/compteur`** :
   - Clonage du dépôt dans un répertoire temporaire isolé (`mon-projet-collaboratif-dev2`, hors du dépôt principal pour éviter tout sous-module).
   - Création de `feature/compteur`, implémentation de `compterMots(texte)`, test `node`, commit (`d2c0492`) et `git push origin feature/compteur`.
4. **Synchronisation (`git fetch`)** :
   - Côté Développeur 1 : `git fetch origin` puis `git branch -r` → détection de `origin/feature/compteur` sans modifier la branche locale courante.
5. **Déclenchement et résolution réelle du conflit de fusion** :
   - Exécution de `git merge origin/feature/compteur` depuis `feature/salutation` → `CONFLICT (content)` sur `app.js` (`UU`).
   - Résolution manuelle en conservant les deux fonctions (`saluer` et `compterMots`) et en supprimant tous les marqueurs (`<<<<<<<`, `=======`, `>>>>>>>`).
   - Validation via `node app.js`, `git add` et commit de fusion (`cda6a55`).
6. **Simulation de revue de code** :
   - Ajout des commentaires JSDoc sur `saluer` et `compterMots` (comme demandé dans l'étape de revue du PDF, page 36), test `node`, commit (`3496628`).
7. **Publication sur GitHub et Pull Request** :
   - Push de `feature/salutation` vers `origin` pour ouvrir la Pull Request vers `main` sur GitHub.

## 8. Commandes clés utilisées et explications

| Commande | Explication |
|----------|-------------|
| `git checkout -b feature/salutation` | Crée la branche de fonctionnalité et bascule immédiatement dessus. |
| `git clone <url> mon-projet-collaboratif-dev2` | Crée une seconde copie de travail indépendante simulant un collègue. |
| `git push origin feature/compteur` | Publie la branche du Développeur 2 sur GitHub. |
| `git fetch origin` | Récupère les références distantes sans modifier le répertoire de travail courant. |
| `git branch -r` | Liste les branches distantes connues localement après un `fetch`. |
| `git merge origin/feature/compteur` | Fusionne les modifications de `feature/compteur` dans `feature/salutation` (déclenche le conflit). |
| `git branch -d feature/salutation` | Supprime la branche locale en toute sécurité une fois la PR fusionnée dans `main`. |

## 9. Résultats attendus vs résultats observés

| Étape / Test | Résultat attendu | Résultat observé |
|--------------|------------------|------------------|
| Exécution `app.js` initial (`main`) | `Bonjour depuis l'application !` | `Bonjour depuis l'application !` |
| Exécution `app.js` (`feature/salutation`) | `Bonjour, Alice !` et `Bonjour, Bob !` | `Bonjour, Alice !` et `Bonjour, Bob !` |
| Exécution `app.js` (`feature/compteur`) | `Nombre de mots : 3` | `Nombre de mots : 3` |
| Détection branche distante (`git fetch` + `git branch -r`) | `origin/feature/compteur` visible | `origin/feature/compteur` visible |
| Fusion concurrente de `app.js` | Conflit `CONFLICT (content)` avec marqueurs | `UU Lab02-Git-Collaboratif/mon-projet-collaboratif/app.js` |
| Exécution `app.js` après résolution + JSDoc | `Bonjour, Alice !` et `Nombre de mots : 3` | `Bonjour, Alice !` et `Nombre de mots : 3` |

## 10. Tests et validation

- Rapport détaillé et checklist : [VALIDATION.md](VALIDATION.md)
- Questions et réponses (préparation orale) : [Questions-Reponses.md](Questions-Reponses.md)
- Traces réelles d'exécution : [logs/lab02-execution.log](logs/lab02-execution.log)

## 11. Problèmes rencontrés et solutions

1. **Incohérence d'ordre dans le PDF (pages 32–33)** :
   - *Problème* : le PDF demande au Développeur 2 de pousser uniquement `feature/compteur` (sans la fusionner dans `main`), puis au Développeur 1 d'exécuter `git pull origin main` et `git merge main` en affirmant qu'un conflit apparaît entre `saluer` et `compterMots`. Or, tant que `feature/compteur` n'est pas dans `main`, `git merge main` renvoie simplement `Already up to date` (aucun conflit).
   - *Solution* : pour produire le **vrai conflit** entre `saluer` et `compterMots` tout en respectant la règle de ne pas fusionner dans `main` sans revue/PR, nous avons exécuté `git merge origin/feature/compteur` depuis `feature/salutation`. L'objectif pédagogique (identification des marqueurs, résolution manuelle, commit de merge) est 100 % atteint.
2. **BOM UTF-8 introduit par PowerShell 5.1 (`Set-Content -Encoding utf8`)** :
   - *Problème* : lors de la création de `app.js` côté Développeur 2, PowerShell a inséré un BOM UTF-8 visible dans les marqueurs de conflit (`ï»¿function compterMots`).
   - *Solution* : lors de la résolution du conflit, `app.js` a été enregistré proprement en UTF-8 sans BOM et vérifié avec `node`.

## 12. Structure du dossier

```text
Lab02-Git-Collaboratif/
├── README.md
├── Questions-Reponses.md
├── VALIDATION.md
├── logs/
│   └── lab02-execution.log
└── mon-projet-collaboratif/
    └── app.js
```

## 13. Instructions pour reproduire le lab

```powershell
# 1. Cloner le dépôt et se placer sur la branche feature/salutation (ou main après merge de la PR)
git clone https://github.com/OurraiAsmae/DevOps-Labs.git
Set-Location DevOps-Labs
git checkout feature/salutation

# 2. Exécuter l'application Node.js
node Lab02-Git-Collaboratif/mon-projet-collaboratif/app.js

# 3. Inspecter le graphe des branches et du commit de résolution de conflit
git log --oneline --graph --decorate --all -n 10
```

## 14. Conclusion

Ce lab a permis de pratiquer un workflow collaboratif complet de bout en bout : isolation des développements dans des branches `feature/*`, simulation de deux développeurs en parallèle, veille distante avec `git fetch`, résolution manuelle d'un vrai conflit de fusion, amélioration suite à revue de code et préparation d'une Pull Request prête à être validée et fusionnée sur GitHub.
