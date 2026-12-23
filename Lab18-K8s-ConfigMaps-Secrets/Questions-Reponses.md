# Lab 18 — Configuration Kubernetes avec ConfigMaps et Secrets

## Questions et réponses

> **Note :** La section Lab 18 du PDF (`devops_Lab_Instructions.pdf`, pages 285–297) contient des questions directrices intégrées dans ses sous-titres. Leur formulation originale est conservée ci-dessous.

---

### Q1. Pourquoi séparer les deux ? *(Configuration applicative vs données sensibles, p. 286)*

**Réponse :**

La configuration applicative (`ConfigMap`) regroupe des paramètres non sensibles (messages, URLs, niveaux de log) stockés en texte clair et faciles à modifier ou versionner. Les données sensibles (`Secret` : mots de passe, clés API, certificats) nécessitent un contrôle d'accès plus strict (RBAC), sont masquées dans `kubectl describe` et ne doivent jamais être mélangées ni exposées dans les dépôts Git. Cette séparation permet aussi de faire évoluer la configuration sans toucher aux secrets et inversement.

---

### Q2. Pourquoi monter un ConfigMap en tant que fichier ? *(p. 290)*

**Réponse :**

Certaines applications (comme Spring Boot avec `/config/application.properties` ou Nginx avec `nginx.conf`) lisent nativement leurs paramètres depuis le système de fichiers. Le montage en volume est particulièrement adapté aux configurations volumineuses ou structurées (`.properties`, `.yaml`, `.json`). De plus, contrairement aux variables d'environnement qui nécessitent un redémarrage du conteneur pour être rafraîchies, Kubernetes met à jour automatiquement les fichiers montés depuis un ConfigMap.

**Commande de vérification :**

```powershell
kubectl exec -n lab18-config <pod> -- cat /config/application.properties
```

**Résultat observé :**

```properties
app.message=Bonjour depuis fichier ConfigMap!
app.environment=production
```

---

### Q3. Pourquoi le Base64 ? *(p. 293)*

**Réponse :**

Kubernetes encode les valeurs des `Secret` en Base64 afin de pouvoir transporter en toute sécurité des données binaires (certificats TLS, clés privées, caractères spéciaux) dans des formats texte comme JSON et YAML. **Attention :** le Base64 n'est **pas** un chiffrement (il est réversible instantanément via `base64 -d`). Pour sécuriser réellement les Secrets, il faut activer le chiffrement au repos d'`etcd`, restreindre l'accès via **RBAC**, ne jamais commiter les Secrets dans Git, et envisager en production un gestionnaire externe (HashiCorp Vault, AWS Secrets Manager, Azure Key Vault).

---

### Points complémentaires pour l'oral

- **Pourquoi `kubectl rollout restart` après modification d'un ConfigMap injecté en variable d'environnement ?**
  Parce que les variables d'environnement d'un processus Linux ne sont lues qu'au démarrage du conteneur. `kubectl rollout restart deployment <nom>` déclenche un remplacement progressif des Pods afin qu'ils chargent les nouvelles valeurs sans reconstruire l'image Docker.
- **Quelle est la taille maximale d'un Secret Kubernetes ?**
  `1 MiB` (stocké dans `etcd` et en mémoire du `kube-apiserver`).
