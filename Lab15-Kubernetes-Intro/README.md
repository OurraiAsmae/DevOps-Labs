# Lab 15 — Introduction à Kubernetes : Pods, Deployments et Services

## 1. Objectifs

- Différencier **Docker** (runtime de conteneur) et **Kubernetes** (orchestrateur de cluster).
- Inspecter un cluster Minikube (`kubectl cluster-info`, `kubectl get nodes`, `kubectl describe node`).
- Déployer et gérer un **Pod** (`pod-nginx.yaml`), consulter ses logs et le supprimer.
- Déployer un **Deployment** (`deployment-nginx.yaml`, 3 réplicas), exposer via un **Service NodePort** (`service-nginx.yaml`), scaler (`3 → 5 → 1`) et prouver l'**auto-réparation (self-healing)**.

## 2. Architecture Kubernetes (Lab 15)

```mermaid
flowchart LR
    SVC["Service NodePort<br/>service-nginx (:80 -> :30177)"] --> P1["Pod 1 (nginx:alpine)"]
    SVC --> P2["Pod 2 (nginx:alpine)"]
    SVC --> P3["Pod 3 (nginx:alpine)"]
    DEP["Deployment<br/>deployment-nginx (replicas: 3)"] -.->|"réconciliation"| P1
    DEP -.-> P2
    DEP -.-> P3
```

## 3. Manifestes & résultats observés (Minikube `v1.28.3`)

- [manifests/pod-nginx.yaml](manifests/pod-nginx.yaml) : `1/1 Running` en 2 s, logs Nginx vérifiés.
- [manifests/deployment-nginx.yaml](manifests/deployment-nginx.yaml) : `3/3` → scaling `5/5` → `1/1` → suppression manuelle d'un Pod → auto-réparation immédiate.
- [manifests/service-nginx.yaml](manifests/service-nginx.yaml) : `NodePort 10.106.175.156:80 → 30177`, Endpoint `10.244.0.30:80` vérifié.

## 4. Problème rencontré et solution

- **Port `30080` déjà alloué sur le cluster Minikube** : `nodePort: 30080` a été retiré de `service-nginx.yaml` pour laisser Kubernetes attribuer automatiquement un NodePort libre (`30177`), sans toucher aux autres namespaces du cluster.

## 5. Documentation complémentaire

- [Questions-Reponses.md](Questions-Reponses.md) | [VALIDATION.md](VALIDATION.md) | [logs/lab15-execution.log](logs/lab15-execution.log)
