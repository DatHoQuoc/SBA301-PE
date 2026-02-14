import {  useState } from "react";
import { type LoginResponse, type LoginRequest } from "../type";
import { getToken, getUser, setToken, setUser, removeToken, removeUser } from "../utils";
import { authService } from "../services";
import { ROLES } from '../utils/constants';
import { AuthContext } from "./AuthContext";

export const AuthProvider: React.FC<{ children: React.ReactNode }> = ({ children }) => {
    const [user, setUserState] = useState<LoginResponse | null>(() => {
        const storedUser = getUser();
        const storedToken = getToken();
        if (storedUser && storedToken) {
            return storedUser;
        }

        return null;
    })

    const login = async (credentials: LoginRequest) => {
        const response = await authService.login(credentials);
        setToken(response.token);
        setUser(response);
        setUserState(response);
    }

    const logout = () => {
        removeToken();
        removeUser();
        setUserState(null);
    };

    const isAuthenticated = !!user;
    const isAdmin = user?.role === ROLES.ADMINISTRATOR;

    return (
    <AuthContext.Provider value={{ user, login, logout, isAuthenticated, isAdmin }}>
      {children}
    </AuthContext.Provider>
  );
};
