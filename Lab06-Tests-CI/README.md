# Lab 06 — Automatisation des tests dans un pipeline CI avec GitHub Actions

## 1. Objectifs

- Comprendre le rôle des **tests unitaires automatisés** dans une chaîne d'Intégration Continue (CI).
- Configurer **Jest** (mode `--verbose`, reporter **JUnit XML** via `jest-junit`, rapport de **couverture** `--coverage` et **seuils minimaux** à 80 %).
- Diagnostiquer un échec de test (régression volontaire), corriger le code source et valider le retour au vert.
- Intégrer l'exécution des tests et l'upload des rapports (`if: always()`) dans un workflow GitHub Actions.

## 2. Contexte et problématique

L'automatisation des tests unitaires est le cœur de la CI : elle garantit qu'aucune régression n'est fusionnée dans `main`. Ce lab construit une calculatrice Node.js (`ci-testing-lab`) avec les fonctions `add`, `subtract` et `multiply`, testées par Jest, accompagnée d'un pipeline CI qui génère et archive deux artefacts exploitables : un rapport **JUnit XML** (`junit.xml`) et un rapport de **couverture de code** (`lcov` + HTML).

## 3. Prérequis

- Node.js (`>= 14` ; `v26.15.1` en local, Node `20` en CI) et npm (`11.21.3`).
- Git (`2.56.0.windows.4`) et compte GitHub (`OurraiAsmae/DevOps-Labs`).

## 4. Outils et technologies utilisés

| Outil / Technologie | Version | Rôle |
|---------------------|---------|------|
| Jest | `^29.7.0` | Exécution des tests unitaires et mesure de couverture |
| `jest-junit` | `^16.0.0` | Export des résultats au format standard JUnit XML (`reports/junit.xml`) |
| GitHub Actions | `ubuntu-latest` | Automatisation CI et archivage des artefacts (`@v4`) |

## 5. Architecture du pipeline CI

```mermaid
flowchart LR
    EVT["push / pull_request (main)<br/>ou workflow_dispatch"] --> CHK["Checkout @v4 + Setup Node 20<br/>+ cache npm"]
    CHK --> CI["npm ci"]
    CI --> TEST["npm test<br/>(jest --verbose + junit.xml)"]
    TEST -->|"if: always()"| ART1["Upload Artefact<br/>lab06-test-report"]
    TEST --> COV["npm run test:coverage<br/>(seuil >= 80%)"]
    COV -->|"if: always()"| ART2["Upload Artefact<br/>lab06-coverage-report"]
```

## 6. Installation et configuration

- Application et configuration Jest dans [ci-testing-lab/](ci-testing-lab/) :
  - [src/calculator.js](ci-testing-lab/src/calculator.js) : fonctions `add`, `subtract`, `multiply`.
  - [tests/calculator.test.js](ci-testing-lab/tests/calculator.test.js) : 3 tests unitaires Jest.
  - [jest.config.js](ci-testing-lab/jest.config.js) : reporter `jest-junit` (`./reports/junit.xml`) + `coverageThreshold` global à **80 %** (branches, functions, lines, statements).
- Exclusions locales dans [Lab06-Tests-CI/.gitignore](.gitignore) (`reports/`, `coverage/`, `junit.xml`).
- Workflow CI dans [.github/workflows/lab06-tests-ci.yml](../.github/workflows/lab06-tests-ci.yml).

## 7. Implémentation étape par étape

1. Création de `src/calculator.js` (`add`, `subtract`, `multiply`) et `tests/calculator.test.js` (3 tests unitaires).
2. Installation de `jest` et `jest-junit` (`npm install`), génération de `package-lock.json`.
3. Configuration de `jest.config.js` avec le reporter `jest-junit` et les seuils minimaux de couverture (80 %).
4. Exécution de `npm test` (`jest --verbose`) et vérification de `reports/junit.xml`.
5. Exécution de `npm run test:coverage` et vérification du tableau **100 %** ainsi que de `coverage/lcov.info` et `coverage/lcov-report/index.html`.
6. Simulation d'une régression volontaire (`add` retournant `0`), observation de l'échec Jest (`Expected: 5`, `Received: 0`, exit code 1), puis restauration et validation du retour au vert.
7. Création du workflow [.github/workflows/lab06-tests-ci.yml](../.github/workflows/lab06-tests-ci.yml) uploadant `lab06-test-report` et `lab06-coverage-report` avec `if: always()`.

