# Suivi d'avancement — DevOps Labs

Environnement : Windows (PowerShell), Git `2.56.0.windows.4`, Python `3.12.10`, Docker Desktop installé, WSL disponible, Java `21.0.13.0.3` installé.
Compte GitHub configuré : `OurraiAsmae` (`ourrasmae@gmail.com`).
Dépôt GitHub central unique : https://github.com/OurraiAsmae/DevOps-Labs (anciennement `OurraiAsmae/TP_GiT`).
Document de référence (local uniquement, ignoré par `.gitignore`) : `devops_Lab_Instructions.pdf` (315 pages, 19 labs).

## Tableau de suivi des labs

| Lab | Titre du lab | Pages PDF | Implémentation | Tests | Documentation | Dépôt GitHub | Branche | Commit / PR | Approbation | Tâches restantes |
|-----|--------------|-----------|----------------|-------|---------------|--------------|---------|-------------|-------------|------------------|
| Lab 1 | Git pour l’ingénierie logicielle : commits atomiques, historique, GitHub, branches et merge | 1–23 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `0508f95` | APPROVED | Aucune |
| Lab 2 | Workflow Git Collaboratif : De la branche au Pull Request | 23–40 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | PR #1 (`ad10f27`, `63c3c94`) | APPROVED | Aucune |
| Lab 3 | Lab Git Avancé : Branches, Merge, Résolution de Conflits et Pull Requests | 40–52 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | PR #2 (`52efc49`) | APPROVED | Aucune |
| Lab 4 | Maîtriser l'Intégration Continue avec GitHub Actions | 52–71 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `6568d4f` (`.github/workflows/lab04-ci.yml`) | APPROVED | Aucune |
| Lab 5 | Maîtriser le CI/CD avec GitHub Actions : Du Code au Déploiement | 71–88 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `df63ab9` (`.github/workflows/lab05-cicd.yml`) | APPROVED | Aucune |
| Lab 6 | Automatisation des tests dans un pipeline CI avec GitHub Actions | 89–106 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `caac0c8` (`.github/workflows/lab06-tests-ci.yml`) | APPROVED | Aucune |
| Lab 7 | Analyse de la qualité du code avec SonarQube dans une chaîne CI/CD | 107–123 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `89057d2` (`.github/workflows/lab07-sonarqube.yml`) | APPROVED | Aucune |
| Lab 8 | Lab d’introduction à Docker : création, exécution et gestion des conteneurs | 123–136 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `d36f0ca` (`Lab08-Docker-Intro/`) | APPROVED | Aucune |
| Lab 9 | Maîtriser la création d'images Docker avec Dockerfile | 136–154 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `2de987c` (`Lab09-Dockerfile/`) | APPROVED | Aucune |
| Lab 10 | Lab pratique : Docker Compose – Déploiement d’une application multi-conteneurs | 154–169 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `881c0a9` (`Lab10-Docker-Compose/`) | APPROVED | Aucune |
| Lab 11 | Lab pratique : Containerisation d’une application Spring Boot avec Docker | 169–183 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `7bf5ae8` (`Lab11-Docker-SpringBoot/`) | APPROVED | Aucune |
| Lab 12 | Containerisation d'une Architecture Microservices avec Docker | 184–204 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `869606d` (`Lab12-Docker-Microservices/`) | APPROVED | Aucune |
| Lab 13 | Maîtriser les Registres Docker : Docker Hub et GHCR | 204–219 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `a51e399` (`.github/workflows/lab13-registries.yml`) | APPROVED | Docker Hub optionnel si compte perso |
| Lab 14 | Pipeline CI/CD Complet : GitHub Actions, SonarQube et Docker | 219–238 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `520755f` (`.github/workflows/lab14-cicd-complete.yml`) | APPROVED | Secrets SonarQube optionnels |
| Lab 15 | Introduction à Kubernetes : Pods, Deployments et Services | 238–251 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `2162f60` (`Lab15-Kubernetes-Intro/`) | APPROVED | Aucune |
| Lab 16 | Déploiement d'une Application Spring Boot sur Kubernetes | 252–266 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `ffedc6f` (`Lab16-K8s-SpringBoot/`) | APPROVED | Aucune |
| Lab 17 | Déploiement d'une Architecture Microservices sur Kubernetes | 267–284 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `8daf434` (`Lab17-K8s-Microservices/`) | APPROVED | Aucune |
| Lab 18 | Lab pratique : Configuration Kubernetes avec ConfigMaps et Secrets | 285–296 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `73c18f5` (`Lab18-K8s-ConfigMaps-Secrets/`) | APPROVED | Aucune |
| Lab 19 | Lab pratique : Persistance des données avec Kubernetes – Volumes, PV et PVC | 297–315 | COMPLETED | COMPLETED | COMPLETED | https://github.com/OurraiAsmae/DevOps-Labs | `main` | `014e842` (`Lab19-K8s-Volumes-PV-PVC/`) | APPROVED | Aucune |

