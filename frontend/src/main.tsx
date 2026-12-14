/**
 * Directory: frontend/src/
 * Defines: React application bootstrapper mounting <App /> into #root in index.html.
 * Executes: Loads global Tailwind styles (styles/index.css) and renders App.tsx.
 */
import React from 'react';
import ReactDOM from 'react-dom/client';
import App from './App';
import './styles/index.css';

ReactDOM.createRoot(document.getElementById('root')!).render(
  <React.StrictMode>
    <App />
  </React.StrictMode>
);
