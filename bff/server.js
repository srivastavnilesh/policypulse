const express = require('express');
const app = express();
const PORT = 3000;
const BACKEND = 'http://localhost:8081'; // Points to Dockerized Spring Boot

app.get('/health', (req, res) => res.json({ status: 'UP', bff: true }));

app.get('/api/policies', async (req, res) => {
  const response = await fetch(`${BACKEND}/api/policies`);
  const data = await response.json();
  res.json(data);
});

app.listen(PORT, () => console.log(`Node BFF running on http://localhost:${PORT}`));