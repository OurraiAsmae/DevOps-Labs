# Lab 05 — Maîtriser le CI/CD avec GitHub Actions : Du Code au Déploiement

> **Note de transparence :** La section du Lab 5 dans `devops_Lab_Instructions.pdf` (pages 71 à 88) ne contient pas de liste de questions numérotées (`Q1..Qn`). Ci-dessous figurent les **questions originales posées dans les titres/sections du PDF**, suivies d'une section distincte de **notions clés pour l'oral**.

---

## Questions présentes dans le texte du PDF

### 1. Qu'est-ce que le CI (Continuous Integration) ? *(p. 72)*

**Réponse :**

L'Intégration Continue (CI) est la pratique consistant à fusionner fréquemment le code des développeurs dans un dépôt central, en déclenchant automatiquement à chaque changement :
1. la compilation / vérification syntaxique du projet (`node --check`) ;
2. l'exécution des tests automatisés (`npm test` avec Jest/Supertest) ;
3. les contrôles de qualité (linting, analyse statique).

L'objectif est de détecter les erreurs au plus tôt : si un test échoue, le pipeline s'arrête immédiatement et bloque la suite.

---

### 2. Qu'est-ce que le CD (Continuous Deployment/Delivery) ? *(p. 72)*

**Réponse :**

Une fois le code validé par le CI, le CD automatise la mise à disposition du logiciel :
- **Continuous Delivery (Livraison Continue)** : le code est automatiquement prêt et packagé pour la production, mais le passage en production reste déclenché par une **validation manuelle**.
- **Continuous Deployment (Déploiement Continu)** : chaque changement validé par le CI est **automatiquement déployé en production** sans intervention humaine.

---

### 3. Pourquoi GitHub Actions ? *(p. 72)*

**Réponse :**

GitHub Actions s'intègre nativement dans le dépôt GitHub, réagit directement aux événements Git (`push`, `pull_request`, `tag`, `workflow_dispatch`) et fournit des machines virtuelles hébergées (*runners*) sans nécessiter d'installer ni d'administrer des agents sur des serveurs dédiés.

---

### 4. Comment fonctionnent les Secrets GitHub ? *(p. 81)*

**Réponse :**

Les Secrets GitHub stockent de manière chiffrée les données sensibles (tokens API, clés SSH, mots de passe) dans **Settings → Secrets and variables → Actions** au niveau du dépôt ou de l'organisation. Dans un workflow, on les injecte explicitement dans une step via `env: MON_SECRET: ${{ secrets.MON_SECRET }}`. GitHub masque automatiquement toute occurrence d'un secret dans les logs (`***`), mais par bonne pratique on ne doit jamais exécuter `echo $MON_SECRET`. De plus, par sécurité, les secrets ne sont pas transmis aux Pull Requests provenant de forks externes.

---

## Notions clés pour l'oral (compléments hors questions explicites du PDF)

### A. Pourquoi préférer `npm ci` à `npm install` en CI ?
`npm ci` installe exactement les versions figées dans `package-lock.json`, supprime d'abord tout `node_modules/` existant et ne modifie jamais `package-lock.json`. Il est donc plus rapide et **100 % déterministe** dans un pipeline CI/CD.

### B. Rôle de `needs:` et de `if:` dans un pipeline multi-jobs
- `needs: build` garantit que `test` ne démarre que si `build` réussit ; si `build` échoue, `test` et `deploy` passent automatiquement en statut **`skipped`**.
- `if: github.ref == 'refs/heads/main' && github.event_name == 'push'` empêche qu'une Pull Request déclenche un déploiement : les PR exécutent uniquement `build` et `test` (CI), tandis que `deploy` (CD) ne s'exécute qu'après intégration sur `main`.

### C. Rôle des artefacts (`upload-artifact` / `download-artifact`)
Chaque job s'exécute sur un runner vierge isolé : les fichiers générés dans `build` disparaissent à la fin du job. Les artefacts permettent de transférer des fichiers (`build-info.txt`, rapports, binaires) d'un job à l'autre et de les conserver jusqu'à 90 jours dans l'interface GitHub pour audit ou débogage.
