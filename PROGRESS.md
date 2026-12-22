# Suivi d'avancement — DevOps Labs

Environnement : Windows (PowerShell), Git `2.56.0.windows.4`, Python `3.12.10`, Docker Desktop installé, WSL disponible, Java `21.0.13.0.3` installé.
Compte GitHub configuré : `OurraiAsmae` (`ourrasmae@gmail.com`).
Dépôt GitHub central unique : https://github.com/OurraiAsmae/DevOps-Labs (anciennement `OurraiAsmae/TP_GiT`).
Document de référence (local uniquement, ignoré par `.gitignore`) : `devops_Lab_Instructions.pdf` (315 pages, 19 labs).

## Tableau de suivi des labs

| Lab | Titre du lab | Pages PDF | Implémentation | Tests | Documentation | Dépôt GitHub | Branche | Commit / PR | Approbation | Tâches restantes |
|-----|--------------|-----------|----------------|-------|---------------|--------------|---------|-------------|-------------|------------------|
| Lab 1 | Git pour l’ingénierie logicielle : commits atomiques, historique, GitHub, branches et merge | 1–23 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `b17c819` (`3af9fb0`, `7d655f0`, `b17c819`) | WAITING FOR APPROVAL | Attente d'approbation utilisateur (`APPROVED LAB 01`) |
| Lab 2 | Workflow Git Collaboratif : De la branche au Pull Request | 23–39 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | En attente d'approbation Lab 1 |
| Lab 3 | Lab Git Avancé : Branches, Merge, Résolution de Conflits et Pull Requests | 40–51 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 4 | Maîtriser l'Intégration Continue avec GitHub Actions | 52–70 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 5 | Maîtriser le CI/CD avec GitHub Actions : Du Code au Déploiement | 71–88 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 6 | Automatisation des tests dans un pipeline CI avec GitHub Actions | 89–106 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 7 | Analyse de la qualité du code avec SonarQube dans une chaîne CI/CD | 107–122 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 8 | Lab d’introduction à Docker : création, exécution et gestion des conteneurs | 123–135 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 9 | Maîtriser la création d'images Docker avec Dockerfile | 136–153 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 10 | Lab pratique : Docker Compose – Déploiement d’une application multi-conteneurs | 154–168 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 11 | Lab pratique : Containerisation d’une application Spring Boot avec Docker | 169–183 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 12 | Containerisation d'une Architecture Microservices avec Docker | 184–203 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 13 | Maîtriser les Registres Docker : Docker Hub et GHCR | 204–218 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 14 | Pipeline CI/CD Complet : GitHub Actions, SonarQube et Docker | 219–237 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 15 | Introduction à Kubernetes : Pods, Deployments et Services | 238–251 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 16 | Déploiement d'une Application Spring Boot sur Kubernetes | 252–266 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 17 | Déploiement d'une Architecture Microservices sur Kubernetes | 267–284 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 18 | Lab pratique : Configuration Kubernetes avec ConfigMaps et Secrets | 285–296 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |
| Lab 19 | Lab pratique : Persistance des données avec Kubernetes – Volumes, PV et PVC | 297–315 | NOT STARTED | NOT STARTED | NOT STARTED | — | — | — | NOT STARTED | — |

## Journal de reprise

- **2026-12-22** : Analyse initiale du workspace effectuée (`devops_Lab_Instructions.pdf`, 315 pages, 19 labs). `AGENTS.md` et `PROGRESS.md` créés. Audit complet du Lab 1 (`Lab01-Git` → `OurraiAsmae/TP_GiT`) terminé : historique initial préservé (`46736d2` → `06d1bb1` → `32828e6`), BOM UTF-8 corrigé dans `cc/Test.java` (compilation `javac 21.0.13.0.3` et exécution `1`, `2`, `3` validées), `.gitignore`, `README.md`, `Questions-Reponses.md` (Q1–Q29), `VALIDATION.md` et `logs/validation-lab01.txt` ajoutés et poussés sur `origin/main` (`b17c819`). **En attente de `APPROVED LAB 01` avant de démarrer le Lab 2.**
