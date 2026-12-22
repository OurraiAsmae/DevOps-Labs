# Lab 01 — Git pour l’ingénierie logicielle : commits atomiques, historique, GitHub, branches et merge

## Questions et réponses

### Q1. Expliquer les rôles des 3 zones Working directory / Index / Repository et donner une commande associée à chacune.

**Réponse :**

Git organise le cycle de vie des fichiers autour de trois zones distinctes :

- **Working directory (répertoire de travail)** : contient les fichiers réels sur le disque que l'on crée, modifie ou supprime. Tant qu'ils ne sont pas ajoutés à l'index, leurs changements restent locaux et non enregistrés.
- **Index / Staging area (zone de transit)** : zone tampon permettant de sélectionner précisément quelles modifications feront partie du prochain commit. Elle garantit des commits propres et atomiques.
- **Repository (dépôt local `.git`)** : base de données contenant tout l'historique versionné (les commits, les branches et les objets Git).

**Commande ou exemple :**

```bash
# Working directory : observer l'état local / comparer working directory vs index
git status
git diff

# Index (Staging area) : placer un fichier en zone de transit
git add burger.txt

# Repository : enregistrer définitivement le contenu de l'index dans l'historique
git commit -m "Ajout burger.txt"
```

---

### Q2. Après création de burger.txt, pourquoi git status le montre-t-il comme “Untracked” ?

**Réponse :**

Parce que `burger.txt` vient d'être créé uniquement dans le **Working directory** et n'a jamais été ajouté à l'**Index** ni enregistré dans un commit du **Repository**. Par défaut, Git ne suit pas automatiquement les nouveaux fichiers tant qu'on ne lui indique pas explicitement via `git add`.

**Commande ou exemple :**

```bash
git status
# Untracked files:
#   (use "git add <file>..." to include in what will be committed)
#         burger.txt
```

---

### Q3. Donner la différence opérationnelle entre git diff et git diff --cached et illustrer un cas où --cached évite une erreur.

**Réponse :**

- `git diff` compare le **Working directory** avec l'**Index** : il montre les modifications locales qui ne sont **pas encore** prêtes à être committées (*unstaged*).
- `git diff --cached` (équivalent à `git diff --staged`) compare l'**Index** avec le **dernier commit (`HEAD`)** : il montre exactement ce qui **va partir** dans le prochain commit.

**Cas concret où `--cached` évite une erreur :** si l'on modifie deux fichiers (par exemple un fichier de code et un fichier de debug ou contenant des traces temporaires) et que l'on fait `git add .` par inadvertance, `git diff` n'affichera plus rien. Exécuter `git diff --cached` avant `git commit` permet de repérer immédiatement les lignes ajoutées par erreur et de les retirer de l'index avec `git reset <fichier>` avant de committer.

**Commande ou exemple :**

```bash
git diff           # Modifications non encore stagées
git add burger.txt
git diff --cached  # Contenu exact du prochain commit
```

---

### Q4. Dans le workflow du TP, à quel moment une modification entre dans l’historique ?

**Réponse :**

Une modification entre définitivement dans l'historique local (le **Repository**) uniquement au moment de l'exécution de la commande `git commit`. Avant cela, la création/modification du fichier reste dans le Working directory, et `git add` ne fait que la préparer dans l'Index.

---

### Q5. Quelle contrainte impose le TP sur le contenu d’un commit et pourquoi est-ce une bonne pratique ?

**Réponse :**

Le TP impose la règle du **commit atomique** : **1 commit = 1 seule modification ciblée** (création ou modification d'un seul fichier ou d'une seule unité logique).

C'est une bonne pratique d'ingénierie logicielle car elle permet :
- une lecture claire et rapide de l'historique lors des revues de code ;
- d'isoler facilement l'origine d'un bug (ex. avec `git bisect` ou `git blame`) ;
- d'annuler (`git revert`) ou de réappliquer (`git cherry-pick`) une modification précise sans casser le reste du projet.

**Résultat observé :**

Dans [sandwich/historique_sandwich.txt](sandwich/historique_sandwich.txt), 6 commits atomiques ont été réalisés (1 commit initial `Ajout burger.txt` + 5 commits atomiques unitaires).

---

### Q6. Construire une séquence de commandes pour : créer hot_dog.txt, le committer, puis vérifier l’historique.

**Réponse :**

On crée le fichier dans le répertoire de travail, on l'ajoute à l'index, on vérifie éventuellement le diff stagé, on crée le commit, puis on consulte l'historique.

**Commande ou exemple :**

```powershell
# Création du fichier (PowerShell)
@"
saucisse
pain
moutarde
"@ | Set-Content -Encoding utf8 hot_dog.txt

# Ajout à l'index et commit atomique
git add hot_dog.txt
git diff --cached
git commit -m "Ajout hot_dog.txt"

# Vérification de l'historique
git log --graph --pretty=short
```

