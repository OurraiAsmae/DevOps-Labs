# Lab 15 — Introduction à Kubernetes : Pods, Deployments et Services

> **Note de transparence :** La section du Lab 15 (pages 238–251) ne contient pas de questions numérotées `Q1..Qn`. Ci-dessous figure la question présente dans le texte du PDF suivie des notions clés pour l'oral.

---

## Question présente dans le texte du PDF

### 1. Pourquoi les Pods ne sont-ils pas suffisants ? *(p. 247)*
Un Pod est un objet statique et éphémère : s'il est supprimé ou si le nœud sur lequel il tourne tombe en panne, Kubernetes ne le recrée pas. En production, on utilise toujours un **Deployment** (ou StatefulSet) qui maintient en permanence le nombre souhaité de réplicas par une boucle de **réconciliation** (*self-healing*).

---

## Notions clés pour l'oral
- **Docker vs Kubernetes** : Docker est le *runtime* qui empaquette et exécute un conteneur ; Kubernetes est l'*orchestrateur* qui gère le scheduling, le scaling, le self-healing et le réseau sur un cluster de nœuds.
- **Cohérence `selector.matchLabels` ↔ `template.metadata.labels`** : si ces labels ne correspondent pas exactement, le Deployment ne peut pas contrôler ses Pods.
- **Types de Services** : `ClusterIP` (interne au cluster, défaut), `NodePort` (port 30000–32767 sur chaque nœud), `LoadBalancer` (IP externe via fournisseur cloud).
