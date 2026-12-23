# Lab 05 — Maîtriser le CI/CD avec GitHub Actions : Du Code au Déploiement

## 1. Objectifs

- Distinguer **Intégration Continue (CI)**, **Livraison Continue (Continuous Delivery)** et **Déploiement Continu (Continuous Deployment)**.
- Concevoir un pipeline GitHub Actions multi-jobs (`build` → `test` → `deploy`) orchestré par `needs:`.
- Partager des fichiers entre jobs via les **artefacts** (`actions/upload-artifact@v4` et `actions/download-artifact@v4`).
- Manipuler des **Secrets GitHub** (`DEPLOY_TOKEN`) en toute sécurité via le bloc `env:`.
- Conditionner le déploiement à la branche `main` et à l'événement `push` (pas sur les Pull Requests).
- Tester la détection d'erreur par le pipeline (simulation d'un bug sur `/health` puis correction).

## 2. Contexte et problématique

Ce lab met en place une chaîne CI/CD complète pour une API REST minimaliste en **Node.js / Express.js** (`ci-cd-lab`) exposant deux endpoints (`GET /` et `GET /health`), validée par des tests automatisés **Jest + Supertest**, puis déployée de manière simulée uniquement lorsque tous les tests passent sur `main`.

## 3. Prérequis

- Compte GitHub actif (`OurraiAsmae`) et dépôt central `OurraiAsmae/DevOps-Labs`.
- Node.js (`>= 18` ; `v26.15.1` en local, `20` en CI) et npm (`11.21.3`).
- Git (`2.56.0.windows.4`).

## 4. Outils et technologies utilisés

| Outil / Technologie | Version | Rôle |
|---------------------|---------|------|
| Express.js | `^4.21.2` | API REST cible (`GET /` et `GET /health`) |
| Jest & Supertest | `^29.7.0` / `^7.0.0` | Tests unitaires et tests HTTP d'intégration |
| GitHub Actions | `ubuntu-latest` | Orchestration CI/CD multi-jobs |
| `actions/upload-artifact` & `download-artifact` | `@v4` | Partage de l'artefact `lab05-build-info` entre `build` et `test` |

## 5. Architecture du pipeline CI/CD

```mermaid
flowchart LR
    EVT["push (main) / pull_request (toutes branches)<br/>/ workflow_dispatch"] --> BUILD["Job 1 : build<br/>npm ci + node --check<br/>+ upload lab05-build-info"]
    BUILD -->|"needs: build"| TEST["Job 2 : test<br/>download lab05-build-info<br/>+ npm test (Jest)<br/>+ vérif secret DEPLOY_TOKEN"]
    TEST -->|"needs: test<br/>if: main && push"| DEPLOY["Job 3 : deploy<br/>Déploiement simulé<br/>+ version.txt"]
```

## 6. Installation et configuration

- Application Express dans [ci-cd-lab/](ci-cd-lab/) (`package.json`, `package-lock.json`, `app.js`, `tests/app.test.js`).
- Workflow CI/CD dans [.github/workflows/lab05-cicd.yml](../.github/workflows/lab05-cicd.yml).
- *(Optionnel sur GitHub)* Création du secret `DEPLOY_TOKEN` dans **Settings → Secrets and variables → Actions → New repository secret**.

## 7. Implémentation étape par étape

1. **Application Express.js** :
   - [app.js](ci-cd-lab/app.js) : `GET /` renvoie `{ "message": "Hello from CI/CD Lab!" }` et `GET /health` renvoie `200 OK`. Le serveur ne démarre que si `require.main === module` pour permettre l'import propre dans Jest.
   - [tests/app.test.js](ci-cd-lab/tests/app.test.js) : tests Supertest vérifiant les statuts HTTP `200` et les réponses exactes des deux routes.
2. **Installation et tests locaux** : `npm install` (0 vulnérabilité), `node --check app.js`, `npm test` (2/2 PASS).
3. **Simulation d'erreur et correction (PDF p. 87–88)** : modification temporaire de `/health` (`'OK'` → `'KO'`), confirmation de l'échec Jest (`Expected: "OK" / Received: "KO"`), puis rétablissement de `'OK'` et retour au vert (2/2 PASS).
4. **Pipeline CI/CD multi-jobs** ([.github/workflows/lab05-cicd.yml](../.github/workflows/lab05-cicd.yml)) :
   - **Déclencheurs (Exercice rapide p. 86)** : `push` uniquement sur `main`, `pull_request` sur toutes les branches (avec filtre `paths` sur le Lab 5), plus `workflow_dispatch`.
   - **Job `build`** : `npm ci`, `node --check app.js`, génération et upload de l'artefact `lab05-build-info` (`build-info.txt`).
   - **Job `test`** (`needs: build`) : téléchargement et affichage de l'artefact, `npm ci`, `npm test`, vérification sécurisée du secret `DEPLOY_TOKEN` via `env:`.
   - **Job `deploy`** (`needs: test`, condition `if: github.ref == 'refs/heads/main' && (github.event_name == 'push' || github.event_name == 'workflow_dispatch')`) : déploiement simulé et génération de `version.txt`.