**Résultat observé :**

Commit `7487672b5f3885056b9b615cde2d27d3993b33db` (`Ajout hot_dog.txt`) présent dans [sandwich/historique_sandwich.txt](sandwich/historique_sandwich.txt).

---

### Q7. Interpréter une sortie git status où un fichier est staged et un autre non staged.

**Réponse :**

Une telle sortie comporte deux sections :
- **`Changes to be committed`** (en vert) : fichier présent dans l'**Index**, qui sera inclus dans le prochain `git commit`.
- **`Changes not staged for commit`** (ou `Untracked files`, en rouge) : fichier modifié (ou nouveau) uniquement dans le **Working directory**, qui **ne sera pas** inclus dans le prochain commit tant qu'on n'aura pas exécuté `git add` dessus.

Cela démontre l'intérêt de l'index : on peut préparer un commit atomique sur un fichier tout en gardant un autre travail en cours dans le répertoire de travail.

---

### Q8. Pourquoi le TP recommande de tester git diff avant git add ?

**Réponse :**

Exécuter `git diff` avant `git add` permet de relire précisément ses modifications locales (lignes ajoutées `+` et supprimées `-`) pour vérifier :
- qu'il n'y a pas d'erreur de frappe, de code oublié ou de modification non désirée ;
- que la modification respecte bien le principe d'atomicité avant de la placer dans l'index.

---

### Q9. Expliquer l’intérêt de git log --graph --pretty=short.

**Réponse :**

- `--graph` affiche une représentation visuelle en ASCII de la topologie de l'historique (filiation des commits, divergences de branches et points de fusion).
- `--pretty=short` condense chaque commit à l'essentiel (hash SHA-1, auteur et première ligne du message de commit), rendant l'historique beaucoup plus lisible qu'un `git log` complet.

**Résultat observé :**

Dans [cc/historique_cc.txt](cc/historique_cc.txt), `git log --graph --pretty=short` met clairement en évidence la branche `fr-main` et son commit de merge `b3f3f3e`.

---

### Q10. Que fait git reset burger.txt après un git add sans commit ?

**Réponse :**

`git reset burger.txt` retire `burger.txt` de l'**Index** (*unstage*), c'est-à-dire qu'il annule l'effet du `git add`. En revanche, il **ne touche pas au Working directory** : les modifications réalisées dans `burger.txt` sur le disque sont intégralement conservées.

*(Note : dans les versions récentes de Git, `git restore --staged burger.txt` joue le même rôle de façon plus explicite.)*

---

### Q11. Que fait git checkout -- burger.txt et quel risque cela implique-t-il ?

**Réponse :**

`git checkout -- burger.txt` écrase le fichier `burger.txt` dans le **Working directory** en le restaurant à l'état du dernier commit (ou de l'index).

**Risque :** cette opération est **destructrice et irréversible** pour les modifications locales non committées — tout ce qui avait été modifié dans `burger.txt` sans être committé est définitivement perdu.

---

### Q12. Décrire le scénario “annuler un staging sans perdre la modification” et donner les commandes.

**Réponse :**

On a modifié un fichier puis exécuté `git add`, mais on se rend compte qu'on ne veut pas encore l'inclure dans le prochain commit (tout en gardant son travail sur disque). On le retire de l'index avec `git reset <fichier>` puis on vérifie avec `git status` qu'il repasse en *Changes not staged for commit*.

**Commande ou exemple :**

```bash
git add burger.txt
git reset burger.txt
git status
```

---

### Q13. Décrire le scénario “jeter la modification locale et revenir au dernier commit” et donner la commande.

**Réponse :**

On a modifié localement un fichier suivi (non stagé) et l'on souhaite abandonner complètement ces changements pour retrouver exactement la version enregistrée dans le dernier commit.

**Commande ou exemple :**

```bash
git checkout -- burger.txt
# Alternative moderne : git restore burger.txt
git status
```

---

### Q14. Expliquer ce que produit git checkout <COMMIT_ID> et pourquoi git log peut sembler “incomplet”.

**Réponse :**

`git checkout <COMMIT_ID>` replace le **Working directory** et le pointeur `HEAD` exactement sur le commit spécifié (état passé).

`git log` semble « incomplet » parce que, par défaut, `git log` affiche uniquement l'historique **ancêtre de `HEAD`**. Comme `HEAD` a reculé dans le temps, les commits plus récents (situés « devant » ce commit sur `master`/`main`) ne sont plus des ancêtres de `HEAD` et n'apparaissent plus dans `git log` simple — même s'ils existent toujours dans le dépôt.

---

### Q15. À quoi sert git log --all dans le contexte du voyage dans le temps ?

**Réponse :**

