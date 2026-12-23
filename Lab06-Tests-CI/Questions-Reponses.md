# Lab 06 — Automatisation des tests dans un pipeline CI avec GitHub Actions

> **Note de transparence :** La section du Lab 6 dans `devops_Lab_Instructions.pdf` (pages 89 à 106) ne contient pas de liste de questions numérotées (`Q1..Qn`). Les points ci-dessous synthétisent les **notions clés du Lab 6 à maîtriser pour l'oral**.

---

## Notions clés pour l'oral (synthèse du Lab 6)

### 1. Rôle des codes de sortie (`exit code`) entre Jest et GitHub Actions
- Lorsque tous les tests Jest réussissent, le processus renvoie le **code de sortie `0`** → GitHub Actions marque la step en **Success** (vert).
- Dès qu'une assertion échoue (ex. `Expected: 5`, `Received: 0`), Jest renvoie le **code de sortie `1`** → GitHub Actions arrête le job (**Fail fast**) et marque le workflow en **Failure** (rouge), empêchant la fusion de la Pull Request.

### 2. Pourquoi utiliser `if: always()` sur l'étape d'upload des rapports ?
Par défaut, si `npm test` échoue, GitHub Actions ignore toutes les étapes suivantes du job. Ajouter `if: always()` sur `Upload test report` et `Upload coverage report` garantit que les fichiers `reports/junit.xml` et `coverage/` sont **quand même archivés en cas d'échec** — exactement au moment où le développeur en a le plus besoin pour diagnostiquer le bug.

### 3. Intérêt du format JUnit XML (`jest-junit`)
Le format JUnit XML est un standard universel compris par la plupart des plateformes CI/CD (GitHub Actions, Jenkins, GitLab CI, Azure DevOps, SonarQube) pour afficher des tableaux de bord de tests, l'historique des échecs et les temps d'exécution.

### 4. Les 4 métriques de couverture de code dans Jest
- **Statements (`% Stmts`)** : pourcentage d'instructions exécutées.
- **Branches (`% Branch`)** : pourcentage de chemins conditionnels (`if`/`else`, `switch`, ternaires) empruntés.
- **Functions (`% Funcs`)** : pourcentage de fonctions appelées au moins une fois.
- **Lines (`% Lines`)** : pourcentage de lignes exécutables parcourues.

Configurer `coverageThreshold` (ici 80 %) dans `jest.config.js` fait échouer automatiquement la CI si la couverture descend sous le seuil fixé.

### 5. Bonnes pratiques des tests en CI (PDF p. 105–106)
1. **Tests rapides et isolés** : quelques millisecondes, sans dépendance réseau ou base de données réelle (utiliser des mocks/stubs).
2. **Fail fast** : stopper le pipeline dès le premier échec pour un feedback immédiat.
3. **Cache des dépendances** : `cache: 'npm'` dans `actions/setup-node@v4` ou `actions/cache`.
4. **Séparation des jobs** : distinguer `build`, `test`, `lint`, `deploy`.
5. **Seuils de couverture progressifs** : réalistes au départ (ex. 80 %) et relevés progressivement.