## 8. Commandes clés utilisées et explications

| Commande / Mot-clé YAML | Explication |
|-------------------------|-------------|
| `npm ci` | Installation propre et déterministe des dépendances à partir de `package-lock.json` (recommandée en CI). |
| `needs: build` / `needs: test` | Enchaîne les jobs séquentiellement ; si un job échoue, les jobs dépendants sont `skipped`. |
| `actions/upload-artifact@v4` | Sauvegarde un fichier généré (`build-info.txt`) pour les jobs suivants ou le téléchargement depuis l'UI GitHub. |
| `actions/download-artifact@v4` | Récupère l'artefact uploadé par un job précédent. |
| `env: DEPLOY_TOKEN: ${{ secrets.DEPLOY_TOKEN }}` | Injecte un secret GitHub chiffré comme variable d'environnement sans l'exposer dans les logs. |

## 9. Résultats attendus vs résultats observés

| Test | Résultat attendu | Résultat observé |
|------|------------------|------------------|
| `node --check app.js` | Exit code 0 | Exit code 0 |
| `npm test` (nominal) | 2 tests passés (`GET /`, `GET /health`) | `Test Suites: 1 passed`, `Tests: 2 passed, 2 total` |
| `npm test` (bug `'KO'`) | Échec sur `GET /health` (`Expected: "OK"`, `Received: "KO"`) | `FAIL tests/app.test.js` (`1 failed, 1 passed`) |
| `npm test` (après fix `'OK'`) | Retour au vert (2/2) | `PASS tests/app.test.js` (`2 passed, 2 total`) |

## 10. Tests et validation

- Checklist complète : [VALIDATION.md](VALIDATION.md)
- Questions et réponses : [Questions-Reponses.md](Questions-Reponses.md)
- Journal réel d'exécution : [logs/lab05-execution.log](logs/lab05-execution.log)

## 11. Problèmes rencontrés et solutions (corrections du PDF)

1. **Injection des secrets GitHub dans `run:` (PDF p. 82)** :
   - *Problème* : le PDF affirme que `$DEPLOY_TOKEN` est disponible directement dans le shell sans déclaration `env:`. En réalité, GitHub Actions n'expose **jamais** automatiquement les secrets en variables d'environnement.
   - *Solution* : ajout explicite de `env: DEPLOY_TOKEN: ${{ secrets.DEPLOY_TOKEN }}` sur les steps concernées, avec gestion non bloquante tant que le secret optionnel n'est pas encore créé dans GitHub Settings.
2. **Chemins des artefacts en monorepo (PDF p. 84–85)** :
   - *Problème* : `upload-artifact` et `download-artifact` résolvent `path:` depuis la racine du dépôt et non depuis `working-directory`.
   - *Solution* : utilisation des chemins complets `Lab05-CICD-GitHub-Actions/ci-cd-lab/build-info.txt` (upload) et `Lab05-CICD-GitHub-Actions/ci-cd-lab` (download).

## 12. Structure du lab

```text
.github/
└── workflows/
    └── lab05-cicd.yml
Lab05-CICD-GitHub-Actions/
├── README.md
├── Questions-Reponses.md
├── VALIDATION.md
├── logs/
│   └── lab05-execution.log
└── ci-cd-lab/
    ├── app.js
    ├── package.json
    ├── package-lock.json
    └── tests/
        └── app.test.js
```

## 13. Instructions pour reproduire le lab

```powershell
Set-Location Lab05-CICD-GitHub-Actions/ci-cd-lab
npm ci
node --check app.js
npm test
```

## 14. Conclusion

Ce lab a permis de construire un pipeline CI/CD complet et réaliste sous GitHub Actions combinant `npm ci`, vérification syntaxique, tests Jest/Supertest, partage d'artefacts entre jobs, gestion sécurisée des secrets et déploiement conditionnel sur `main`.