L'option `--all` demande à Git d'afficher l'historique à partir de **toutes les références** (toutes les branches et tags), et pas seulement à partir de `HEAD`. En mode *detached HEAD*, `git log --all` (idéalement avec `--oneline --graph --decorate`) permet donc de visualiser à nouveau les commits plus récents situés sur `master`/`main` et de repérer où se trouve `HEAD` par rapport aux branches.

**Commande ou exemple :**

```bash
git log --oneline --all --graph --decorate
```

---

### Q16. Expliquer ce qu’est detached HEAD et pourquoi il n’est pas conseillé d’y travailler sans créer de branche.

**Réponse :**

Normalement, `HEAD` pointe vers un **nom de branche** (ex. `HEAD -> main`), qui lui-même pointe vers un commit. En mode **detached HEAD** (tête détachée), `HEAD` pointe directement sur un **hash de commit** précis plutôt que sur une branche.

Il n'est pas conseillé d'y développer durablement car tout nouveau commit créé dans cet état n'est rattaché à aucune branche : dès que l'on rebascule sur une branche (`git checkout main`), ces commits deviennent orphelins (non référencés) et risquent d'être supprimés par le ramasse-miettes de Git (`git gc`) si l'on n'a pas créé une branche dessus (`git checkout -b ma-branche`).

---

### Q17. Décrire comment revenir à l’état récent après un checkout d’un commit.

**Réponse :**

Il suffit de faire un `git checkout` vers le nom de la branche principale (`master` ou `main` selon le dépôt). `HEAD` se rattache alors à la branche et le répertoire de travail est restauré au dernier commit.

**Commande ou exemple :**

```bash
git checkout master   # ou : git checkout main
git status
git branch
```

---

### Q18. Dans la partie GitHub, quel est l’effet de git clone sur les remotes ?

**Réponse :**

`git clone <URL>` copie intégralement le dépôt distant (fichiers + historique complet) dans un nouveau dossier local et configure **automatiquement** un dépôt distant nommé **`origin`** pointant vers l'URL clonée, ainsi que le suivi de la branche par défaut (ex. `main` suivant `origin/main`).

**Commande ou exemple :**

```bash
git remote -v
```

**Résultat observé :**

```text
origin  https://github.com/OurraiAsmae/TP_GiT.git (fetch)
origin  https://github.com/OurraiAsmae/TP_GiT.git (push)
```

---

### Q19. Pourquoi un fichier committé localement n’apparaît-il pas sur GitHub tant qu’il n’y a pas de push ?

**Réponse :**

