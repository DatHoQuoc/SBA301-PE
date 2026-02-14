import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import { AuthProvider } from './contexts';
import { MainLayout } from './components/Layout';
import { Home, BlindBoxManagement } from './pages';
import 'bootstrap/dist/css/bootstrap.min.css';
import './App.css';

const App: React.FC = () => {
  return (
    <AuthProvider>
      <Router>
        <Routes>
          <Route path="/" element={<MainLayout />}>
            <Route index element={<Home />} />
            <Route path="blindboxes" element={<BlindBoxManagement />} />
            <Route path="blindboxes/create" element={<BlindBoxManagement />} />
          </Route>
        </Routes>
      </Router>
    </AuthProvider>
  );
};

export default App;