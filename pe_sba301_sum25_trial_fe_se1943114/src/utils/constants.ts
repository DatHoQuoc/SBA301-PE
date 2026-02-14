export const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api';
export const ROLES = {
  ADMINISTRATOR: 1,
  MODERATOR: 2,
  DEVELOPER: 3,
  MEMBER: 4
} as const;

export const STORAGE_KEYS = {
  TOKEN: 'token',
  USER: 'user'
} as const;