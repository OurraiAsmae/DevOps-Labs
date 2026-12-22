# Lab 01 — Git pour l’ingénierie logicielle : commits atomiques, historique, GitHub, branches et merge

## 1. Objectifs

- Comprendre et manipuler les trois zones de Git : **Working directory**, **Staging area (index)** et **Repository**.
- Distinguer `git diff` et `git diff --cached` pour contrôler précisément le contenu de chaque commit.
- Appliquer la discipline des **commits atomiques** (1 commit = 1 création ou modification ciblée).
- Annuler proprement une mise en index (`git reset <file>`) ou une modification locale (`git checkout -- <file>`).
- Naviguer dans l'historique (`git checkout <commit>`, état *detached HEAD*) et revenir sur la branche principale.
- Synchroniser un dépôt local avec GitHub (`clone`, `push`, `pull`) et travailler avec plusieurs copies locales.
- Créer une branche de travail (`fr-main`), y effectuer des commits atomiques, puis fusionner (`git merge`) sur la branche principale.

## 2. Contexte et problématique

En ingénierie logicielle et en DevOps, un historique Git propre, atomique et auditable est indispensable pour la traçabilité, la revue de code, le débogage et l'intégration continue. Ce premier lab met en pratique le cycle complet de gestion de versions décentralisée à travers trois exercices progressifs :
1. Le dépôt local **`sandwich`** (workflow de base, commits atomiques, annulation et voyage dans le temps).
2. Le dépôt distant GitHub **`TP_GiT`** (clonage, révisions sur `description.txt`, synchronisation multi-copies).
3. Le dépôt existant **`lachgar/cc`** (branche `fr-main`, 4 commits atomiques sur `Test.java`, exécution Java et fusion).

## 3. Prérequis

- **Git** installé et accessible dans le `PATH`.
- Un terminal (**Windows PowerShell** dans notre environnement).
- Un compte **GitHub** (`OurraiAsmae`).
- **JDK (Java)** installé pour compiler et exécuter `cc/Test.java` (`javac` / `java`).
- *(Optionnel)* `gitk` ou `gitg` pour la visualisation graphique de l'historique.

## 4. Outils et technologies utilisés

| Outil / Technologie | Version observée | Rôle dans le lab |
|---------------------|------------------|------------------|
| Git | `2.56.0.windows.4` | Gestion de versions décentralisée |
| Windows PowerShell | Windows OS | Exécution des commandes CLI |
| GitHub | Remote HTTPS | Hébergement du dépôt `TP_GiT` |
| OpenJDK / Oracle JDK (`javac` / `java`) | `21.0.13.0.3` | Compilation et exécution de `cc/Test.java` |

## 5. Architecture et workflow Git

### Cycle des trois zones

```mermaid
flowchart LR
    WD["Working Directory<br/>(fichiers locaux)"] -->|"git add"| IDX["Staging Area / Index<br/>(modifications prêtes)"]
    IDX -->|"git commit"| REPO["Repository Local (.git)<br/>(historique des commits)"]
    REPO -->|"git push"| GH["Dépôt Distant GitHub<br/>(origin)"]
    GH -->|"git pull"| WD
    IDX -.->|"git reset &lt;file&gt;"| WD
    REPO -.->|"git checkout -- &lt;file&gt;"| WD
```

### Workflow de branche et fusion (exercice `cc`)

```mermaid
gitGraph
    commit id: "a2496b4"
    commit id: "26b03ee"
    commit id: "153eaee"
    commit id: "8b61ae5"
    branch fr-main
    checkout fr-main
    commit id: "4a13f58 (main)"
    commit id: "1d2779c (1)"
    commit id: "86e4e8a (2)"
    commit id: "94bc704 (3)"
    checkout main
    merge fr-main id: "b3f3f3e (Merge fr-main)"
```

## 6. Installation et configuration

Configuration globale de l'identité Git (Étape 1) :

```powershell
git --version
git config --global user.name "OurraiAsmae"
git config --global user.email "ourrasmae@gmail.com"
git config --global --list
```

## 7. Implémentation étape par étape

### Partie A — Dépôt local `sandwich` (Étapes 2 à 10)

