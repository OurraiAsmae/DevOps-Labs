const express = require('express');
const app = express();
const PORT = 80;

app.get('/', (req, res) => {
  res.send('Hello from the Web container!');
});

app.listen(PORT, () => console.log(`Web server listening on port ${PORT}`));
