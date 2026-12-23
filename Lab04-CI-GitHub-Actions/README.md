# Lab 04 — Maîtriser l'Intégration Continue avec GitHub Actions

## 1. Objectifs

- Comprendre le rôle de **GitHub Actions** dans le cycle de vie DevOps et l'Intégration Continue (CI).
- Structurer le dossier `.github/workflows/` et écrire un fichier de workflow YAML valide.
- Configurer les événements déclencheurs (`push`, `pull_request`, `workflow_dispatch`) et le filtrage par chemins (`paths`).
- Comprendre et orchestrer les **jobs**, **steps** et **actions** (`actions/checkout@v4`, `actions/setup-node@v4`).
- Optimiser l'installation des dépendances avec le cache `npm` et exécuter automatiquement les tests unitaires Node.js (`npm test`).

## 2. Contexte et problématique

L'Intégration Continue (CI) consiste à vérifier automatiquement le code à chaque `push` ou `pull_request` afin de détecter les erreurs de syntaxe et les régressions au plus tôt. Dans ce lab, nous mettons en place un pipeline CI complet pour une application Node.js simple (`ci-lab-nodejs`) exposant deux opérations mathématiques (`add` et `multiply`) accompagnées de leurs tests unitaires (`index.test.js`).

## 3. Prérequis

- Compte GitHub actif (`OurraiAsmae`) et dépôt central `OurraiAsmae/DevOps-Labs`.
- Git installé localement (`2.56.0.windows.4`).
- Node.js installé localement (`>= 18` ; `v26.15.1` dans notre environnement).

## 4. Outils et technologies utilisés

| Outil / Technologie | Version observée | Rôle |
|---------------------|------------------|------|
| Node.js / npm | `v26.15.1` / `11.21.3` (local) — Node `20` (CI) | Exécution de l'application et des tests (`node --test`) |
| GitHub Actions | `ubuntu-latest` runner | Exécution automatisée du pipeline CI |
| `actions/checkout` | `@v4` | Clonage du dépôt sur le runner vierge |
| `actions/setup-node` | `@v4` | Installation de Node.js et mise en cache `npm` |

## 5. Architecture du pipeline CI

```mermaid
flowchart LR
    EVT["Événement GitHub<br/>(push / pull_request / workflow_dispatch)"] --> CHK["1. actions/checkout@v4<br/>Clonage du dépôt"]
    CHK --> NODE["2. actions/setup-node@v4<br/>Node.js 20 + cache npm"]
    NODE --> VER["3. Vérification versions<br/>node & npm"]
    VER --> INST["4. npm install<br/>Installation dépendances"]
    INST --> LINT["5. node --check<br/>Vérification syntaxe"]
    LINT --> TEST["6. npm test<br/>node --test (index.test.js)"]
```

## 6. Installation et configuration

- L'application Node.js se trouve dans [ci-lab-nodejs/](ci-lab-nodejs/) (`package.json`, `package-lock.json`, `index.js`, `index.test.js`).
- Le workflow GitHub Actions est placé à la racine du dépôt central dans [.github/workflows/lab04-ci.yml](../.github/workflows/lab04-ci.yml) (obligatoire pour que GitHub Actions le détecte automatiquement).

## 7. Implémentation étape par étape

1. **Création de l'application Node.js** :
   - [package.json](ci-lab-nodejs/package.json) avec `"test": "node --test"`.
   - [index.js](ci-lab-nodejs/index.js) exportant `add(a, b)` et `multiply(a, b)`.
   - [index.test.js](ci-lab-nodejs/index.test.js) vérifiant `add(2, 3) === 5` et `multiply(4, 5) === 20` via `assert.strictEqual`.
2. **Génération du lockfile** : `npm install --package-lock-only` pour créer `package-lock.json` (indispensable au fonctionnement de `cache: 'npm'` dans `actions/setup-node@v4`).
3. **Validation locale** : `node --check index.js`, `node --check index.test.js` et `npm test`.
4. **Création du workflow CI** : [.github/workflows/lab04-ci.yml](../.github/workflows/lab04-ci.yml) configuré avec :
   - Déclencheurs : `push` et `pull_request` sur `main` (filtrés par `paths` sur `Lab04-CI-GitHub-Actions/**` et le fichier workflow) + `workflow_dispatch` (déclenchement manuel).
   - `defaults.run.working-directory: Lab04-CI-GitHub-Actions/ci-lab-nodejs`.
   - Steps : checkout, setup-node (v20 + cache npm), vérification versions, `npm install`, contrôle syntaxique `node --check` et `npm test`.

