# DevOps-Labs — Travaux Pratiques DevOps

Ce dépôt centralise l'ensemble des **19 travaux pratiques DevOps** réalisés dans le cadre du cursus d'ingénierie logicielle / DevOps : gestion de versions avec Git et GitHub, intégration et déploiement continus (CI/CD) avec GitHub Actions, qualité de code avec SonarQube, conteneurisation avec Docker et Docker Compose, et orchestration avec Kubernetes.

Chaque lab est organisé dans son propre dossier numéroté et contient son implémentation, sa documentation complète (`README.md`), les réponses aux questions du sujet (`Questions-Reponses.md`), son rapport de validation (`VALIDATION.md`) ainsi que les preuves d'exécution (`logs/`, `screenshots/`).

## Structure du dépôt

```text
DevOps-Labs/
├── README.md                 # Présentation générale et table des matières
├── AGENTS.md                 # Règles permanentes de workflow et de qualité
├── PROGRESS.md               # Tableau de suivi d'avancement des 19 labs
├── .gitignore                # Exclusions globales (PDF local, secrets, artefacts)
├── Lab01-Git/                # Lab 1 : Git, commits atomiques, GitHub, branches & merge
├── Lab02-Git-Collaboratif/   # (créé lors de l'autorisation du Lab 2)
└── ...                       # Labs suivants ajoutés progressivement
```

## Table des matières des labs

| # | Dossier | Titre du lab | Statut |
|---|---------|--------------|--------|
| 01 | [Lab01-Git/](Lab01-Git/) | Git pour l’ingénierie logicielle : commits atomiques, historique, GitHub, branches et merge | Approuvé |
| 02 | [Lab02-Git-Collaboratif/](Lab02-Git-Collaboratif/) | Workflow Git Collaboratif : De la branche au Pull Request | Approuvé |
| 03 | [Lab03-Git-Avance/](Lab03-Git-Avance/) | Lab Git Avancé : Branches, Merge, Résolution de Conflits et Pull Requests | Approuvé |
| 04 | [Lab04-CI-GitHub-Actions/](Lab04-CI-GitHub-Actions/) | Maîtriser l'Intégration Continue avec GitHub Actions | Approuvé |
| 05 | [Lab05-CICD-GitHub-Actions/](Lab05-CICD-GitHub-Actions/) | Maîtriser le CI/CD avec GitHub Actions : Du Code au Déploiement | Approuvé |
| 06 | [Lab06-Tests-CI/](Lab06-Tests-CI/) | Automatisation des tests dans un pipeline CI avec GitHub Actions | Approuvé |
| 07 | [Lab07-SonarQube/](Lab07-SonarQube/) | Analyse de la qualité du code avec SonarQube dans une chaîne CI/CD | Approuvé |
| 08 | [Lab08-Docker-Intro/](Lab08-Docker-Intro/) | Lab d’introduction à Docker : création, exécution et gestion des conteneurs | Approuvé |
| 09 | [Lab09-Dockerfile/](Lab09-Dockerfile/) | Maîtriser la création d'images Docker avec Dockerfile | Approuvé |
| 10 | [Lab10-Docker-Compose/](Lab10-Docker-Compose/) | Lab pratique : Docker Compose – Déploiement d’une application multi-conteneurs | Terminé |
| 11 | [Lab11-Docker-SpringBoot/](Lab11-Docker-SpringBoot/) | Lab pratique : Containerisation d’une application Spring Boot avec Docker | Terminé |
| 12 | [Lab12-Docker-Microservices/](Lab12-Docker-Microservices/) | Containerisation d'une Architecture Microservices avec Docker | Terminé |
| 13 | [Lab13-Docker-Registries/](Lab13-Docker-Registries/) | Maîtriser les Registres Docker : Docker Hub et GHCR | Terminé |
| 14 | [Lab14-Pipeline-CICD-Complet/](Lab14-Pipeline-CICD-Complet/) | Pipeline CI/CD Complet : GitHub Actions, SonarQube et Docker | Terminé |
| 15 | [Lab15-Kubernetes-Intro/](Lab15-Kubernetes-Intro/) | Introduction à Kubernetes : Pods, Deployments et Services | Terminé |
| 16 | [Lab16-K8s-SpringBoot/](Lab16-K8s-SpringBoot/) | Déploiement d'une Application Spring Boot sur Kubernetes | Terminé |
| 17 | [Lab17-K8s-Microservices/](Lab17-K8s-Microservices/) | Déploiement d'une Architecture Microservices sur Kubernetes | Terminé |
| 18 | [Lab18-K8s-ConfigMaps-Secrets/](Lab18-K8s-ConfigMaps-Secrets/) | Lab pratique : Configuration Kubernetes avec ConfigMaps et Secrets | Terminé |
| 19 | [Lab19-K8s-Volumes-PV-PVC/](Lab19-K8s-Volumes-PV-PVC/) | Lab pratique : Persistance des données avec Kubernetes – Volumes, PV et PVC | Terminé |

## Suivi et gouvernance

- Consulter [PROGRESS.md](PROGRESS.md) pour l'état détaillé (implémentation, tests, documentation, commits et validations).
- Consulter [AGENTS.md](AGENTS.md) pour les règles permanentes du projet.
