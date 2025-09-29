// auth.js (or wherever you keep your auth-related code)
import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useInvalidateUserProfile } from './player';

export const useAuth = () => {
    const [isLoading, setIsLoading] = useState(false);
    const [error, setError] = useState(null);
    const navigate = useNavigate();

    const register = async (username, password) => {
        setIsLoading(true);
        setError(null);
        try {
            const response = await fetch('http://localhost:8082/player/create', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ name: username, password }),
            });

            const data = await response.json();
            if (response.status > 300) {
                setError(data);
            } else {
                navigate('/login');
            }
        } catch (err) {
            setError(err);
        } finally {
            setIsLoading(false);
        }
    };

    const login = async (username, password) => {
        setIsLoading(true);
        setError(null);
        try {
            const response = await fetch('http://localhost:8082/player/login', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ name: username, password }),
            });

            const data = await response.json();

            if (data.token) {
                localStorage.setItem('token', data.token);
                navigate('/inventory');
            } else {
                setError('Login failed');
            }
        } catch (err) {
            setError(err);
        } finally {
            setIsLoading(false);
        }
    };

    const logout = () => {
        localStorage.removeItem('token');
        navigate('/login');
    }

    const combinedRegisterAndLogin = async (username, password) => {
        setIsLoading(true);
        setError(null);
        try {
            await register(username, password);
            await login(username, password);
        } catch (err) {
            setError(err);
        } finally {
            setIsLoading(false);
        }

    }

    return { register, login, logout, combinedRegisterAndLogin, isLoading, error };
};