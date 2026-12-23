# Lab 19 — Persistance des données avec Kubernetes : Volumes, PV, PVC et StorageClass

## 1. Objectifs

- Comprendre pourquoi le stockage interne d'un conteneur Kubernetes est éphémère et disparaît lors de la suppression d'un Pod.
- Maîtriser la chaîne d'abstraction **Pod → PVC → PV → Stockage physique**.
- Provisionner un `PersistentVolume` (PV) statique (`hostPath`, `Retain`) et le lier à un `PersistentVolumeClaim` (PVC).
- Utiliser une `StorageClass` (`standard`, provisionneur `k8s.io/minikube-hostpath`) pour le provisionnement dynamique d'un PVC de 3 GiB (exercice final).
- Définir le déploiement d'une base MySQL (`mysql:8.0`) combinant `PVC` + `Secret` + `Service ClusterIP`.
- Prouver la persistance réelle des données sur Minikube après suppression complète du Pod émetteur et lecture depuis un nouveau Pod.

## 2. Architecture du stockage persistant

```mermaid
flowchart LR
    APP[Application Spring Boot] -->|Service: mysql-service:3306| POD[Pod MySQL / Writer-Reader]
    POD -->|volumeMount /var/lib/mysql ou /mnt/data| PVC[PersistentVolumeClaim<br/>pvc-mysql / pvc-dynamic-standard]
    PVC -->|Binding RWO| PV[PersistentVolume<br/>pv-mysql-lab19 ou PV dynamique]
    SC[StorageClass: standard<br/>k8s.io/minikube-hostpath] -.->|Provisionnement dynamique| PV
    SEC[Secret: mysql-pass] -.->|secretKeyRef| POD
```

## 3. Prérequis et outils

- Cluster Kubernetes fonctionnel : **Minikube `v1.28.3`** (StorageClass `standard` par défaut active).
- Client CLI : **`kubectl v1.36.1`**.

## 4. Structure des fichiers

```text
Lab19-K8s-Volumes-PV-PVC/
├── manifests/
│   ├── pv-pvc-mysql.yaml           # PV statique (5Gi, RWO, Retain, manual) + PVC statique (pvc-mysql)
│   ├── pvc-dynamic-standard.yaml   # PVC dynamique de 3Gi sur StorageClass standard (exercice final)
│   └── mysql-deployment.yaml       # Deployment MySQL 8.0 (PVC + Secret mysql-pass) + Service ClusterIP
├── logs/
│   └── lab19-execution.log         # Preuves d'exécution réelles sur Minikube
├── README.md
├── Questions-Reponses.md
└── VALIDATION.md
```

## 5. Implémentation étape par étape

### Étape 1 — Vérification de la StorageClass et création des PV/PVC

```powershell
kubectl get storageclass
kubectl create namespace lab19-storage
kubectl apply -n lab19-storage -f manifests/pv-pvc-mysql.yaml
kubectl apply -n lab19-storage -f manifests/pvc-dynamic-standard.yaml
kubectl get pv pv-mysql-lab19
kubectl get pvc -n lab19-storage
```

### Étape 2 — Preuve de persistance après suppression du Pod

Un premier Pod (`writer-pod`) monte `pvc-dynamic-standard` sur `/mnt/data`, écrit deux enregistrements produits (`1,Laptop,1200` et `2,Mouse,25`), puis est **supprimé**. Un second Pod (`reader-pod`) monte ensuite le même PVC et vérifie que les données sont intactes :

```powershell
# Écriture par writer-pod puis suppression
kubectl delete pod writer-pod -n lab19-storage

# Lecture par reader-pod sur le même PVC
kubectl logs reader-pod -n lab19-storage
```

### Étape 3 — Validation du Deployment + Service MySQL

```powershell
kubectl apply -n lab19-storage -f manifests/mysql-deployment.yaml --dry-run=server
```

### Étape 4 — Nettoyage

```powershell
kubectl delete namespace lab19-storage
kubectl delete pv pv-mysql-lab19
```

## 6. Résultats attendus vs résultats observés

| Vérification | Résultat attendu | Résultat observé |
|--------------|------------------|------------------|
| StorageClass par défaut | `standard (default)` avec `k8s.io/minikube-hostpath` | `standard (default)  k8s.io/minikube-hostpath  Delete  Immediate` |
| Binding statique (`pv-mysql-lab19` ↔ `pvc-mysql`) | Statut `Bound` (5Gi, RWO, `Retain`) | `pv-mysql-lab19` & `pvc-mysql` : `Bound` |
| Provisionnement dynamique (`pvc-dynamic-standard`) | PV créé automatiquement (3Gi, RWO, `standard`) | `Bound` vers `pvc-ec311109-f14d-4813-bcb4-c274e1096d43` (3Gi) |
| Persistance après `kubectl delete pod writer-pod` | `reader-pod` retrouve les 2 enregistrements | `1,Laptop,1200` et `2,Mouse,25` lus intacts par `reader-pod` |
| Validation `mysql-deployment.yaml` (`--dry-run=server`) | Deployment + Service valides | `deployment.apps/mysql-deploy` et `service/mysql-service` `created (server dry run)` |
| Nettoyage complet | Suppression de `lab19-storage` et `pv-mysql-lab19` | `namespace "lab19-storage" deleted`, `persistentvolume "pv-mysql-lab19" deleted` |

Logs complets : [logs/lab19-execution.log](logs/lab19-execution.log).

## 7. Problèmes rencontrés et solutions

- **Échappement JSON sous PowerShell avec `kubectl run --overrides`** : PowerShell altérant les guillemets dans `--overrides`, les Pods de test `writer-pod` et `reader-pod` ont été créés proprement via des manifests YAML transmis à `kubectl apply -f -`.
- **Ordre de nettoyage des ressources cluster-scoped** : Un `PersistentVolume` n'appartient à aucun namespace ; il faut donc supprimer explicitement `pv-mysql-lab19` après la suppression du namespace `lab19-storage`.

## 8. Conclusion

Ce dernier lab clôt le parcours Kubernetes en démontrant concrètement la persistance des données via les abstractions `PV`, `PVC` et `StorageClass` (statique et dynamique), garantissant la survie des données applicatives au cycle de vie éphémère des Pods.
