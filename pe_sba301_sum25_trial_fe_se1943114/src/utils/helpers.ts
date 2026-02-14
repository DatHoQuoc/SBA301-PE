import type {LoginResponse} from '../type'


export const formatDate = (date: string): string => {
  return new Date(date).toLocaleDateString('en-US', {
    year: 'numeric',
    month: 'long',
    day: 'numeric'
  });
};

export const formatPrice = (price: number): string => {
  return `$${price.toFixed(2)}`;
};

export const getToken = (): string | null => {
  return localStorage.getItem('token');
};

export const setToken = (token: string): void => {
  localStorage.setItem('token', token);
};

export const removeToken = (): void => {
  localStorage.removeItem('token');
};

export const getUser = (): LoginResponse | null => {
  const userStr = localStorage.getItem('user');
  return userStr ? JSON.parse(userStr) as LoginResponse : null;
};

export const setUser = (user: LoginResponse): void => {
  localStorage.setItem('user', JSON.stringify(user));
};

export const removeUser = (): void => {
  localStorage.removeItem('user');
};