1. Initialisation d'un dépôt local `sandwich` (`git init`).
2. Création de `burger.txt` (steak, salade, tomate, cornichon, fromage), ajout dans l'index (`git add`) et premier commit (`Ajout burger.txt`).
3. Contrôle des différences avant et après mise en index (`git diff` vs `git diff --cached`).
4. Réalisation de **5 commits atomiques supplémentaires** (6 commits au total) :
   - Ajout de `oignon` dans `burger.txt`
   - Création de `hot_dog.txt`
   - Création de `jambon_beurre.txt`
   - Ajout de `ketchup` dans `hot_dog.txt`
   - Ajout de `cornichon` dans `jambon_beurre.txt`
5. Consultation de l'historique en graphe (`git log --graph --pretty=short`) et export dans [sandwich/historique_sandwich.txt](sandwich/historique_sandwich.txt).
6. Manipulations d'annulation (`git reset <file>`, `git checkout -- <file>`) et de voyage dans le temps (`git checkout <commit>`, `git log --all`, retour sur la branche principale).

### Partie B — Dépôt GitHub `TP_GiT` et synchronisation (Étapes 11 à 16)

1. Création du dépôt GitHub `TP_GiT` (`https://github.com/OurraiAsmae/TP_GiT.git`) et clonage local dans `Lab01-Git`.
2. Première révision : création de [description.txt](description.txt) avec la ligne `"Dépôt utilisé pour le TP_Git du cours."` (commit `46736d2`).
3. Deuxième révision : ajout de `"Nom : Ourrai Asmae"` dans `description.txt` (commit `06d1bb1` — `deuxième revision`).
4. Publication vers GitHub (`git push origin main`).
5. Exercice de seconde copie dans `tmp`, synchronisation via `git pull`, suppression locale et récupération de `description.txt` via `git checkout -- description.txt`.
6. Regroupement des livrables `sandwich/` et `cc/` (avec leurs fichiers finaux et traces d'historique) dans `TP_GiT` (commit `32828e6`) sans créer de sous-modules Git imbriqués.

### Partie C — Dépôt `lachgar/cc`, branche `fr-main` et merge (Étapes 17 à 18)

1. Clonage du dépôt existant `lachgar/cc` et inspection de l'historique (`git remote -v`, `git log`).
2. Création de la branche `fr-main` (`git branch fr-main`) puis bascule dessus (`git checkout fr-main`).
3. Réalisation des **4 commits atomiques imposés** sur [cc/Test.java](cc/Test.java) :
   - `4a13f58` : `Ajout méthode main`
   - `1d2779c` : `Affiche 1`
   - `86e4e8a` : `Affiche 2`
   - `94bc704` : `Affiche 3`
4. Validation fonctionnelle par compilation (`javac`) et exécution (`java Test`).
5. Retour sur la branche principale et fusion (`git merge fr-main`), générant le commit de merge `b3f3f3e`.
6. Export de l'historique complet dans [cc/historique_cc.txt](cc/historique_cc.txt).

## 8. Commandes clés utilisées et explications

| Commande | Rôle |
|----------|------|
| `git init` | Initialise un nouveau dépôt Git local (crée le dossier `.git`). |
| `git status` | Affiche la branche courante et l'état des fichiers (untracked, staged, unstaged). |
| `git diff` | Compare le Working directory à l'Index (changements non encore stagés). |
| `git diff --cached` | Compare l'Index au dernier commit `HEAD` (ce qui sera réellement committé). |
| `git add <fichier>` | Place les modifications du fichier dans l'Index (staging area). |
| `git commit -m "..."` | Enregistre le contenu de l'Index dans l'historique local. |
| `git log --graph --pretty=short` | Affiche l'historique sous forme de graphe ASCII condensé. |
| `git reset <fichier>` | Retire un fichier de l'Index sans perdre les modifications locales. |
| `git checkout -- <fichier>` | Restaure un fichier à l'état du dernier commit (supprime les modifications locales). |
| `git checkout <COMMIT_ID>` | Place `HEAD` sur un commit passé (mode *detached HEAD*). |
| `git clone <url>` | Clone un dépôt distant et configure automatiquement le remote `origin`. |
| `git push origin main` | Envoie les commits locaux de la branche `main` vers GitHub. |
| `git pull` | Récupère (`fetch`) et intègre (`merge`) les nouveaux commits du dépôt distant. |
| `git branch fr-main` | Crée la branche `fr-main` sans basculer dessus. |
| `git checkout fr-main` | Bascule `HEAD` sur la branche `fr-main`. |
| `git merge fr-main` | Fusionne les commits de `fr-main` dans la branche courante. |

## 9. Résultats attendus vs résultats observés

| Vérification | Résultat attendu | Résultat observé |
|--------------|------------------|------------------|
| Configuration Git | `user.name` et `user.email` définis | `OurraiAsmae` / `ourrasmae@gmail.com` (`git 2.56.0.windows.4`) |
| Commits atomiques `sandwich` | ≥ 6 commits (1 initial + 5 atomiques) | 6 commits atomiques vérifiés dans [sandwich/historique_sandwich.txt](sandwich/historique_sandwich.txt) |
| Dépôt distant `TP_GiT` | Remote `origin` configuré et synchronisé | `https://github.com/OurraiAsmae/TP_GiT.git`, branche `main` à jour avec `origin/main` |
| Révisions `description.txt` | 2 commits distincts + push | Commits `46736d2` et `06d1bb1` présents et poussés |
| Branche `fr-main` + merge (`cc`) | 4 commits atomiques sur `Test.java` + commit de merge | 4 commits (`4a13f58`, `1d2779c`, `86e4e8a`, `94bc704`) + merge commit `b3f3f3e` dans [cc/historique_cc.txt](cc/historique_cc.txt) |
| Exécution `cc/Test.java` | Compilation sans erreur et affichage `1`, `2`, `3` | Après correction du BOM UTF-8 : `javac` exit code 0, sortie `1`, `2`, `3` |

## 10. Tests et validation

Les vérifications détaillées, les sorties réelles et les points non vérifiables rétrospectivement sont consignés dans :
- [VALIDATION.md](VALIDATION.md) — checklist complète des exigences et résultats des tests.
- [Questions-Reponses.md](Questions-Reponses.md) — réponses détaillées aux 29 questions du lab (Q1 à Q29).
- [logs/validation-lab01.txt](logs/validation-lab01.txt) — traces réelles d'exécution.

## 11. Problèmes rencontrés et solutions

1. **Nom de branche par défaut (`main` vs `master`)** :
   - *Problème* : le sujet mentionne `master`, tandis que GitHub initialise par défaut `main`.
   - *Solution* : utilisation de `main` sur `TP_GiT` (conformément à la remarque du PDF, pages 5 et 17).
2. **Erreur de compilation `javac` sur `cc/Test.java` (`illegal character: '\ufeff'`)** :
   - *Problème* : lors de la validation réelle avec `javac 21.0.13.0.3`, la compilation a échoué à cause d'un caractère UTF-8 BOM (`\ufeff`) présent en début de fichier (souvent ajouté par PowerShell/Notepad sous Windows).
   - *Solution* : ré-encodage de `cc/Test.java` en **UTF-8 sans BOM**. La compilation et l'exécution (`java Test`) produisent ensuite bien `1`, `2`, `3`.
3. **Intégration de plusieurs dépôts (`sandwich` et `cc`) dans `TP_GiT`** :
   - *Problème* : copier des répertoires contenant leurs propres dossiers `.git` dans `TP_GiT` aurait créé des dépôts imbriqués / sous-modules non souhaités.
   - *Solution* : conservation des fichiers finaux et export des historiques Git (`historique_sandwich.txt` et `historique_cc.txt`) dans les sous-dossiers dédiés.

## 12. Structure du dépôt

```text
Lab01-Git/
├── .gitignore
├── README.md
├── Questions-Reponses.md
├── VALIDATION.md
├── description.txt
├── logs/
│   └── validation-lab01.txt
├── sandwich/
│   ├── burger.txt
│   ├── hot_dog.txt
│   ├── jambon_beurre.txt
│   └── historique_sandwich.txt
└── cc/
    ├── Test.java
    └── historique_cc.txt
```

## 13. Instructions pour reproduire le lab

```powershell
# 1. Cloner le dépôt
git clone https://github.com/OurraiAsmae/TP_GiT.git
Set-Location TP_GiT

# 2. Consulter l'historique du dépôt et des exercices
git log --all --graph --decorate --stat
Get-Content sandwich/historique_sandwich.txt
Get-Content cc/historique_cc.txt

# 3. Compiler et exécuter Test.java
javac cc/Test.java
java -cp cc Test
```

## 14. Conclusion

Ce premier lab a permis de maîtriser les fondamentaux professionnels de Git : gestion fine des 3 zones via `git diff` / `git diff --cached`, production de commits atomiques, lecture d'historique en graphe, synchronisation distante sur GitHub et intégration via branche dédiée (`fr-main`) et fusion (`merge`). La validation réelle a également permis de détecter et corriger un problème d'encodage UTF-8 BOM sur `cc/Test.java`.
