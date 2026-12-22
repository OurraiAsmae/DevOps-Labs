# Validation du Lab 01 — Git pour l’ingénierie logicielle

## Informations GitHub

- **Dépôt GitHub** : https://github.com/OurraiAsmae/TP_GiT
- **Remote configuré** : `origin` → `https://github.com/OurraiAsmae/TP_GiT.git`
- **Branche active** : `main`
- **Historique initial préservé** : `46736d2` → `06d1bb1` → `32828e6`

## Vérification des exigences

### Configuration et dépôt local `sandwich` (Étapes 1 à 10)
- [x] **Étape 1** — Git installé (`2.56.0.windows.4`) et identité configurée (`OurraiAsmae` / `ourrasmae@gmail.com`).
- [x] **Étape 2–4** — Dépôt local `sandwich` créé, `burger.txt` ajouté et committé (`953800f` — `Ajout burger.txt`).
- [x] **Étape 5–6** — Au moins 5 commits atomiques réalisés (6 commits au total vérifiés dans [sandwich/historique_sandwich.txt](sandwich/historique_sandwich.txt)).
- [x] **Étape 7** — Historique visualisé en graphe ASCII (`git log --graph --pretty=short`) et archivé dans `sandwich/historique_sandwich.txt`.
- [ ] **Étape 8** — Annulation locale (`git reset burger.txt` et `git checkout -- burger.txt`) : *non vérifiable rétrospectivement* (manipulations locales sans trace permanente dans l'historique final).
- [ ] **Étapes 9–10** — Voyage dans le temps (`git checkout <COMMIT_ID>`, *detached HEAD*, `git log --all`, retour sur branche) : *non vérifiable rétrospectivement* (navigation temporaire sans trace dans l'historique final).

### GitHub `TP_GiT` et synchronisation (Étapes 11 à 16)
- [x] **Étape 11** — Dépôt GitHub `TP_GiT` créé et cloné localement (`origin` vérifié via `git remote -v`).
- [x] **Étape 12** — Première révision `description.txt` committée (`46736d2` — `Ajout description.txt`).
- [x] **Étape 13** — Deuxième révision `description.txt` committée (`06d1bb1` — `deuxième revision`).
- [x] **Étape 14** — Push vers GitHub effectué et vérifié (`origin/main` synchronisé).
- [ ] **Étapes 15–16** — Seconde copie dans `tmp`, `git pull`, suppression et récupération de `description.txt` : *non vérifiable rétrospectivement* (dossier temporaire `tmp` hors du dépôt `Lab01-Git`).

### Dépôt `lachgar/cc`, branche `fr-main` et merge (Étapes 17 à 18)
- [x] **Étape 17** — Clonage du dépôt `lachgar/cc` vérifié via les commits initiaux de `lachgar` dans [cc/historique_cc.txt](cc/historique_cc.txt).
- [x] **Étape 18.1–18.4** — Branche `fr-main` créée et 4 commits atomiques réalisés sur `Test.java` (`4a13f58`, `1d2779c`, `86e4e8a`, `94bc704`).
- [x] **Étape 18.5** — Compilation et exécution de [cc/Test.java](cc/Test.java) validées (`javac 21.0.13.0.3` + `java Test` → `1`, `2`, `3`).
- [x] **Étape 18.6–18.7** — Fusion de `fr-main` sur la branche principale vérifiée par le commit de merge `b3f3f3e` (`Merge: 8b61ae5 94bc704`, `Merge branch 'fr-main'`).

### Documentation et livrables
- [x] `README.md` complet en français.
- [x] `Questions-Reponses.md` contenant l'ensemble des 29 questions originales (Q1 à Q29) et leurs réponses en français.
- [x] `VALIDATION.md` créé et vérifié.
- [x] `.gitignore` ajouté (ignore `*.class`, fichiers temporaires et secrets).
- [x] Traces réelles enregistrées dans [logs/validation-lab01.txt](logs/validation-lab01.txt).

## Résultats des tests

| Test | Commande exécutée | Résultat attendu | Résultat observé | Statut |
|------|-------------------|------------------|------------------|--------|
| Version Git | `git --version` | Version Git affichée | `git version 2.56.0.windows.4` | PASS |
| Identité Git | `git config --list --show-origin` | `user.name` et `user.email` définis | `OurraiAsmae` / `ourrasmae@gmail.com` | PASS |
| État du dépôt | `git status` | `working tree clean`, synchronisé avec `origin/main` | `On branch main`, `Your branch is up to date with 'origin/main'` | PASS |
| Remote GitHub | `git remote -v` | `origin` vers `OurraiAsmae/TP_GiT.git` | `https://github.com/OurraiAsmae/TP_GiT.git` (fetch/push) | PASS |
| Compilation Java (1er essai) | `javac cc/Test.java` | Compilation sans erreur | Échec : `illegal character: '\ufeff'` (BOM UTF-8) | FAIL → CORRIGÉ |
| Compilation & Exécution Java (après fix) | `javac -d ... cc/Test.java` puis `java -cp ... Test` | Exit code 0 et affichage `1`, `2`, `3` | Exit code 0, sortie exacte : `1`, `2`, `3` | PASS |

## Difficultés rencontrées

- **BOM UTF-8 dans `cc/Test.java`** : le fichier initial contenait un octet d'ordre des marques UTF-8 (`\ufeff`), empêchant `javac` de le compiler. Corrigé en ré-enregistrant `cc/Test.java` en UTF-8 sans BOM, puis validé par compilation et exécution réelles.
- **Exercices non vérifiables rétrospectivement (Étapes 8–10 et 15–16)** : ces manipulations étant par nature temporaires ou exécutées dans un dossier `tmp` externe, aucune preuve ne subsiste dans le dépôt final. Elles ne sont pas cochées comme vérifiées par honnêteté technique.

## Procédure sûre pour reproduire les étapes non vérifiables rétrospectivement

```powershell
# Reproduire Étapes 8-10 dans une copie isolée (sans toucher à Lab01-Git)
$demo = Join-Path $env:TEMP "lab01-demo-repro"
git clone "c:\Users\asmae\DevOps-Labs\Lab01-Git" $demo
Set-Location $demo

# Étape 8 : unstage + annulation locale
Add-Content description.txt "ligne temporaire"
git add description.txt
git status
git reset description.txt
git checkout -- description.txt
git status

# Étapes 9-10 : voyage dans le temps (detached HEAD) puis retour sur main
git checkout 46736d2
git status
git log --oneline --all
git checkout main

# Étapes 15-16 : pull + suppression et restauration de description.txt
git pull
Remove-Item description.txt
git checkout -- description.txt
git status
```

## Actions restantes

- Revue et approbation finale du Lab 1 par l'utilisateur (`APPROVED LAB 01`).

## Conclusion

**Statut technique final : VALIDÉ (avec 2 points d'exercices temporaires documentés comme non vérifiables rétrospectivement).**
Tous les dépôts, historiques, commits atomiques, merges, tests Java et les 29 questions-réponses sont complets, vérifiés et prêts pour publication sur GitHub.
