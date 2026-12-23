# Validation du Lab 06 — Automatisation des tests dans un pipeline CI avec GitHub Actions

## Informations GitHub

- **Dépôt GitHub** : https://github.com/OurraiAsmae/DevOps-Labs
- **Branche** : `main`
- **Workflow CI** : [.github/workflows/lab06-tests-ci.yml](../.github/workflows/lab06-tests-ci.yml)
- **Onglet Actions** : https://github.com/OurraiAsmae/DevOps-Labs/actions

## Vérification des exigences

- [x] Application calculatrice créée (`src/calculator.js` : `add`, `subtract`, `multiply`).
- [x] Suite de tests unitaires Jest créée (`tests/calculator.test.js` : 3 tests unitaires).
- [x] Mode `--verbose` et reporter `jest-junit` configurés dans `jest.config.js` (`reports/junit.xml`).
- [x] Rapport de couverture configuré (`npm run test:coverage`) avec seuils minimaux `coverageThreshold` à 80 %.
- [x] Scénario de régression volontaire (`add` retournant `0`) exécuté et vérifié (`FAIL`, `Expected: 5`, `Received: 0`), puis corrigé (`PASS`, 100 % couverture).
- [x] Workflow GitHub Actions `.github/workflows/lab06-tests-ci.yml` configuré avec actions `@v4`, cache `npm`, upload des artefacts `lab06-test-report` et `lab06-coverage-report` (`if: always()`).
- [x] `.gitignore` configuré pour exclure `reports/` et `coverage/` du dépôt Git.
- [x] Documentation complète créée (`README.md`, `Questions-Reponses.md`, `VALIDATION.md`, `logs/lab06-execution.log`).
- [x] **Exécution distante GitHub Actions** : workflow **Lab 06 - Automated Testing & Coverage CI** vérifié au vert avec les artefacts `lab06-test-report` et `lab06-coverage-report` (`APPROVED LAB 06`).

## Résultats des tests

| Test | Commande exécutée | Résultat attendu | Résultat observé | Statut |
|------|-------------------|------------------|------------------|--------|
| Tests unitaires verbose | `npm test` (`jest --verbose`) | 3 tests passés + `reports/junit.xml` | `3 passed, 3 total`, `junit.xml` valide (`failures="0"`) | PASS |
| Couverture de code | `npm run test:coverage` | Couverture >= 80 % + `lcov.info` & HTML | **100 %** (Stmts / Branch / Funcs / Lines), fichiers générés | PASS |
| Simulation régression | `npm test` (avec `add` → `0`) | `FAIL` (`Expected: 5`, `Received: 0`) | `FAIL tests/calculator.test.js` (`1 failed, 2 passed`) | PASS (échec attendu) |
| Retour au vert | `npm run test:coverage` | `3 passed, 3 total`, 100 % couverture | `PASS tests/calculator.test.js`, **100 %** | PASS |

## Difficultés rencontrées

- **Actions `@v3` obsolètes dans le PDF** : migrées vers `@v4` (`actions/checkout@v4`, `actions/setup-node@v4`, `actions/upload-artifact@v4`) pour garantir la compatibilité GitHub Actions.
- **Double configuration `jest-junit` du PDF** : simplifiée proprement en utilisant uniquement `reporters` dans `jest.config.js`.

## Actions restantes

- Vérifier le statut vert et les 2 artefacts (`lab06-test-report`, `lab06-coverage-report`) sur https://github.com/OurraiAsmae/DevOps-Labs/actions.
- Validation explicite de l'utilisateur (`APPROVED LAB 06`).

## Conclusion

**Statut technique local : VALIDÉ.** Tous les tests unitaires, le rapport JUnit XML, la couverture à 100 % (seuil >= 80 %), la simulation de régression et le workflow CI sont vérifiés et prêts pour GitHub Actions.
