# Lab 07 — Analyse de la qualité du code avec SonarQube dans une chaîne CI/CD

> **Note de transparence :** La section du Lab 7 dans `devops_Lab_Instructions.pdf` (pages 107 à 123) ne contient pas de liste de questions numérotées (`Q1..Qn`). Ci-dessous figurent les **questions originales posées dans les titres/sections du PDF**, suivies d'une section distincte de **notions clés pour l'oral**.

---

## Questions présentes dans le texte du PDF

### 1. Qu'est-ce qu'un Quality Gate ? *(p. 115)*

**Réponse :**

Un **Quality Gate** est un ensemble de règles et de seuils qualité (par exemple le profil par défaut **Sonar way**) qui détermine automatiquement si une version de code est acceptable pour passer en production ou être fusionnée :
- Couverture de tests sur le nouveau code `> 80 %` ;
- Duplication de code `< 3 %` ;
- `0` Bug et `0` Vulnérabilité de sévérité *Blocker* ou *Critical*.

Si toutes les conditions sont respectées, le Quality Gate est **Passed** (vert) ; sinon il est **Failed** (rouge) et peut bloquer la Pull Request dans le pipeline CI.

---

### 2. Pourquoi le stockage du Token dans les GitHub Secrets est-il important ? *(p. 119)*

**Réponse :**

- **Sécurité** : le token `SONAR_TOKEN` n'est jamais écrit en clair dans le code source, ni dans l'historique Git, ni affiché dans les logs (GitHub masque automatiquement les secrets).
- **Rotation facile** : en cas de fuite ou d'expiration, on régénère le token dans SonarQube et on met à jour le secret dans GitHub Settings sans modifier aucun fichier YAML.
- **Conformité DevSecOps** : séparation stricte entre le code versionné et les identifiants d'authentification.

---

## Notions clés pour l'oral (compléments hors questions explicites du PDF)

### A. Les 4 piliers de qualité dans SonarQube
1. **Bugs** : erreurs logiques pouvant provoquer un plantage ou un comportement erroné en production (ex. division par zéro `x / 0`, `NullPointerException`).
2. **Vulnérabilités** : failles de sécurité exploitables (ex. injection SQL, XSS, mot de passe codé en dur).
3. **Code Smells** : défauts de maintenabilité/conception qui ralentissent les évolutions (ex. variable non utilisée `int y = 20;`, méthode trop longue, code mort).
4. **Security Hotspots** : zones sensibles nécessitant une revue humaine pour confirmer s'il y a un risque réel.

### B. Autres métriques clés
- **Coverage (Couverture)** : pourcentage de code exécuté par les tests unitaires (fourni ici par **JaCoCo** au format XML).
- **Duplications** : pourcentage de blocs de code copiés-collés.
- **Technical Debt (Dette technique)** : estimation du temps de développement nécessaire pour corriger tous les Code Smells.

### C. Pourquoi `fetch-depth: 0` dans `actions/checkout@v4` ?
Par défaut, `actions/checkout` effectue un clone superficiel (*shallow clone* d'un seul commit). SonarQube a besoin de l'historique Git complet (`fetch-depth: 0`) pour attribuer les problèmes aux bons auteurs (`git blame`) et calculer précisément le périmètre du **New Code**.
