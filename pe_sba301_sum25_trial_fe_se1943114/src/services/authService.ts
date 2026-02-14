import api from './api';
import type { LoginRequest, LoginResponse } from '../type';
import axios from 'axios';


export const authService = {
  login: async (credentials: LoginRequest): Promise<LoginResponse> => {
    try {
      const response = await api.post<LoginResponse>('/auth/login', credentials);
      return response.data;
    } catch (error) {
      if (axios.isAxiosError(error) && error.response) {
        throw new Error(error.response.data?.message || error.response.data?.error || 'Login failed');
      }
      throw new Error('Network error. Please try again.');
    }
  },
};