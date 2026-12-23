# Validation du Lab 16 — Spring Boot sur Kubernetes

## Vérification des exigences
- [x] Manifestes `deployment.yaml` (2 réplicas, `RollingUpdate`, `livenessProbe`, `readinessProbe`) et `service.yaml` (`NodePort`) créés et validés (`kubectl apply --dry-run=server`).
- [x] Scaling `2 → 5 → 2` vérifié sur Minikube `v1.28.3`.
- [x] Rolling Update `v2` sans coupure vérifié (`kubectl rollout status`).
- [x] Simulation de version cassée (`ErrImagePull` / `ImagePullBackOff`) et Rollback (`kubectl rollout undo`, `rollout history`) vérifiés.
- [x] Événements Kubernetes inspectés (`kubectl get events --sort-by='.lastTimestamp'`) et namespace `lab16-k8s` nettoyé.

## Conclusion
**Statut technique final : VALIDÉ SUR MINIKUBE.**
