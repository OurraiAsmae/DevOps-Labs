# Lab 18 — Configuration Kubernetes avec ConfigMaps et Secrets

## 1. Objectifs

- Distinguer la configuration applicative non sensible (`ConfigMap`) des données sensibles (`Secret`).
- Créer des `ConfigMap` et `Secret` via la CLI (`kubectl create`) et de manière déclarative (YAML).
- Injecter des valeurs dans un conteneur via `envFrom`, `env`/`valueFrom` (`secretKeyRef`) et via un montage de volume fichier (`/config/application.properties`).
- Modifier une configuration à chaud sans reconstruire l'image Docker et appliquer un `kubectl rollout restart`.
- Appliquer les bonnes pratiques de sécurité Git (ne jamais commiter de vrai `Secret`, utiliser `.gitignore` et un modèle `.example`).

## 2. Contexte

Une image Docker doit rester immuable et réutilisable entre les environnements (`dev`, `staging`, `prod`). Kubernetes permet de découpler totalement le code de sa configuration :

```mermaid
flowchart LR
    CM1[ConfigMap: app-config-file] -->|envFrom| POD[Pod: spring-boot-demo]
    CM2[ConfigMap: app-properties] -->|volumeMount /config| POD
    SEC[Secret: db-credentials] -->|valueFrom secretKeyRef| POD
```

## 3. Prérequis et outils

- Cluster Kubernetes fonctionnel : **Minikube `v1.28.3`**.
- Client CLI : **`kubectl v1.36.1`**.

## 4. Structure des fichiers

```text
Lab18-K8s-ConfigMaps-Secrets/
├── .gitignore                        # Exclut secret-db.yaml et *.secret.yaml
├── manifests/
│   ├── configmap-app.yaml            # ConfigMap déclaratif (APP_MESSAGE, APP_ENVIRONMENT)
│   ├── secret-db.yaml.example        # Modèle de Secret (sans vraies valeurs sensibles)
│   └── deployment.yaml               # Deployment consommant envFrom, secretKeyRef et volumeMount /config
├── logs/
│   └── lab18-execution.log           # Preuves d'exécution réelles sur Minikube
├── README.md
├── Questions-Reponses.md
└── VALIDATION.md
```

## 5. Implémentation étape par étape

### Étape 1 — Création des ConfigMaps et du Secret

```powershell
kubectl create namespace lab18-config

# ConfigMap déclaratif (YAML)
kubectl apply -n lab18-config -f manifests/configmap-app.yaml

# ConfigMap monté en fichier (application.properties)
kubectl create configmap app-properties -n lab18-config `
  --from-literal="application.properties=app.message=Bonjour depuis fichier ConfigMap!`napp.environment=production"

# Secret créé en CLI (jamais versionné en clair dans Git)
kubectl create secret generic db-credentials -n lab18-config `
  --from-literal=username=dbuser `
  --from-literal=password=SuperSecretPwd123
```

### Étape 2 — Déploiement et vérification des injections

```powershell
kubectl apply -n lab18-config -f manifests/deployment.yaml
kubectl rollout status deployment/spring-boot-demo -n lab18-config

$pod = kubectl get pods -n lab18-config -l app=spring-boot-demo -o jsonpath="{.items[0].metadata.name}"
kubectl exec -n lab18-config $pod -- sh -c 'echo "APP_MESSAGE=$APP_MESSAGE"; echo "APP_ENVIRONMENT=$APP_ENVIRONMENT"; echo "SPRING_DATASOURCE_USERNAME=$SPRING_DATASOURCE_USERNAME"'
kubectl exec -n lab18-config $pod -- cat /config/application.properties
```

### Étape 3 — Mise à jour à chaud sans rebuild + `rollout restart`

```powershell
# Patch du ConfigMap
kubectl patch configmap app-config-file -n lab18-config --type merge --patch-file patch.json

# Redémarrage contrôlé pour rafraîchir les variables d'environnement
kubectl rollout restart deployment/spring-boot-demo -n lab18-config
kubectl rollout status deployment/spring-boot-demo -n lab18-config
```

### Étape 4 — Nettoyage

```powershell
kubectl delete namespace lab18-config
```

## 6. Résultats attendus vs résultats observés

| Vérification | Résultat attendu | Résultat observé |
|--------------|------------------|------------------|
| Injection `envFrom` (`app-config-file`) | `APP_MESSAGE` et `APP_ENVIRONMENT` présents | `APP_MESSAGE=Bonjour depuis ConfigMap YAML!`, `APP_ENVIRONMENT=staging` |
| Injection `secretKeyRef` (`db-credentials`) | `SPRING_DATASOURCE_USERNAME=dbuser` et mot de passe injecté | `SPRING_DATASOURCE_USERNAME=dbuser`, `SECRET_INJECTED=OK` |
| Montage fichier `/config/application.properties` | Fichier lisible dans le conteneur | `app.message=Bonjour depuis fichier ConfigMap!` / `app.environment=production` |
| Patch ConfigMap + `rollout restart` | Nouvelle valeur prise en compte sans rebuild d'image | `APP_MESSAGE=Message mis a jour a chaud sans rebuild!` (Pod recréé `spring-boot-demo-7bfb79766d-gqtjb`) |
| Sécurité Git | Aucun fichier de secret réel versionné | `secret-db.yaml` ignoré par `.gitignore`, seul `secret-db.yaml.example` est versionné |

Logs complets : [logs/lab18-execution.log](logs/lab18-execution.log).

## 7. Problèmes rencontrés et solutions

- **Quoting JSON sous PowerShell avec `kubectl patch`** : PowerShell retire les guillemets doubles des chaînes JSON en ligne (`Error from server (BadRequest): invalid character 'd'...`). Solution : passer un fichier JSON temporaire avec `--patch-file`, ce qui fonctionne de façon fiable sous Windows.
- **Image de test** : L'image fictive du PDF (`myrepo/spring-boot-demo:latest`) n'existant pas sur Docker Hub, [manifests/deployment.yaml](manifests/deployment.yaml) utilise `nginx:alpine` afin de valider en conditions réelles les mécanismes Kubernetes (`envFrom`, `valueFrom.secretKeyRef`, `volumeMounts`, `rollout restart`).

## 8. Conclusion

Ce lab démontre la séparation complète entre l'image applicative et sa configuration Kubernetes, avec injection sécurisée des identifiants via `Secret`, montage de fichiers via `ConfigMap` et mise à jour sans reconstruction d'image.
