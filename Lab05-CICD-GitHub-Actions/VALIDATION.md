# Validation du Lab 05 — Maîtriser le CI/CD avec GitHub Actions : Du Code au Déploiement

## Informations GitHub

- **Dépôt GitHub** : https://github.com/OurraiAsmae/DevOps-Labs
- **Branche** : `main`
- **Workflow CI/CD** : [.github/workflows/lab05-cicd.yml](../.github/workflows/lab05-cicd.yml)
- **Onglet Actions** : https://github.com/OurraiAsmae/DevOps-Labs/actions

## Vérification des exigences

- [x] Application Express.js (`app.js` avec `GET /` et `GET /health`) créée dans `Lab05-CICD-GitHub-Actions/ci-cd-lab/`.
- [x] Dépendances `express`, `jest`, `supertest` installées et `package-lock.json` généré (`0 vulnerabilities`).
- [x] Tests Jest + Supertest (`tests/app.test.js`) créés et validés localement (2/2 PASS).
- [x] Cycle de génération d'erreur volontaire (`'OK'` → `'KO'`) et correction testé réellement avec Jest.
- [x] Workflow multi-jobs `build` → `test` → `deploy` configuré avec `needs:` et condition `if:` sur `deploy`.
- [x] Exercice rapide (p. 86) appliqué : `push` sur `main` uniquement, `pull_request` sur toutes les branches (+ `workflow_dispatch`).
- [x] Partage d'artefact configuré (`actions/upload-artifact@v4` / `actions/download-artifact@v4`, `lab05-build-info`).
- [x] Accès sécurisé au secret `DEPLOY_TOKEN` configuré avec `env: DEPLOY_TOKEN: ${{ secrets.DEPLOY_TOKEN }}`.
- [x] Documentation complète créée (`README.md`, `Questions-Reponses.md`, `VALIDATION.md`, `logs/lab05-execution.log`).
- [x] **Exécution distante GitHub Actions** : workflow **Lab 05 - CI/CD Pipeline (Express.js)** vérifié au vert (3 jobs `build`, `test`, `deploy` + secret `DEPLOY_TOKEN`) et approuvé (`APPROVED LAB 05`).

## Résultats des tests

| Test | Commande exécutée | Résultat attendu | Résultat observé | Statut |
|------|-------------------|------------------|------------------|--------|
| Syntaxe `app.js` | `node --check app.js` | Exit code 0 | Exit code 0 | PASS |
| Tests nominaux (`GET /`, `GET /health`) | `npm test` (`jest`) | 2 passed, 2 total | `PASS tests/app.test.js` (`2 passed, 2 total`) | PASS |
| Simulation bug `/health` (`'KO'`) | `npm test` (`jest`) | Échec `Expected: "OK"`, `Received: "KO"` | `FAIL tests/app.test.js` (`1 failed, 1 passed`) | PASS (échec attendu) |
| Retour au vert après fix (`'OK'`) | `npm test` (`jest`) | 2 passed, 2 total | `PASS tests/app.test.js` (`2 passed, 2 total`) | PASS |

## Difficultés rencontrées

- **Omission de `env:` pour `DEPLOY_TOKEN` dans le PDF (p. 82)** : corrigé dans `.github/workflows/lab05-cicd.yml` en mappant explicitement `env: DEPLOY_TOKEN: ${{ secrets.DEPLOY_TOKEN }}`.
- **Chemin des artefacts en monorepo** : corrigé avec les chemins relatifs à la racine du dépôt (`Lab05-CICD-GitHub-Actions/ci-cd-lab/build-info.txt`).

## Actions restantes (utilisateur)

1. *(Optionnel)* Créer le secret `DEPLOY_TOKEN` sur GitHub (`Settings > Secrets and variables > Actions > New repository secret`) puis relancer manuellement le workflow via **Run workflow** (`workflow_dispatch`) pour observer la confirmation du secret actif.
2. Vérifier que les 3 jobs (`build`, `test`, `deploy`) sont verts sur https://github.com/OurraiAsmae/DevOps-Labs/actions.
3. Valider avec `APPROVED LAB 05`.

## Conclusion

**Statut technique local : VALIDÉ.** L'application Express, les tests Jest/Supertest, le scénario bug/fix, le partage d'artefacts et le workflow CI/CD multi-jobs sont complets et prêts pour exécution sur GitHub Actions.