Parce que Git est un **gestionnaire de versions décentralisé (DVCS)** : `git commit` enregistre les modifications uniquement dans le **Repository local** (`.git` sur la machine de l'utilisateur). Aucune communication réseau n'a lieu lors d'un commit ; il faut explicitement exécuter `git push` pour transférer les nouveaux commits vers le dépôt distant GitHub.

---

### Q20. Décrire le rôle de git push origin master.

**Réponse :**

`git push origin master` envoie les commits locaux de la branche `master` (qui ne sont pas encore sur le serveur) vers le dépôt distant nommé `origin` afin de mettre à jour la branche distante `master` sur GitHub.

*(Dans notre dépôt `TP_GiT`, la branche par défaut étant `main`, la commande équivalente utilisée est `git push origin main`.)*

---

### Q21. Décrire le rôle de git pull dans la seconde copie tmp.

**Réponse :**

Dans la seconde copie `tmp/TP_GiT`, `git pull` synchronise le dépôt local avec le dépôt distant `origin`. Techniquement, `git pull` enchaîne deux opérations :
1. `git fetch` : télécharge les nouveaux commits présents sur GitHub sans modifier le répertoire de travail.
2. `git merge` : fusionne ces nouveautés dans la branche locale courante pour mettre à jour les fichiers.

---

### Q22. Dans tmp, après suppression de description.txt, proposer 2 façons de le récupérer (dont git checkout).

**Réponse :**

Tant que la suppression n'a pas été committée et que `description.txt` existe dans le dernier commit local :

1. **Avec `git checkout`** : restaure le fichier depuis l'index / le dernier commit (`HEAD`).
2. **Avec `git restore`** (commande moderne recommandée depuis Git 2.23) ou **`git reset --hard HEAD`** (si l'on veut réinitialiser tout le répertoire de travail au dernier commit — plus radical).

**Commande ou exemple :**

```bash
# Méthode 1 : git checkout
git checkout -- description.txt

# Méthode 2 : git restore (moderne et ciblée sur le fichier)
git restore description.txt
```

---

### Q23. Pourquoi une seconde copie clonée avant le push ne contient pas les derniers commits ?

**Réponse :**

Parce que `git clone` récupère l'état du dépôt distant **au moment précis du clone**. Si les derniers commits de la première copie n'avaient pas encore été poussés (`git push`) vers GitHub, ils n'existaient que localement dans la première copie ; le serveur distant ne les connaissait donc pas encore au moment du clone. Un `git pull` ultérieur (après le `push`) est nécessaire pour les récupérer.

---

### Q24. Dans le dépôt cc, comment vérifier la branche courante et comment Git l’affiche ?

**Réponse :**

On utilise `git branch` ou `git status` :
- `git branch` liste toutes les branches locales et place un astérisque **`*`** devant la branche courante (souvent colorée en vert).
- `git status` affiche en première ligne `On branch <nom_branche>`.

**Commande ou exemple :**

```bash
git branch
# * master
#   fr-main

git status
# On branch master
```

---

### Q25. Expliquer ce que fait git branch fr-main (création vs bascule).

**Réponse :**

`git branch fr-main` **crée uniquement** une nouvelle branche nommée `fr-main` pointant sur le commit courant (`HEAD`), **sans basculer dessus**. La branche active reste donc `master` (toujours marquée par `*`). Pour travailler sur `fr-main`, il faut ensuite exécuter `git checkout fr-main` (ou combiner création et bascule avec `git checkout -b fr-main` / `git switch -c fr-main`).

---

### Q26. Expliquer l’usage de git checkout fr-main et son lien avec la commande utilisée pour voyager dans le temps.

**Réponse :**

`git checkout fr-main` bascule le pointeur `HEAD` sur la branche `fr-main` et met à jour le Working directory avec les fichiers de cette branche.

**Lien avec le voyage dans le temps (`git checkout <COMMIT_ID>`) :** c'est la même commande de déplacement de `HEAD`, mais avec une différence fondamentale :
- Avec un **nom de branche** (`git checkout fr-main`), `HEAD` reste **attaché** à la branche : les prochains commits feront avancer `fr-main`.
- Avec un **hash de commit** (`git checkout <COMMIT_ID>`), `HEAD` devient **détaché** (*detached HEAD*), ce qui sert uniquement à consulter un état passé.

---

### Q27. Justifier l’exigence “3 commits, un par println” et proposer des messages de commit adaptés.

**Réponse :**

Exiger un commit distinct pour chaque ligne `System.out.println(...)` applique rigoureusement le principe du **commit atomique** : chaque incrément fonctionnel minimal est tracé, testable et réversible indépendamment dans l'historique. Cela entraîne également à discipliner son cycle `modification → git diff → git add → git commit`.

**Commande ou exemple (messages utilisés dans notre implémentation) :**

```bash
git commit -m "Ajout méthode main"
git commit -m "Affiche 1"
git commit -m "Affiche 2"
git commit -m "Affiche 3"
```

**Résultat observé :**

Dans [cc/historique_cc.txt](cc/historique_cc.txt), les 4 commits atomiques sur `fr-main` sont bien présents : `4a13f58` (`Ajout méthode main`), `1d2779c` (`Affiche 1`), `86e4e8a` (`Affiche 2`), `94bc704` (`Affiche 3`).

---

### Q28. Expliquer pourquoi le merge n’est pas symétrique (fr-main → master vs master → fr-main).

**Réponse :**

La commande `git merge <branche_source>` intègre les commits de `<branche_source>` dans la **branche courante** uniquement : seule la branche courante avance, la branche source n'est pas modifiée.

- Être sur `master` et exécuter `git merge fr-main` (`fr-main → master`) met à jour `master` avec les développements de `fr-main` (intégration finale sur la branche principale).
- Être sur `fr-main` et exécuter `git merge master` (`master → fr-main`) met à jour la branche de travail `fr-main` avec les nouveautés de `master`, mais `master` ne reçoit **aucune** des modifications de `fr-main`.

---

### Q29. Décrire ce qu’est un commit de merge et comment le repérer dans l’historique.

**Réponse :**

Un **commit de merge** est un commit spécial créé lors de la fusion de deux branches ayant divergé (ou lors d'un merge sans *fast-forward*). Contrairement à un commit ordinaire qui n'a qu'un seul parent, un commit de merge possède **au moins deux commits parents** (le dernier commit de la branche cible et le dernier commit de la branche fusionnée).

**Comment le repérer dans l'historique :**
- Dans `git log`, la présence de la ligne `Merge: <hash_parent1> <hash_parent2>` et généralement d'un message de type `Merge branch '<nom>'`.
- Dans `git log --graph`, la convergence de deux traits (`|\` et `|/`) qui rejoignent le même nœud `*`.

**Résultat observé :**

Extrait réel issu de [cc/historique_cc.txt](cc/historique_cc.txt) :

```text
*   commit b3f3f3ef504b5c946c16b1bf776b29f298433130
|\  Merge: 8b61ae5 94bc704
| | Author: OurraiAsmae <ourrasmae@gmail.com>
| |
| |     Merge branch 'fr-main'
```
