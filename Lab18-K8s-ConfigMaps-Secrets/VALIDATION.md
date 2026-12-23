# Validation du Lab 18 — Configuration Kubernetes avec ConfigMaps et Secrets

## Vérification des exigences

- [x] Création d'un `ConfigMap` déclaratif en YAML (`manifests/configmap-app.yaml`).
- [x] Création d'un `ConfigMap` à partir de propriétés montées en fichier (`/config/application.properties`).
- [x] Création d'un `Secret` (`db-credentials`) en CLI sans exposer de vrai secret dans Git.
- [x] Création d'un modèle `manifests/secret-db.yaml.example` et protection via `.gitignore`.
- [x] Injection combinée dans `manifests/deployment.yaml` : `envFrom` (`configMapRef`), `env`/`valueFrom` (`secretKeyRef`) et `volumeMounts` (`/config`).
- [x] Vérification en live sur Minikube des variables d'environnement et du fichier monté.
- [x] Modification à chaud du ConfigMap (`kubectl patch`) + `kubectl rollout restart` sans rebuild d'image, vérifiée sur le nouveau Pod.
- [x] Nettoyage complet du namespace `lab18-config`.
- [x] Documentation complète (`README.md`, `Questions-Reponses.md`, `VALIDATION.md`, `logs/lab18-execution.log`).

## Résultats des tests

| Test | Résultat attendu | Résultat observé | Statut |
|------|------------------|------------------|--------|
| Déploiement initial avec ConfigMaps + Secret | Pod `Running`, rollout OK | `deployment "spring-boot-demo" successfully rolled out` | PASS |
| Variables `envFrom` + `secretKeyRef` | `APP_MESSAGE`, `APP_ENVIRONMENT`, `SPRING_DATASOURCE_USERNAME` injectés | `APP_MESSAGE=Bonjour depuis ConfigMap YAML!`, `APP_ENVIRONMENT=staging`, `SPRING_DATASOURCE_USERNAME=dbuser`, `SECRET_INJECTED=OK` | PASS |
| Montage fichier `/config/application.properties` | Contenu lisible dans le conteneur | `app.message=Bonjour depuis fichier ConfigMap!` / `app.environment=production` | PASS |
| Patch ConfigMap + `rollout restart` | Nouvelle valeur injectée sans rebuild d'image | `APP_MESSAGE=Message mis a jour a chaud sans rebuild!` | PASS |
| Nettoyage du namespace `lab18-config` | Suppression propre | `namespace "lab18-config" deleted` | PASS |

## Difficultés rencontrées

- Quoting JSON sous PowerShell lors de `kubectl patch` : résolu en utilisant `--patch-file` avec un fichier JSON temporaire.

## Références et preuves

- Manifests : [manifests/](manifests/)
- Log d'exécution réel : [logs/lab18-execution.log](logs/lab18-execution.log)
- Dépôt GitHub : `https://github.com/OurraiAsmae/DevOps-Labs` (branche `main`)

## Conclusion

Le Lab 18 est **validé techniquement**. Toutes les méthodes d'injection de `ConfigMap` et `Secret` ainsi que la mise à jour à chaud sans rebuild ont été exécutées et prouvées sur Minikube.
