# Validation du Lab 15 — Introduction à Kubernetes

## Environnement vérifié
- **Cluster** : Minikube `v1.28.3` (`Ready`, `control-plane`) | **Client** : `kubectl v1.36.1` | **Namespaces isolés** : `lab15-k8s` / `lab15-check`

## Vérification des exigences
- [x] Cluster inspecté (`kubectl get nodes`, `minikube status`).
- [x] Pod `mon-premier-pod` déployé (`1/1 Running`), logs consultés, Pod supprimé.
- [x] Deployment `deployment-nginx` déployé (`3/3 Running`), scalé `3 → 5 → 1`.
- [x] Service `service-nginx` (`NodePort`, `80:30177/TCP`) créé et Endpoint vérifié (`10.244.0.30:80`).
- [x] Auto-réparation (*self-healing*) prouvée après `kubectl delete pod` d'un Pod du Deployment.
- [x] Namespaces temporaires supprimés proprement ; documentation complète rédigée.

## Conclusion
**Statut technique final : VALIDÉ SUR MINIKUBE.**
