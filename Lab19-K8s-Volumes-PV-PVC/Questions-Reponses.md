# Lab 19 — Persistance des données avec Kubernetes : Volumes, PV, PVC et StorageClass

## Questions et réponses

> **Note :** La section Lab 19 du PDF (`devops_Lab_Instructions.pdf`, pages 297–315) contient des questions directrices intégrées dans ses sous-titres. Leur formulation originale est conservée ci-dessous.

---

### Q1. Pourquoi les données disparaissent-elles ? *(p. 298)*

**Réponse :**

Dans Kubernetes, un Pod est une entité **éphémère**. Lors d'un redémarrage, d'un crash, d'une mise à jour (Rolling Update) ou d'un scaling, Kubernetes détruit le conteneur ainsi que son système de fichiers interne. Toute donnée écrite localement (par exemple dans `/var/lib/mysql`) sans volume persistant est donc définitivement perdue.

---

### Q2. Qu'est-ce qu'un Volume ? *(p. 298)*

**Réponse :**

Un `Volume` Kubernetes est un répertoire déclaré au niveau du Pod (`spec.volumes`) et monté dans un ou plusieurs conteneurs (`volumeMounts`). Selon son type, sa durée de vie varie :
- **`emptyDir`** : éphémère, partagé entre conteneurs d'un même Pod, supprimé avec le Pod.
- **`configMap` / `secret`** : injecte de la configuration ou des certificats sous forme de fichiers.
- **`persistentVolumeClaim`** : relie le Pod à un stockage persistant dont le cycle de vie est indépendant du Pod.

---

### Q3. Qu'est-ce qu'un PVC ? *(p. 300)*

**Réponse :**

Un `PersistentVolumeClaim` (PVC) est une **demande de stockage** formulée par un développeur ou une application (taille demandée, mode d'accès comme `ReadWriteOnce`, `storageClassName`). Il sert d'abstraction entre le Pod et le stockage réel (`PersistentVolume`, PV) : le Pod ne référence jamais le PV directement, mais uniquement le PVC (`Pod → PVC → PV`), ce qui rend les manifests portables d'un cluster local (Minikube) vers un cluster cloud (AWS EBS, GCP PD, Azure Disk).

**Résultat observé :**

```text
NAME                   STATUS   VOLUME                                     CAPACITY   ACCESS MODES   STORAGECLASS
pvc-dynamic-standard   Bound    pvc-ec311109-f14d-4813-bcb4-c274e1096d43   3Gi        RWO            standard
pvc-mysql              Bound    pv-mysql-lab19                             5Gi        RWO            manual
```

---

### Q4. Qu'est-ce qu'une StorageClass ? *(p. 312)*

**Réponse :**

Une `StorageClass` définit un **provisionneur de stockage** (ex. `k8s.io/minikube-hostpath`, `kubernetes.io/aws-ebs`, `pd.csi.storage.gke.io`) ainsi que ses paramètres (type de disque SSD/HDD, `reclaimPolicy`, `volumeBindingMode`). Elle active le **provisionnement dynamique** : dès qu'un PVC référence cette `storageClassName`, Kubernetes crée automatiquement un `PersistentVolume` correspondant sans intervention manuelle de l'administrateur.

---

### Points complémentaires pour l'oral

- **Quels sont les 3 états principaux d'un PV ?**
  - `Available` : libre, prêt à être lié à un PVC.
  - `Bound` : associé à un PVC.
  - `Released` : le PVC a été supprimé, mais le PV attend un nettoyage manuel (cas de `reclaimPolicy: Retain`).
- **Quelle différence entre `reclaimPolicy: Retain` et `Delete` ?**
  - `Retain` conserve les données physiques après suppression du PVC (recommandé pour les bases de données critiques).
  - `Delete` supprime automatiquement le PV et le disque sous-jacent dès la suppression du PVC (pratique pour les environnements temporaires/dev).
- **Que signifie `ReadWriteOnce` (RWO) ?**
  Le volume peut être monté en lecture/écriture par **un seul nœud** à la fois (cas standard des bases de données comme MySQL/PostgreSQL).
