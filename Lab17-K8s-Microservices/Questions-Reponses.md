# Lab 17 — Déploiement d'une Architecture Microservices sur Kubernetes

## Questions et réponses

> **Note :** La section Lab 17 du PDF (`devops_Lab_Instructions.pdf`, pages 267–284) ne comporte pas de liste numérotée `Q1..Qn`. Les points ci-dessous synthétisent les questions conceptuelles et checkpoints techniques du lab pour la préparation à l'oral.

---

### 1. Pourquoi utiliser un `Namespace` dédié (`microservices-lab`) ?

**Réponse :**

Un `Namespace` isole logiquement les ressources (Pods, Deployments, Services, ConfigMaps) d'un projet ou d'un environnement au sein d'un même cluster Kubernetes. Il évite les collisions de noms, facilite l'application de quotas/RBAC et permet de nettoyer tout un environnement en une seule commande (`kubectl delete namespace microservices-lab`).

---

### 2. Pourquoi utiliser un `Service` de type `ClusterIP` pour la communication entre microservices ?

**Réponse :**

Les Pods sont éphémères et leur adresse IP change à chaque redémarrage ou scaling. Un `Service` `ClusterIP` fournit une IP virtuelle stable et un nom DNS interne (`product-service.microservices-lab.svc.cluster.local`, ou simplement `product-service` dans le même namespace) qui répartit automatiquement le trafic vers tous les Pods sains correspondants, tout en restant inaccessible depuis l'extérieur du cluster.

**Exemple observé :**

```powershell
wget -qO- http://product-service:8082
# Résultat : <h1>Welcome to nginx!</h1>
```

---

### 3. Quelle est la différence entre `livenessProbe` et `readinessProbe` ?

**Réponse :**

- **`livenessProbe`** : vérifie que le conteneur est toujours vivant et non bloqué (deadlock). En cas d'échec répété, Kubernetes **redémarre le conteneur**.
- **`readinessProbe`** : vérifie que le conteneur est prêt à recevoir du trafic (ex. Spring Boot a terminé son démarrage et `/actuator/health` répond `200 OK`). En cas d'échec, Kubernetes **retire le Pod des Endpoints du Service** sans le redémarrer.

---

### 4. Quel est l'intérêt du scaling indépendant dans une architecture microservices ?

**Réponse :**

Contrairement à un monolithe où il faut dupliquer toute l'application, Kubernetes permet de ne scaler que le microservice soumis à une forte charge (ex. `kubectl scale deployment product-service -n microservices-lab --replicas=4`), sans toucher à `user-service` ni `order-service`, et sans modifier leur configuration puisque le Service `ClusterIP` absorbe et répartit le trafic automatiquement.

---

### 5. Comment fonctionnent le self-healing, le Rolling Update et le Rollback ?

**Réponse :**

- **Self-healing** : si un Pod est supprimé ou crashe, le `ReplicaSet` géré par le `Deployment` recrée immédiatement un nouveau Pod pour maintenir le nombre de réplicas désiré.
- **Rolling Update** : lors d'un changement d'image (`1.0 → 1.1`), Kubernetes crée progressivement les nouveaux Pods avant de terminer les anciens (`maxSurge` / `maxUnavailable`), garantissant zéro temps d'arrêt.
- **Rollback** : en cas de régression, `kubectl rollout undo deployment <nom> -n microservices-lab` restaure immédiatement le `ReplicaSet` de la révision précédente.

---

### 6. Pourquoi définir `resources.requests` et `resources.limits` dans les manifests ?

**Réponse :**

- **`requests`** : garantit au Pod une quantité minimale de CPU et de mémoire utilisée par le `kube-scheduler` pour choisir un nœud adapté.
- **`limits`** : plafonne la consommation maximale (CPU bridé, dépassement mémoire → `OOMKilled`) afin qu'un microservice défaillant ne sature pas le nœud ni les autres services.
