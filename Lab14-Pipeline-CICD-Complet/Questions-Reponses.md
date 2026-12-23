# Lab 14 — Pipeline CI/CD Complet : GitHub Actions, SonarQube et Docker

> **Note de transparence :** La section du Lab 14 (pages 219–238) ne contient pas de questions numérotées `Q1..Qn`. Ci-dessous figure la question présente dans le texte du PDF suivie des notions clés pour l'oral.

---

## Question présente dans le texte du PDF

### 1. Comment fonctionne le Quality Gate dans le pipeline ? *(p. 229)*
Après l'analyse statique, SonarQube évalue le code contre les critères du Quality Gate (couverture >= 80 %, dette technique < 5 %, 0 bug critique, 0 vulnérabilité). L'option `-Dsonar.qualitygate.wait=true` force le job `sonarqube` à attendre ce verdict : si le Quality Gate est rouge, le job échoue (code de retour non nul) et bloque automatiquement les jobs `docker-build` et `push`.

---

## Notions clés pour l'oral
- **Pourquoi `-DskipTests` dans le Dockerfile en CI/CD ?** Les tests unitaires ont déjà été exécutés dans le job `build` ; les ignorer dans `docker build` accélère la construction de l'image sans sacrifier la qualité.
- **Séparation `docker-build` (`push: false`) vs `push` (`if: github.ref == 'refs/heads/main'`)** : permet de vérifier que le Dockerfile compile sur toutes les Pull Requests tout en ne publiant sur le registre (et en n'exposant les credentials de push) que sur `main`.
- **Traçabilité par SHA (`:${{ github.sha }}`)** : chaque image poussée est liée de manière immuable au commit Git exact qui l'a produite.
