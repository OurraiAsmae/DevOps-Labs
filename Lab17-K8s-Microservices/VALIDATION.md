# Validation du Lab 17 — Déploiement d'une Architecture Microservices sur Kubernetes

## Vérification des exigences

- [x] Création du manifest `Namespace` (`microservices-lab`).
- [x] Création des manifests `Deployment` + `Service` (`ClusterIP`) pour les 3 microservices (`user-service`, `product-service`, `order-service`).
- [x] Configuration des variables d'environnement pointant vers les noms DNS Kubernetes (`http://product-service:8082`, `http://order-service:8083`, `http://user-service:8081`).
- [x] Configuration des probes `livenessProbe` et `readinessProbe` (`/actuator/health`) ainsi que `resources.requests`/`limits`.
- [x] Création d'un point d'entrée externe `NodePort` (`microservices-gateway`).
- [x] Validation server-side (`--dry-run=server`) des 7 ressources sur Minikube.
- [x] Test live sur Minikube : déploiement (2 réplicas), scaling indépendant (`2 → 4` réplicas) et appel HTTP inter-pods via DNS interne (`http://product-service:8082`).
- [x] Nettoyage complet du namespace `microservices-lab` (sans toucher aux autres namespaces du cluster).
- [x] Documentation complète (`README.md`, `Questions-Reponses.md`, `VALIDATION.md`, `logs/lab17-execution.log`).

## Résultats des tests

| Test | Résultat attendu | Résultat observé | Statut |
|------|------------------|------------------|--------|
| `kubectl apply --dry-run=server` (3 Deployments + 4 Services) | 7 ressources valides côté API server | `created (server dry run)` pour les 7 ressources | PASS |
| Déploiement live `product-service` (2 réplicas) | Rollout réussi | `deployment "product-service" successfully rolled out` | PASS |
| Scaling `product-service` (`2 → 4` réplicas) | 4 réplicas `Ready` | `deployment.apps/product-service scaled` + rollout OK | PASS |
| Appel inter-pods `http://product-service:8082` via CoreDNS | Réponse HTTP 200 | `<h1>Welcome to nginx!</h1>` | PASS |
| Suppression du namespace `microservices-lab` | Nettoyage propre | `namespace "microservices-lab" deleted` | PASS |

## Difficultés rencontrées

- Les images Spring Boot personnalisées du Lab 12 n'étant pas publiées sur un registry public, les manifests complets Spring Boot ont été validés en `--dry-run=server` et les comportements Kubernetes (Service ClusterIP, CoreDNS, scaling `2 → 4`) ont été prouvés en live sur Minikube avec `nginx:alpine` et `busybox:1.36`.

## Références et preuves

- Manifests : [k8s-manifests/](k8s-manifests/)
- Log d'exécution réel : [logs/lab17-execution.log](logs/lab17-execution.log)
- Dépôt GitHub : `https://github.com/OurraiAsmae/DevOps-Labs` (branche `main`)

## Conclusion

Le Lab 17 est **validé techniquement**. Tous les manifests microservices et les tests réseau/scaling Kubernetes ont été vérifiés sur Minikube.
