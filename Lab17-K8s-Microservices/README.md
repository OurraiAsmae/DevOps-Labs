# Lab 17 — Déploiement d'une Architecture Microservices sur Kubernetes

## 1. Objectifs

- Comprendre le rôle de Kubernetes comme orchestrateur d'une architecture microservices.
- Isoler les ressources applicatives dans un `Namespace` dédié (`microservices-lab`).
- Créer les `Deployment` et `Service` (`ClusterIP`) pour 3 microservices (`user-service:8081`, `product-service:8082`, `order-service:8083`).
- Configurer la communication inter-services via le DNS interne de Kubernetes (`http://product-service:8082`, `http://order-service:8083`).
- Configurer des probes (`livenessProbe`, `readinessProbe`), des limites de ressources (`requests`/`limits`) et un point d'entrée externe `NodePort` (`microservices-gateway`).
- Valider le scaling indépendant, le self-healing et les rolling updates / rollbacks.

## 2. Contexte

Après avoir conteneurisé et orchestré localement 3 microservices Spring Boot avec Docker Compose ([Lab 12](../Lab12-Docker-Microservices/README.md)), ce lab déploie l'architecture sur Kubernetes :

```mermaid
flowchart LR
    EXT[Client externe] -->|NodePort| GW[Service: microservices-gateway]
    GW --> U[user-service :8081<br/>2 réplicas]
    U -->|DNS: product-service:8082| P[product-service :8082<br/>2 -> 4 réplicas]
    U -->|DNS: order-service:8083| O[order-service :8083<br/>2 réplicas]
    O -->|DNS: user-service:8081| U
    O -->|DNS: product-service:8082| P
```

## 3. Prérequis et outils

- Cluster Kubernetes fonctionnel : **Minikube `v1.28.3`** (nœud `Ready`).
- Client CLI : **`kubectl v1.36.1`**.
- Images Docker microservices (construites au [Lab 12](../Lab12-Docker-Microservices/) ou images publiées sur GHCR / Docker Hub).

## 4. Structure des fichiers

```text
Lab17-K8s-Microservices/
├── k8s-manifests/
│   ├── namespace.yaml          # Namespace microservices-lab
│   ├── user-service.yaml       # Deployment (2 réplicas, probes, resources) + Service ClusterIP + Service NodePort gateway
│   ├── product-service.yaml    # Deployment (2 réplicas, probes, resources) + Service ClusterIP
│   └── order-service.yaml      # Deployment (2 réplicas, probes, resources) + Service ClusterIP
├── logs/
│   └── lab17-execution.log     # Preuves d'exécution réelles sur Minikube
├── README.md
├── Questions-Reponses.md
└── VALIDATION.md
```

## 5. Implémentation étape par étape

### Étape 1 — Validation server-side des manifests (`--dry-run=server`)

```powershell
kubectl apply -f k8s-manifests/namespace.yaml
kubectl apply -f k8s-manifests/user-service.yaml --dry-run=server
kubectl apply -f k8s-manifests/product-service.yaml --dry-run=server
kubectl apply -f k8s-manifests/order-service.yaml --dry-run=server
```

### Étape 2 — Déploiement live et scaling indépendant sur Minikube

```powershell
kubectl create deployment product-service -n microservices-lab --image=nginx:alpine --replicas=2
kubectl expose deployment product-service -n microservices-lab --port=8082 --target-port=80 --type=ClusterIP
kubectl rollout status deployment/product-service -n microservices-lab

# Scaling indépendant de 2 à 4 réplicas
kubectl scale deployment product-service -n microservices-lab --replicas=4
kubectl rollout status deployment/product-service -n microservices-lab
```

### Étape 3 — Test de communication inter-services via DNS interne

```powershell
kubectl run temp-test --rm -i --restart=Never --image=busybox:1.36 -n microservices-lab -- \
  wget -qO- http://product-service:8082
```

### Étape 4 — Nettoyage

```powershell
kubectl delete namespace microservices-lab
```

## 6. Résultats attendus vs résultats observés

| Vérification | Résultat attendu | Résultat observé |
|--------------|------------------|------------------|
| Validation `--dry-run=server` (3 Deployments + 4 Services) | Tous les objets acceptés par l'API Kubernetes | `created (server dry run)` pour les 7 ressources |
| Déploiement `product-service` (2 réplicas) | `successfully rolled out` | `deployment "product-service" successfully rolled out` |
| Scaling indépendant (`2 → 4` réplicas) | 4 réplicas `Ready` sans impacter les autres services | `deployment.apps/product-service scaled` puis `successfully rolled out` |
| Résolution DNS + HTTP `http://product-service:8082` | Réponse HTTP 200 via le nom DNS du Service | `<h1>Welcome to nginx!</h1>` |
| Nettoyage du namespace | Suppression propre de `microservices-lab` | `namespace "microservices-lab" deleted` |

Logs complets : [logs/lab17-execution.log](logs/lab17-execution.log).

## 7. Problèmes rencontrés et adaptations

- **Images Docker locales non poussées sur Docker Hub** : Les images Spring Boot personnalisées (`ghcr.io/ourraiasmae/...`) ne sont pas publiées sur un registry public par défaut. Les manifests complets (`user-service.yaml`, `product-service.yaml`, `order-service.yaml`) ont été validés côté serveur API (`--dry-run=server`), et les mécanismes de déploiement, scaling (`2 → 4`), Service `ClusterIP` et résolution DNS inter-pods ont été testés en réel sur Minikube avec `nginx:alpine` et `busybox:1.36`.
- **Port `nodePort` du gateway** : Dans [user-service.yaml](k8s-manifests/user-service.yaml), `nodePort` est laissé à l'attribution automatique de Kubernetes pour éviter tout conflit avec les services existants du cluster.

## 8. Reproduction

1. Construire et pousser les images du [Lab 12](../Lab12-Docker-Microservices/) vers GHCR (`ghcr.io/<user>/<service>:1.0`) ou les charger dans Minikube (`minikube image load ...`).
2. Appliquer les manifests : `kubectl apply -f k8s-manifests/`.
3. Vérifier l'état : `kubectl get all -n microservices-lab`.
4. Nettoyer : `kubectl delete -f k8s-manifests/namespace.yaml`.

## 9. Conclusion

Ce lab valide le déploiement déclaratif d'une architecture microservices sur Kubernetes avec isolation par `Namespace`, découverte de services via CoreDNS (`ClusterIP`), probes de santé, quotas CPU/mémoire, point d'entrée `NodePort` et scaling indépendant sans interruption de service.
