# Validation du Lab 03 — Lab Git Avancé : Branches, Merge, Résolution de Conflits et Pull Requests

## Informations GitHub

- **Dépôt GitHub** : https://github.com/OurraiAsmae/DevOps-Labs
- **Branches impliquées** :
  - `main` (`78c27a5`)
  - `develop` (intégration de `feature-A`, `feature-B`, `feat-hello`, `feat-goodbye` + tests + documentation)
  - `feature-A` (`191d145`), `feature-B` (`7ea9ee6`), `feat-hello` (`e640727`), `feat-goodbye` (`8ab890c`)
- **Pull Request à ouvrir/fusionner par l'utilisateur** : `develop` → `main`

## Vérification des exigences

### Partie principale (`git-advanced-lab`)
- [x] Branche `develop` créée à partir de `main` et fichier initial `git-advanced-lab/README.md` committé (`0c73567`).
- [x] Branche `feature-A` créée, `greetA.sh` ajouté en mode exécutable (`100755`) et committé (`191d145`).
- [x] Branche `feature-B` créée en parallèle, `greetA.sh` modifié différemment et committé (`7ea9ee6`).
- [x] Fusion `git merge --no-ff feature-A` réalisée dans `develop` (`f44f64f`).
- [x] Inspection `git diff develop..feature-B` puis conflit réel déclenché sur `greetA.sh` (`CONFLICT (add/add)`, `AA`).
- [x] Conflit résolu en combinant les deux messages (`Bonjour depuis feature A et B!`) et committé (`4488375`).
- [x] Script de test `test_greet.sh` ajouté (`0daf294`) et exécuté avec succès sous Git Bash.

### Exercice final (`my-git-lab`)
- [x] Script initial `my-git-lab/hello.sh` créé et committé (`27ca08a`).
- [x] Branches `feat-hello` (`e640727`) et `feat-goodbye` (`8ab890c`) créées et modifiées en parallèle.
- [x] Fusion `--no-ff` de `feat-hello` (`fb1da16`), puis conflit réel `CONFLICT (content)` (`UU`) lors du merge de `feat-goodbye`.
- [x] Conflit résolu avec fonction paramétrée par `$1` (`hello` / `goodbye`, commit `536be9a`).
- [x] Script de test `test_hello.sh` ajouté (`6d78ca4`) et exécuté avec succès (`ALL TESTS PASSED`).

### Publication GitHub et Pull Request
- [x] Documentation complète créée (`README.md`, `Questions-Reponses.md`, `VALIDATION.md`, `logs/lab03-execution.log`).
- [x] Branches `main`, `develop`, `feature-A`, `feature-B`, `feat-hello`, `feat-goodbye` poussées sur GitHub.
- [ ] **Pull Request `develop` → `main`** : création, revue et fusion (**Create a merge commit**) à effectuer par l'utilisateur sur GitHub.

## Résultats des tests

| Test | Commande exécutée | Résultat attendu | Résultat observé | Statut |
|------|-------------------|------------------|------------------|--------|
| Exécution `greetA.sh` | `bash Lab03-Git-Avance/git-advanced-lab/greetA.sh` | `Bonjour depuis feature A et B!` | `Bonjour depuis feature A et B!` | PASS |
| Test automatisé `test_greet.sh` | `bash Lab03-Git-Avance/git-advanced-lab/test_greet.sh` | `Bonjour depuis feature A et B!` | `Bonjour depuis feature A et B!` | PASS |
| Exécution `hello.sh hello` | `bash Lab03-Git-Avance/my-git-lab/hello.sh hello` | `Bonjour du Lab – version Hello` | `Bonjour du Lab – version Hello` | PASS |
| Exécution `hello.sh goodbye` | `bash Lab03-Git-Avance/my-git-lab/hello.sh goodbye` | `Au revoir du Lab – version Goodbye` | `Au revoir du Lab – version Goodbye` | PASS |
| Test automatisé `test_hello.sh` | `bash Lab03-Git-Avance/my-git-lab/test_hello.sh` | `ALL TESTS PASSED` (exit 0) | `ALL TESTS PASSED` (exit 0) | PASS |

## Difficultés rencontrées

- **Exécution directe `./greetA.sh` vs `source ./greetA.sh`** : résolu proprement via `if [[ "${BASH_SOURCE[0]}" == "${0}" ]]; then ...; fi`.
- **Fins de ligne Windows (`CRLF`) sur scripts Bash** : résolu via `Lab03-Git-Avance/.gitattributes` (`*.sh text eol=lf`) et `git update-index --chmod=+x`.

## Actions restantes (utilisateur sur GitHub)

1. Ouvrir la Pull Request **`develop` → `main`** :
   https://github.com/OurraiAsmae/DevOps-Labs/compare/main...develop?expand=1
   - **Titre** : `Merge develop avec features A, B et exercice my-git-lab (Lab 03)`
2. Relire et fusionner avec **Create a merge commit**.
3. Synchroniser localement `main` (`git checkout main && git pull origin main`), puis répondre `APPROVED LAB 03`.

## Conclusion

**Statut technique : PRÊT POUR PULL REQUEST (`develop` → `main`).**
Tous les exercices pratiques (partie principale + exercice final), conflits réels, tests Bash et documentations sont complets et validés.
