# Lab 03 — Lab Git Avancé : Branches, Merge, Résolution de Conflits et Pull Requests

## 1. Objectifs

- Structurer un dépôt Git autour de deux branches permanentes (`main` et `develop`) et de branches de fonctionnalité isolées.
- Maîtriser les stratégies de fusion *fast-forward* vs *non-fast-forward* (`git merge --no-ff`).
- Provoquer, diagnostiquer (`git diff`, `git status`) et résoudre manuellement des conflits de fusion (`add/add` et `content`).
- Comprendre le rôle de `git mergetool` et `git merge --abort`.
- Valider le code fusionné par des scripts de test Bash automatisés (`test_greet.sh`, `test_hello.sh`).
- Publier les branches vers GitHub et orchestrer une Pull Request `develop` → `main`.

## 2. Contexte et problématique

Dans un workflow DevOps réaliste (modèle GitFlow avec branche d'intégration `develop`), plusieurs fonctionnalités sont développées en parallèle sur des branches distinctes avant d'être intégrées dans `develop`, testées, puis livrées sur `main` via Pull Request. Ce lab met en œuvre ce cycle complet sur deux projets pratiques :
1. **`git-advanced-lab/`** : branches `feature-A` et `feature-B` sur `greetA.sh`, merge `--no-ff`, conflit `add/add`, résolution combinée et test `test_greet.sh`.
2. **`my-git-lab/` (Exercice final)** : branches `feat-hello` et `feat-goodbye` sur `hello.sh`, merge `--no-ff`, conflit `content`, résolution paramétrée par `$1` (`hello` / `goodbye`) et test `test_hello.sh`.

## 3. Prérequis

- Git installé (`>= 2.30`), configuré avec `user.name` et `user.email`.
- Git Bash (fourni avec Git for Windows) pour exécuter les scripts `.sh`.
- Compte GitHub actif (`OurraiAsmae`) et dépôt central `OurraiAsmae/DevOps-Labs`.

## 4. Outils et technologies utilisés

| Outil / Technologie | Version observée | Rôle |
|---------------------|------------------|------|
| Git | `2.56.0.windows.4` | Branches, `--no-ff`, conflits, permissions `100755` |
| Git Bash (`bash.exe`) | Inclus dans Git for Windows | Exécution et validation des scripts `.sh` |
| GitHub | Remote HTTPS (`OurraiAsmae/DevOps-Labs`) | Hébergement des branches et Pull Request `develop` → `main` |

## 5. Architecture et workflow des branches

```mermaid
gitGraph
    commit id: "78c27a5 (main)"
    branch develop
    checkout develop
    commit id: "0c73567 (README)"
    branch feature-A
    checkout feature-A
    commit id: "191d145 (greetA A)"
    checkout develop
    branch feature-B
    checkout feature-B
    commit id: "7ea9ee6 (greetA B)"
    checkout develop
    merge feature-A id: "f44f64f (--no-ff A)"
    merge feature-B id: "4488375 (fix conflit A+B)"
    commit id: "0daf294 (test_greet)"
    commit id: "27ca08a (hello.sh)"
    branch feat-hello
    checkout feat-hello
    commit id: "e640727 (Hello)"
    checkout develop
    branch feat-goodbye
    checkout feat-goodbye
    commit id: "8ab890c (Goodbye)"
    checkout develop
    merge feat-hello id: "fb1da16 (--no-ff hello)"
    merge feat-goodbye id: "536be9a (fix conflit $1)"
    commit id: "6d78ca4 (test_hello)"
```

## 6. Installation et configuration

- Dépôt central utilisé : `OurraiAsmae/DevOps-Labs` (sans dépôt `.git` imbriqué).
- Ajout de [Lab03-Git-Avance/.gitattributes](.gitattributes) (`*.sh text eol=lf`) afin de garantir des fins de ligne Unix (`LF`) sur tous les scripts Bash sous Windows.
- Permissions exécutables enregistrées dans l'index Git via `git update-index --chmod=+x` (`mode 100755`).

## 7. Implémentation étape par étape

### Partie A — `git-advanced-lab` (pages 41 à 50)
1. Création de la branche d'intégration `develop` à partir de `main`.
2. Initialisation de [git-advanced-lab/README.md](git-advanced-lab/README.md) sur `develop` (`0c73567`).
3. Création de `feature-A`, ajout de `greetA.sh` (`Bonjour depuis feature A!`), permission exécutable `100755`, commit `191d145`.
4. Retour sur `develop`, création de `feature-B`, création concurrente de `greetA.sh` (`Bonjour depuis feature B!`), commit `7ea9ee6`.
5. Intégration de `feature-A` dans `develop` avec `git merge --no-ff feature-A` (`f44f64f`).
6. Inspection préalable via `git diff develop..feature-B`, puis `git merge feature-B` → déclenchement du conflit `CONFLICT (add/add)` (`AA`).
7. Résolution manuelle de [git-advanced-lab/greetA.sh](git-advanced-lab/greetA.sh) en combinant les deux messages (`Bonjour depuis feature A et B!`), commit `4488375`.
8. Création et exécution de [git-advanced-lab/test_greet.sh](git-advanced-lab/test_greet.sh) (`0daf294`).

### Partie B — Exercice final `my-git-lab` (pages 50 à 51)
1. Ajout initial de [my-git-lab/hello.sh](my-git-lab/hello.sh) sur `develop` (`27ca08a`).
2. Création de `feat-hello` (`Bonjour du Lab – version Hello`, `e640727`) et de `feat-goodbye` (`Au revoir du Lab – version Goodbye`, `8ab890c`).
3. Merge `--no-ff` de `feat-hello` dans `develop` (`fb1da16`).
4. Merge de `feat-goodbye` dans `develop` → déclenchement du conflit `CONFLICT (content)` (`UU`).
5. Résolution en combinant les deux messages dans une fonction `say_message` acceptant l'argument `$1` (`hello` / `goodbye`), commit `536be9a`.
6. Création et exécution du test automatisé [my-git-lab/test_hello.sh](my-git-lab/test_hello.sh) (`6d78ca4`).

## 8. Commandes clés utilisées et explications

| Commande | Explication |
|----------|-------------|
| `git checkout -b develop` | Crée la branche d'intégration `develop` à partir de `main`. |
| `git update-index --chmod=+x <script.sh>` | Enregistre le bit exécutable (`100755`) dans Git sous Windows (équivalent `chmod +x`). |
| `git merge --no-ff feature-A -m "..."` | Force un commit de fusion même si un *fast-forward* était possible, préservant la trace de la branche. |
| `git diff develop..feature-B` | Compare l'état de deux branches avant de lancer la fusion. |
| `git merge --abort` | Annule proprement un merge en cours en cas de blocage sur un conflit. |
| `git mergetool` | Ouvre un outil visuel à 3 panneaux (`BASE`, `LOCAL`, `REMOTE`) pour résoudre un conflit. |
| `git push -u origin develop` | Pousse `develop` sur GitHub et configure le suivi distant (*upstream*). |

## 9. Résultats attendus vs résultats observés

| Test / Vérification | Résultat attendu | Résultat observé |
|---------------------|------------------|------------------|
| Merge `feature-A` (`--no-ff`) | Commit de merge à 2 parents dans `develop` | Commit `f44f64f` (2 parents : `0c73567` et `191d145`) |
| Merge `feature-B` | Conflit sur `greetA.sh` | `CONFLICT (add/add)` (`AA`), marqueurs `HEAD` vs `feature-B` |
| Exécution `greetA.sh` | `Bonjour depuis feature A et B!` | `Bonjour depuis feature A et B!` |
| Exécution `test_greet.sh` | `Bonjour depuis feature A et B!` | `Bonjour depuis feature A et B!` |
| Merge `feat-goodbye` | Conflit sur `hello.sh` | `CONFLICT (content)` (`UU`), marqueurs `HEAD` vs `feat-goodbye` |
| Exécution `hello.sh hello` / `goodbye` | Messages Hello et Goodbye distincts | `Bonjour du Lab – version Hello` / `Au revoir du Lab – version Goodbye` |
| Exécution `test_hello.sh` | Validation des deux cas sans erreur | `ALL TESTS PASSED` (exit code 0) |

## 10. Tests et validation

- Checklist et résultats complets : [VALIDATION.md](VALIDATION.md)
- Questions et notions clés pour l'oral : [Questions-Reponses.md](Questions-Reponses.md)
- Journal d'exécution réel : [logs/lab03-execution.log](logs/lab03-execution.log)

## 11. Problèmes rencontrés et solutions

1. **Exécution directe `./greetA.sh` vs `source ./greetA.sh` (PDF p. 48)** :
   - *Problème* : le PDF définit uniquement `function greet() { ... }` dans `greetA.sh` sans l'appeler, puis demande d'exécuter `./greetA.sh` en attendant `Bonjour depuis feature A et B!` (ce qui n'afficherait rien), tout en sourçant le fichier dans `test_greet.sh` (`source ./greetA.sh; greet`).
   - *Solution* : ajout du garde-fou Bash idiomatique `if [[ "${BASH_SOURCE[0]}" == "${0}" ]]; then greet; fi` (et idem dans `hello.sh`). Ainsi, l'exécution directe affiche bien le message et le `source` dans le script de test n'affiche pas de doublon.
2. **Type de conflit sur `greetA.sh` (`add/add` vs `content`)** :
   - *Observation* : `greetA.sh` n'existant pas encore sur `develop`, sa création parallèle dans `feature-A` et `feature-B` génère un `CONFLICT (add/add)` (et un `CONFLICT (content)` sur `hello.sh` qui existait déjà sur `develop`). Les deux cas de conflits Git sont ainsi couverts.
3. **Permissions exécutables et fins de ligne sous Windows** :
   - *Solution* : utilisation de `git update-index --chmod=+x` (`100755`) et ajout de `.gitattributes` (`*.sh text eol=lf`).

## 12. Structure du dossier

```text
Lab03-Git-Avance/
├── .gitattributes
├── README.md
├── Questions-Reponses.md
├── VALIDATION.md
├── logs/
│   └── lab03-execution.log
├── git-advanced-lab/
│   ├── README.md
│   ├── greetA.sh
│   └── test_greet.sh
└── my-git-lab/
    ├── hello.sh
    └── test_hello.sh
```

## 13. Instructions pour reproduire le lab

```bash
# Depuis Git Bash à la racine de DevOps-Labs (branche develop ou main après PR)
bash Lab03-Git-Avance/git-advanced-lab/greetA.sh
bash Lab03-Git-Avance/git-advanced-lab/test_greet.sh
bash Lab03-Git-Avance/my-git-lab/hello.sh hello
bash Lab03-Git-Avance/my-git-lab/hello.sh goodbye
bash Lab03-Git-Avance/my-git-lab/test_hello.sh

# Visualiser l'historique complet des merges et résolutions
git log --oneline --graph --decorate -n 15
```

## 14. Conclusion

Ce lab a permis de maîtriser un workflow Git avancé complet avec branche d'intégration `develop`, fusions `--no-ff`, gestion des permissions et fins de ligne, résolution de deux conflits réels (`add/add` et `content`), validation par tests Bash automatisés et livraison vers `main` par Pull Request.
