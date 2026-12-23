# Lab 16 — Déploiement d'une Application Spring Boot sur Kubernetes

> **Note de transparence :** La section du Lab 16 (pages 252–267) ne contient pas de questions numérotées `Q1..Qn`. Ci-dessous figurent les questions présentes dans les titres du PDF suivies des notions clés pour l'oral.

---

## Questions présentes dans le texte du PDF

### 1. Pourquoi un Deployment plutôt qu'un Pod ? *(p. 257)*
Un Pod est éphémère et non recréé automatiquement en cas de panne. Le Deployment assure la haute disponibilité (maintien du nombre de réplicas), les mises à jour progressives (*Rolling Update*) et les retours arrière (*Rollback*).

### 2. Comment le Service fonctionne-t-il ? *(p. 258)*
Le Service fournit une IP virtuelle stable (`ClusterIP`) et un nom DNS interne, et répartit automatiquement le trafic vers tous les Pods sains correspondant à son `selector` (en retirant tout Pod dont la `readinessProbe` échoue).

### 3. Pourquoi le Scaling est-il important ? *(p. 262)*
Il permet d'absorber instantanément les pics de charge sans redémarrer l'application (manuellement via `kubectl scale` ou automatiquement en production via `HorizontalPodAutoscaler` / HPA).

---

## Notions clés pour l'oral
- **`maxSurge` / `maxUnavailable`** : contrôlent la vitesse et la disponibilité d'un Rolling Update (ici `maxUnavailable: 0` garantit zéro coupure).
- **`kubectl rollout undo` & `rollout history`** : Kubernetes conserve 10 révisions par défaut (`revisionHistoryLimit`) pour revenir en quelques secondes à une version saine en cas de `CrashLoopBackOff` ou `ErrImagePull`.
- **Événements Kubernetes** : `Scheduled`, `Pulled`, `Created`, `Started`, `BackOff`, `Unhealthy` (conservés 1 heure par défaut).
