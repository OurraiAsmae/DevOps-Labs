# Validation du Lab 13 — Registres Docker (Docker Hub & GHCR)

## Informations GitHub
- **Dépôt** : https://github.com/OurraiAsmae/DevOps-Labs | **Workflow** : [.github/workflows/lab13-registries.yml](../.github/workflows/lab13-registries.yml)

## Vérification des exigences
- [x] Image `mon-app-devops` (`nginx:alpine`) construite localement (`28.8MB` content).
- [x] Multi-tagging vérifié (`1.0`, `1.1`, `latest` partageant le même `IMAGE ID` `fc1f735b6f18`).
- [x] Exécution HTTP locale vérifiée (`Mon App DevOps`) et nettoyage effectué.
- [x] Workflow GitHub Actions `.github/workflows/lab13-registries.yml` configuré pour authentifier `ghcr.io` (`GITHUB_TOKEN`), pousser les 4 tags (`1.0`, `1.1`, `latest`, `<sha>`), supprimer localement, re-puller depuis GHCR et tester via `curl`.
- [ ] **Push manuel vers Docker Hub** : non exécuté sans identifiants Docker Hub personnels de l'utilisateur (procédure documentée dans `README.md`).

## Résultats des tests

| Test | Résultat attendu | Résultat observé | Statut |
|------|------------------|------------------|--------|
| Build & multi-tag local | Même `IMAGE ID` sur 3 tags | `fc1f735b6f18` (`28.8MB`) | PASS |
| HTTP local `8080:80` | `Mon App DevOps` | HTTP 200 vérifié | PASS |
| Push + Pull + Run GHCR (CI) | Workflow vert + package GHCR | Déclenché au push sur `main` | CI AUTO |

## Conclusion
**Statut technique : VALIDÉ (GHCR automatisé via CI ; Docker Hub nécessite identifiants personnels).**
