const express = require('express');
const app = express();

// Route principale
app.get('/', (req, res) => {
  res.json({ message: 'Hello from CI/CD Lab!' });
});

// Route de santé (health check)
app.get('/health', (req, res) => {
  res.status(200).send('OK');
});

// Exporter l'application pour les tests
module.exports = app;

// Démarrer le serveur uniquement si ce fichier est exécuté directement
if (require.main === module) {
  const PORT = process.env.PORT || 3000;
  app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
  });
}
