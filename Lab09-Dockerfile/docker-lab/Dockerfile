# Utiliser l'image de base Python 3.11 légère
FROM python:3.11-slim

# Définir le répertoire de travail
WORKDIR /app

# Copier d'abord requirements.txt pour optimiser le cache Docker
COPY requirements.txt .

# Installer les dépendances Python et nettoyer le cache pip
RUN pip install --no-cache-dir -r requirements.txt && \
    rm -rf /root/.cache/pip

# Copier le code de l'application
COPY . .

# Définir les variables d'environnement
ENV APP_VERSION=1.0
ENV PORT=5000

# Documenter le port exposé par l'application
EXPOSE 5000

# Commande exécutée au démarrage du conteneur
CMD ["python", "application.py"]
