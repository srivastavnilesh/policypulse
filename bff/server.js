const express = require('express');
const { createProxyMiddleware } = require('http-proxy-middleware');
const path = require('path');

const app = express();
const BACKEND = process.env.BACKEND_URL || 'http://localhost:8080';
const PORT = process.env.PORT || 3000;

// Proxy all /api/* calls to Spring Boot
app.use('/api', createProxyMiddleware({
  target: BACKEND, changeOrigin: true, logLevel: 'warn',
  onProxyReq: (p, req) => p.setHeader('X-Forwarded-By', 'policypulse-bff'),
}));

// Serve dashboard static assets
app.use(express.static(path.join(__dirname, 'public')));

// Health endpoint (BFF-level)
app.get('/health', (req, res) => res.json({
  status: 'UP', bff: true, backend: BACKEND,
}));

app.listen(PORT, () => {
  console.log(`[bff] listening on http://localhost:${PORT}`);
  console.log(`[bff] proxying /api/* -> ${BACKEND}`);
});
