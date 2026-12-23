# Lab 04 — Maîtriser l'Intégration Continue avec GitHub Actions

> **Note de transparence :** La section du Lab 4 dans `devops_Lab_Instructions.pdf` (pages 52 à 71) ne contient pas de liste de questions numérotées (`Q1..Qn`). Ci-dessous figurent les **questions originales posées dans les titres/sections du PDF**, suivies d'une section distincte de **notions clés pour l'oral**.

---

## Questions présentes dans le texte du PDF

### 1. Qu'est-ce que GitHub Actions ? *(p. 53)*

**Réponse :**

GitHub Actions est une plateforme d'automatisation CI/CD directement intégrée à GitHub. Elle permet de définir des pipelines (fichiers YAML dans `.github/workflows/`) qui s'exécutent automatiquement sur des machines virtuelles appelées **runners** (`ubuntu-latest`, `windows-latest`, `macos-latest`) en réaction à des événements du dépôt (`push`, `pull_request`, `schedule`, `workflow_dispatch`).

---

### 2. Pourquoi utiliser GitHub Actions ? *(p. 53)*

**Réponse :**

- **Intégration native** dans GitHub : aucun serveur CI externe (comme Jenkins) à héberger ou maintenir.
- **Gratuit pour les dépôts publics** (et quota mensuel gratuit sur les dépôts privés).
- **Écosystème riche** : des milliers d'actions réutilisables sur le GitHub Marketplace (`actions/checkout`, `actions/setup-node`, etc.).
- **Interface claire** : visualisation en temps réel des logs, statuts de build et contrôles de qualité directement dans les Pull Requests.

---

### 3. Pourquoi ce dossier spécifique (`.github/workflows/`) ? *(p. 56)*

**Réponse :**

Par convention, GitHub Actions scanne automatiquement uniquement le dossier `.github/workflows/` situé à la **racine du dépôt**. Tout fichier `.yml` ou `.yaml` placé dans ce dossier est reconnu comme un workflow exécutable. Cette convention sépare proprement la configuration CI/CD du code applicatif et permet de faire coexister plusieurs workflows spécialisés (ex. un par lab ou par responsabilité : CI, sécurité, déploiement).

---

### 4. Pourquoi le checkout (`actions/checkout`) est nécessaire ? *(p. 62)*

**Réponse :**

Chaque job démarre sur un **runner vierge** qui ne contient pas les fichiers du dépôt. L'action `actions/checkout@v4` clone le code du dépôt dans `$GITHUB_WORKSPACE` afin que les étapes suivantes (`npm install`, `npm test`, etc.) puissent accéder aux fichiers sources. C'est pourquoi elle est presque toujours la **première step** d'un job.

---

### 5. Pourquoi installer Node.js (`actions/setup-node`) ? *(p. 64)*

**Réponse :**

Même si un runner peut contenir une version préinstallée de Node.js, celle-ci peut changer à tout moment lors des mises à jour des images GitHub et casser le pipeline. `actions/setup-node@v4` garantit une **version reproductible et maîtrisée** (`node-version: '20'`), et permet en plus d'activer le cache `npm` (`cache: 'npm'`) pour accélérer les builds suivants.

---

### 6. Pourquoi l'étape `npm install` est cruciale ? *(p. 67)*

**Réponse :**

`npm install` lit `package.json` (et `package-lock.json`) pour télécharger et installer toutes les dépendances nécessaires dans `node_modules/`. Sans cette étape, toute application ou suite de tests s'appuyant sur des paquets externes échouerait lors de l'exécution sur le runner vierge.

---

## Notions clés pour l'oral (compléments hors questions explicites du PDF)

### A. Hiérarchie d'un workflow GitHub Actions
- **Workflow** (fichier YAML dans `.github/workflows/`) → contient un ou plusieurs **Jobs**.
- **Job** (s'exécute sur un runner dédié ; plusieurs jobs tournent en parallèle par défaut, sauf dépendance `needs:`) → contient une suite séquentielle de **Steps**.
- **Step** → exécute soit une commande shell (`run:`), soit une **Action** réutilisable (`uses:`).

### B. Comportement en cas d'échec
Si une step retourne un code de sortie non nul (par exemple une assertion `assert.strictEqual` qui échoue dans `npm test`), GitHub Actions stoppe immédiatement les steps suivantes du job (sauf condition `if: always()`) et marque le workflow en **échec (croix rouge)**, empêchant de fusionner du code cassé.

### C. Variables d'environnement utiles
- `GITHUB_WORKSPACE` : chemin local où le dépôt est cloné sur le runner.
- `GITHUB_SHA` : hash du commit ayant déclenché le workflow.
- `GITHUB_REF` : branche ou tag déclencheur (ex. `refs/heads/main`).