## 8. Commandes clés utilisées et explications

| Commande | Rôle |
|----------|------|
| `npm test` (`jest --verbose`) | Exécute tous les tests en affichant chaque scénario individuellement et génère `reports/junit.xml`. |
| `npm run test:coverage` (`jest --coverage`) | Mesure la couverture (instructions, branches, fonctions, lignes), génère `coverage/` et échoue si `< 80 %`. |
| `if: always()` (GitHub Actions) | Force l'upload des rapports JUnit et couverture même si un test échoue, pour faciliter le diagnostic. |

## 9. Résultats attendus vs résultats observés

| Test | Résultat attendu | Résultat observé |
|------|------------------|------------------|
| `npm test` (nominal) | 3 tests passés + `reports/junit.xml` généré | `3 passed, 3 total`, `junit.xml` valide (`failures="0"`) |
| `npm run test:coverage` | Couverture >= 80 % + `lcov.info` & HTML | **100 %** (Stmts / Branch / Funcs / Lines), fichiers générés |
| Simulation régression (`add` → `0`) | Échec Jest (`Expected: 5`, `Received: 0`) | `FAIL tests/calculator.test.js` (`1 failed, 2 passed`) |
| Retour au vert après correction | 3/3 tests passés, 100 % couverture | `PASS tests/calculator.test.js`, **100 %** couverture |

## 10. Tests et validation

- Checklist et résultats détaillés : [VALIDATION.md](VALIDATION.md)
- Synthèse des notions pour l'oral : [Questions-Reponses.md](Questions-Reponses.md)
- Traces réelles : [logs/lab06-execution.log](logs/lab06-execution.log)

## 11. Problèmes rencontrés et solutions (corrections du PDF)

1. **Actions `@v3` obsolètes dans le PDF (pages 97–105)** :
   - *Problème* : `actions/upload-artifact@v3` est désactivée par GitHub et fait échouer immédiatement le workflow.
   - *Solution* : mise à jour vers `actions/checkout@v4`, `actions/setup-node@v4` (Node `20`) et `actions/upload-artifact@v4`.
2. **Double configuration `jest-junit` (PDF p. 100)** :
   - *Problème* : spécifier à la fois `testResultsProcessor: "jest-junit"` et `reporters: ["jest-junit", ...]` génère un fichier doublon.
   - *Solution* : utilisation propre de `reporters` uniquement dans `jest.config.js`.
3. **Subtilité du test `expect(() => multiply(2, 3)).toThrow()` (PDF p. 95)** :
   - *Observation* : si `multiply` n'existe pas, `expect(() => multiply(2, 3)).toThrow()` **réussit** au lieu d'échouer (car une `ReferenceError` est bien levée). Pour provoquer un vrai échec avant implémentation, il faut écrire `expect(multiply(2, 3)).toBe(6)`.

## 12. Structure du lab

```text
.github/
└── workflows/
    └── lab06-tests-ci.yml
Lab06-Tests-CI/
├── .gitignore
├── README.md
├── Questions-Reponses.md
├── VALIDATION.md
├── logs/
│   └── lab06-execution.log
└── ci-testing-lab/
    ├── jest.config.js
    ├── package.json
    ├── package-lock.json
    ├── src/
    │   └── calculator.js
    └── tests/
        └── calculator.test.js
```

## 13. Instructions pour reproduire le lab

```powershell
Set-Location Lab06-Tests-CI/ci-testing-lab
npm ci
npm test
npm run test:coverage
```

## 14. Conclusion

Ce lab démontre une chaîne de tests automatisés complète et industrialisable : tests unitaires Jest rapides et isolés, export JUnit XML, mesure de couverture avec seuils qualité bloquants (80 %) et archivage systématique des rapports (`if: always()`) dans GitHub Actions.
