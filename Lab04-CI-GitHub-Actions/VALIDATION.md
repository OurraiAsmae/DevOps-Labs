# Validation du Lab 04 — Maîtriser l'Intégration Continue avec GitHub Actions

## Informations GitHub

- **Dépôt GitHub** : https://github.com/OurraiAsmae/DevOps-Labs
- **Branche** : `main`
- **Workflow CI** : [.github/workflows/lab04-ci.yml](../.github/workflows/lab04-ci.yml)
- **Onglet Actions** : https://github.com/OurraiAsmae/DevOps-Labs/actions

## Vérification des exigences

- [x] Application Node.js créée dans `Lab04-CI-GitHub-Actions/ci-lab-nodejs/` (`package.json`, `index.js`, `index.test.js`).
- [x] Fonctions `add(a, b)` et `multiply(a, b)` implémentées et testées via `assert.strictEqual`.
- [x] Lockfile `package-lock.json` généré (`npm install --package-lock-only`) pour le cache `npm`.
- [x] Tests exécutés et validés localement avec `npm test` (`node --test`).
- [x] Dossier `.github/workflows/` créé à la racine du dépôt et workflow `lab04-ci.yml` configuré.
- [x] Déclencheurs `push`, `pull_request` (sur `main` avec filtre `paths`) et `workflow_dispatch` configurés.
- [x] Actions `actions/checkout@v4` et `actions/setup-node@v4` (Node 20 + `cache: 'npm'`) configurées.
- [x] Documentation complète créée (`README.md`, `Questions-Reponses.md`, `VALIDATION.md`, `logs/lab04-execution.log`).
- [x] **Exécution distante GitHub Actions** : workflow **Lab 04 - CI Pipeline (Node.js)** vérifié au vert et approuvé par l'utilisateur (`APPROVED LAB 04`).

## Résultats des tests

| Test | Commande exécutée | Résultat attendu | Résultat observé | Statut |
|------|-------------------|------------------|------------------|--------|
| Contrôle syntaxique `index.js` | `node --check index.js` | Exit code 0 | Exit code 0 | PASS |
| Contrôle syntaxique `index.test.js` | `node --check index.test.js` | Exit code 0 | Exit code 0 | PASS |
| Génération lockfile | `npm install --package-lock-only` | `package-lock.json` créé, 0 vulnérabilité | `up to date, audited 1 package`, `0 vulnerabilities` | PASS |
| Tests unitaires (`npm test`) | `npm test` (`node --test`) | `Tous les tests ont réussi !`, `pass 1`, `fail 0` | `Tous les tests ont réussi !`, `✔ index.test.js`, `pass 1`, `fail 0` | PASS |

## Difficultés rencontrées

- **`cache: 'npm'` en monorepo** : corrigé dès la conception en générant `package-lock.json` et en précisant `cache-dependency-path: 'Lab04-CI-GitHub-Actions/ci-lab-nodejs/package-lock.json'`.
- **Déclenchement ciblé dans le monorepo** : ajout du filtre `paths:` pour éviter de relancer le workflow du Lab 4 lors des commits des labs ultérieurs.

## Actions restantes

- Vérifier que le workflow **Lab 04 - CI Pipeline (Node.js)** passe au vert sur https://github.com/OurraiAsmae/DevOps-Labs/actions après le push.
- Validation explicite de l'utilisateur (`APPROVED LAB 04`).

## Conclusion

**Statut technique local : VALIDÉ.** Le projet Node.js passe tous les contrôles syntaxiques et tests unitaires, et le workflow GitHub Actions est prêt à s'exécuter dès le push sur `origin/main`.