## 8. Commandes clés utilisées et explications

| Commande / Clé YAML | Rôle |
|---------------------|------|
| `npm install --package-lock-only` | Génère `package-lock.json` sans installer de modules superflus, permettant le cache npm en CI. |
| `node --check index.js` | Vérifie la syntaxe JavaScript sans exécuter le fichier. |
| `npm test` (`node --test`) | Lance le runner de tests natif de Node.js sur `index.test.js`. |
| `uses: actions/checkout@v4` | Clone le code du dépôt dans `$GITHUB_WORKSPACE` sur le runner. |
| `uses: actions/setup-node@v4` | Installe la version demandée de Node.js et active le cache npm. |
| `workflow_dispatch:` | Autorise le lancement manuel du pipeline depuis l'onglet **Actions** de GitHub. |

## 9. Résultats attendus vs résultats observés

| Vérification | Résultat attendu | Résultat observé |
|--------------|------------------|------------------|
| `node --check index.js` & `index.test.js` | Aucune erreur (exit code 0) | Exit code 0 |
| `npm test` (local) | `Tous les tests ont réussi !` + `pass 1`, `fail 0` | `Tous les tests ont réussi !`, `✔ index.test.js`, `pass 1`, `fail 0` |
| Génération `package-lock.json` | Fichier généré sans vulnérabilité | `up to date, audited 1 package`, `0 vulnerabilities` |
| Exécution GitHub Actions (après push) | Job `build` vert dans l'onglet Actions | À vérifier dans l'onglet **Actions** après le `git push` |

## 10. Tests et validation

- Checklist et tableau des tests : [VALIDATION.md](VALIDATION.md)
- Questions et réponses : [Questions-Reponses.md](Questions-Reponses.md)
- Traces réelles : [logs/lab04-execution.log](logs/lab04-execution.log)

## 11. Problèmes rencontrés et solutions

1. **`cache: 'npm'` sans `package-lock.json` dans le PDF (pages 66–70)** :
   - *Problème* : `actions/setup-node@v4` avec `cache: 'npm'` échoue si aucun `package-lock.json` n'est présent (ou si celui-ci n'est pas à la racine dans un monorepo).
   - *Solution* : génération de `Lab04-CI-GitHub-Actions/ci-lab-nodejs/package-lock.json` et ajout de `cache-dependency-path: 'Lab04-CI-GitHub-Actions/ci-lab-nodejs/package-lock.json'`.
2. **Adaptation au monorepo `DevOps-Labs`** :
   - *Solution* : placement du workflow dans `.github/workflows/lab04-ci.yml` avec `defaults.run.working-directory` et filtrage `paths:` pour que le pipeline CI ne se déclenche que sur les modifications du Lab 4 (ou manuellement via `workflow_dispatch`).
3. **Version Node.js en CI** :
   - *Adaptation* : utilisation de `node-version: '20'` (LTS active, conforme au prérequis « version 18 ou supérieure » du PDF p. 52).

## 12. Structure du lab

```text
.github/
└── workflows/
    └── lab04-ci.yml
Lab04-CI-GitHub-Actions/
├── README.md
├── Questions-Reponses.md
├── VALIDATION.md
├── logs/
│   └── lab04-execution.log
└── ci-lab-nodejs/
    ├── package.json
    ├── package-lock.json
    ├── index.js
    └── index.test.js
```

## 13. Instructions pour reproduire le lab

```powershell
Set-Location Lab04-CI-GitHub-Actions/ci-lab-nodejs
npm install
node --check index.js
node --check index.test.js
npm test
```

## 14. Conclusion

Le pipeline d'Intégration Continue du Lab 4 est en place, testé localement et intégré proprement dans le monorepo `DevOps-Labs`. Chaque modification de `Lab04-CI-GitHub-Actions/` sur `main` ou via Pull Request déclenche automatiquement le contrôle syntaxique et les tests unitaires sur un runner Ubuntu de GitHub Actions.