## Journal de reprise

- **2026-12-22** : Lab 1 (`Lab01-Git`) audité, corrigé (BOM `Test.java`), documenté (Q1–Q29), réorganisé dans le dépôt central unique `OurraiAsmae/DevOps-Labs` (`0508f95`) et **APPROUVÉ** (`APPROVED LAB 01`).
- **2026-12-23** : Lab 2 (`Lab02-Git-Collaboratif`) fusionné via PR #1 (`ad10f27`), synchronisé sur `main` (`63c3c94`) et **APPROUVÉ** (`APPROVED LAB 02`).
- **2026-12-23** : Lab 3 (`Lab03-Git-Avance`) fusionné via PR #2 (`52efc49`), synchronisé sur `main` et **APPROUVÉ** (`APPROVED LAB 03`).
- **2026-12-23** : Lab 4 (`Lab04-CI-GitHub-Actions`) validé au vert sur GitHub Actions et **APPROUVÉ** (`APPROVED LAB 04`).
- **2026-12-23** : Lab 5 (`Lab05-CICD-GitHub-Actions`) validé au vert sur GitHub Actions (3 jobs + secret `DEPLOY_TOKEN`) et **APPROUVÉ** (`APPROVED LAB 05`).
- **2026-12-23** : Lab 6 (`Lab06-Tests-CI`) validé au vert sur GitHub Actions (JUnit + couverture 100 %) et **APPROUVÉ** (`APPROVED LAB 06`).
- **2026-12-23** : Lab 7 (`Lab07-SonarQube`) validé au vert sur GitHub Actions (`mvn clean verify` + JaCoCo) et **APPROUVÉ** (`APPROVED LAB 07`).
- **2026-12-23** : Lab 8 (`Lab08-Docker-Intro`) exécuté sur Docker Desktop et **APPROUVÉ** (`APPROVED LAB 08`).
- **2026-12-23** : Lab 9 (`Lab09-Dockerfile`) exécuté sur Docker Desktop `29.9.2` et **APPROUVÉ** (`APPROVED LAB 09`).
- **2026-12-23** : Mode autonome activé pour les Labs 10 à 19.
- **2026-12-23** : Labs 10 (`881c0a9`), 11 (`7bf5ae8`), 12 (`869606d`), 13 (`a51e399`) et 14 (`520755f`) implémentés, exécutés et vérifiés (Docker Compose 3-tiers, Spring Boot multi-stage, 3 microservices E2E + isolation de panne, registres + workflow GHCR, pipeline CI/CD complet 4 jobs).
- **2026-12-23** : Labs 15 (`2162f60`), 16 (`ffedc6f`), 17 (`8daf434`), 18 (`73c18f5`) et 19 (`014e842`) implémentés, exécutés en live sur **Minikube `v1.28.3`** (Pods/Deployments/Services/self-healing, Rolling Update + Rollback, Microservices DNS/scaling, ConfigMaps/Secrets + hot-patch `rollout restart`, PV/PVC/StorageClass + preuve de persistance après suppression de Pod), nettoyés proprement et poussés sur `origin/main`. **Projet complet (19/19 labs terminés).**
