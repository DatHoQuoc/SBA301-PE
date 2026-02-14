import React from 'react';
import { Outlet } from 'react-router-dom';
import { NavigationBar } from '../Navbar';

export const MainLayout: React.FC = () => {
  return (
    <>
      <NavigationBar />
      <Outlet />
    </>
  );
};