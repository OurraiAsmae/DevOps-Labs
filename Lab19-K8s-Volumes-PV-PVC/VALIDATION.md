# Validation du Lab 19 — Persistance des données avec Kubernetes : Volumes, PV, PVC et StorageClass

## Vérification des exigences

- [x] Vérification de la `StorageClass` par défaut (`standard`, provisionneur `k8s.io/minikube-hostpath`).
- [x] Création d'un `PersistentVolume` statique (`pv-mysql-lab19`, 5Gi, `ReadWriteOnce`, `Retain`, `manual`) et liaison (`Bound`) avec `pvc-mysql`.
- [x] Création d'un `PersistentVolumeClaim` dynamique de 3Gi (`pvc-dynamic-standard`) utilisant la `StorageClass` `standard` (exercice final).
- [x] Preuve en live sur Minikube de la persistance des données : écriture de 2 produits par `writer-pod`, suppression de `writer-pod`, lecture intacte par `reader-pod` sur le même PVC.
- [x] Création et validation `--dry-run=server` du manifest `manifests/mysql-deployment.yaml` (`Deployment` MySQL 8.0 + `PVC` + `Secret` `mysql-pass` + `Service` `mysql-service`).
- [x] Nettoyage complet des ressources (`namespace lab19-storage` et `pv pv-mysql-lab19`) sans toucher aux autres namespaces du cluster.
- [x] Documentation complète (`README.md`, `Questions-Reponses.md`, `VALIDATION.md`, `logs/lab19-execution.log`).

## Résultats des tests

| Test | Résultat attendu | Résultat observé | Statut |
|------|------------------|------------------|--------|
| `kubectl get storageclass` | `standard (default)` présente | `standard (default)  k8s.io/minikube-hostpath  Delete` | PASS |
| Binding statique `pv-mysql-lab19` ↔ `pvc-mysql` | `Bound` (5Gi, RWO, `Retain`) | `Bound` (`lab19-storage/pvc-mysql`) | PASS |
| Provisionnement dynamique `pvc-dynamic-standard` (3Gi) | PV créé automatiquement et `Bound` | `Bound` (`pvc-ec311109-f14d-4813-bcb4-c274e1096d43`, 3Gi) | PASS |
| Persistance après `kubectl delete pod writer-pod` | `reader-pod` lit les données écrites par `writer-pod` | `1,Laptop,1200` et `2,Mouse,25` retrouvés intacts | PASS |
| `kubectl apply -f mysql-deployment.yaml --dry-run=server` | Deployment + Service acceptés | `deployment.apps/mysql-deploy` & `service/mysql-service` validés | PASS |
| Nettoyage `lab19-storage` + `pv-mysql-lab19` | Aucune ressource résiduelle du lab | `deleted` (cluster propre, `churn-mlops` intact) | PASS |

## Difficultés rencontrées

- L'option `--overrides` de `kubectl run` sous PowerShell provoquait une erreur JSON (`Invalid JSON Patch`). Résolu en appliquant des manifests YAML propres via `kubectl apply -f -` pour `writer-pod` et `reader-pod`.

## Références et preuves

- Manifests : [manifests/](manifests/)
- Log d'exécution réel : [logs/lab19-execution.log](logs/lab19-execution.log)
- Dépôt GitHub : `https://github.com/OurraiAsmae/DevOps-Labs` (branche `main`)

## Conclusion

Le Lab 19 est **validé techniquement**. Le provisionnement statique et dynamique (`PV`, `PVC`, `StorageClass`) ainsi que la persistance réelle des données après suppression de Pod ont été prouvés sur Minikube.
