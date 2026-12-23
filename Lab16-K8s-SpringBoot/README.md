# Lab 16 — Déploiement d'une Application Spring Boot sur Kubernetes

## 1. Objectifs

- Déployer une application Spring Boot sur Kubernetes via `Deployment` (`replicas: 2`, `readinessProbe`, `livenessProbe`, stratégie `RollingUpdate`) et `Service` (`NodePort`).
- Maîtriser le scaling (`kubectl scale` `2 → 5 → 2`), le **Rolling Update** sans interruption et le **Rollback** (`kubectl rollout undo`, `kubectl rollout history`) après simulation d'une image défectueuse (`ErrImagePull`).
- Diagnostiquer les incidents avec `kubectl get events --sort-by='.lastTimestamp'`.

## 2. Manifestes & résultats vérifiés sur Minikube (`v1.28.3`)

- [manifests/deployment.yaml](manifests/deployment.yaml) : Deployment Spring Boot (`ghcr.io/ourraiasmae/lab14-spring-app:latest`, 2 réplicas, `maxSurge: 1`, `maxUnavailable: 0`, probes HTTP `/hello`) validé par `kubectl apply --dry-run=server`.
- [manifests/service.yaml](manifests/service.yaml) : Service `NodePort` (`80 → 8080`) validé par `kubectl apply --dry-run=server`.
- **Tests live sur Minikube (`lab16-k8s`)** : déploiement `2/2`, scaling `2 → 5 → 2`, rolling update `v2` sans coupure, simulation d'image cassée (`ErrImagePull` / `ImagePullBackOff` sans impact sur les 2 pods sains), rollback `kubectl rollout undo` (révisions `1, 3, 4`), inspection des événements et suppression du namespace.

## 3. Documentation complémentaire

- [Questions-Reponses.md](Questions-Reponses.md) | [VALIDATION.md](VALIDATION.md) | [logs/lab16-execution.log](logs/lab16-execution.log)
