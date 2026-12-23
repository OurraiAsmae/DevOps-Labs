# AGENTS.md — Règles permanentes du projet DevOps-Labs

Ce fichier définit les règles obligatoires pour tout assistant IA (Antigravity, Codex, etc.) travaillant sur ce workspace `DevOps-Labs`.

## 1. Démarrage de session

- Toujours lire `AGENTS.md` et `PROGRESS.md` en début de session.
- Ne pas répéter le travail déjà complété et vérifié.
- Ne pas analyser l'intégralité du PDF (`devops_Lab_Instructions.pdf`, 315 pages) : lire uniquement la section correspondant au lab en cours (voir plages de pages dans `PROGRESS.md`).

## 2. Mode d'exécution (Autonome — Labs 10 à 19)

- Autorisation complète accordée par l'utilisateur le 2026-12-23 pour enchaîner les Labs 10 à 19 de manière autonome dans l'ordre du PDF, sans pause d'approbation entre les labs.
- Interrompre l'utilisateur uniquement en cas de blocage obligatoire (authentification/2FA, identifiants indisponibles, coûts financiers, protection de branche obligatoire).
- Mettre à jour `PROGRESS.md`, commiter et pousser chaque lab individuellement sur `https://github.com/OurraiAsmae/DevOps-Labs`.

## 3. Organisation du workspace

- **Dépôt GitHub central unique** : `https://github.com/OurraiAsmae/DevOps-Labs.git` (racine du workspace `DevOps-Labs/`).
- Chaque lab est organisé dans son propre dossier numéroté (`Lab01-Git/`, `Lab02-Git-Collaboratif/`, etc.) au sein de ce dépôt unique.
- `README.md`, `AGENTS.md`, `PROGRESS.md` et `.gitignore` résident à la racine du dépôt central.
- Préserver les répertoires existants, les fichiers, l'historique Git (`.git`), les branches et le dépôt distant `origin`.
- Ne jamais créer de sous-modules Git accidentels, ni commiter de dossiers `.git` imbriqués, ni créer de répertoires vides pour les labs futurs. Si un exercice nécessite un dépôt Git indépendant pour manipuler des branches/conflits, l'exécuter dans un répertoire temporaire isolé ou archiver ses fichiers finaux et son historique (`git log --graph`) dans le dossier du lab sans dossier `.git` imbriqué.
- Ne jamais publier `devops_Lab_Instructions.pdf` sur GitHub (exclu via `.gitignore`).
- Créer chaque dossier de lab uniquement lorsqu'il est autorisé, en respectant la numérotation `LabXX-...` et les noms demandés par le PDF.

## 4. Workflow obligatoire par lab

1. **Comprendre le lab** : lire la section complète du PDF, extraire objectifs, prérequis, exercices, questions et checkpoints.
2. **Préparer l'environnement** : vérifier les outils installés sur Windows (ou WSL/Ubuntu si requis), réutiliser l'existant, demander permission avant toute installation majeure ou privilège administrateur.
3. **Implémenter** : exécuter chaque exercice pratique dans l'ordre, adapter à l'OS si nécessaire, documenter toute correction d'erreur du PDF.
4. **Tester et valider** : exécuter réellement les commandes et tests, distinguer résultats attendus et résultats observés. Ne jamais fabriquer de sorties, preuves ou captures d'écran. Marquer `non vérifié` ou `bloqué` si impossible.
5. **Documenter (en français)** dans le dépôt du lab :
   - `README.md` (titre, objectifs, contexte, prérequis, outils, architecture/workflow, installation, étapes, commandes et explications, résultats attendus vs observés, tests, problèmes/solutions, reproduction, conclusion).
   - `Questions-Reponses.md` (toutes les questions originales du PDF avec leur numérotation exacte et réponses claires en français pour l'oral).
   - `VALIDATION.md` (checklist des exigences, exercices, tableau des tests, difficultés, actions restantes, preuves, infos GitHub).
   - `screenshots/` et `logs/` lorsque pertinent (uniquement des preuves réelles).
6. **Git et GitHub** :
   - Préserver l'historique existant (jamais de `force push`, `reset --hard` destructif ou réécriture d'historique sans permission explicite).
   - Commits atomiques et messages clairs (Conventional Commits sauf exigence contraire du PDF).
   - Configurer `.gitignore`, ne jamais commiter de secrets, tokens, mots de passe ou le PDF.
   - Vérifier le dépôt distant avant de pousser ; confirmer avant de créer un nouveau dépôt GitHub.
   - Pour les Pull Requests : ne jamais fabriquer d'approbation ni fusionner sans autorisation explicite.
7. **Rapport final et arrêt** : présenter un rapport concis, mettre à jour `PROGRESS.md`, puis s'arrêter et attendre `APPROVED LAB XX`.

## 5. Sécurité et environnement

- Ne jamais supprimer le travail existant de l'utilisateur.
- Ne jamais exposer d'identifiants ou déployer sur des services payants sans autorisation.
- Ne jamais supprimer de conteneurs, volumes, images Docker ou ressources Kubernetes appartenant à d'autres projets.
- Communiquer et documenter exclusivement en **français** (en conservant la terminologie technique usuelle).
