// Register.js (for register page)
import React, { useState } from 'react';
import { Link } from 'react-router-dom';
import {useAuth} from "@/lib/auth.js";

const Register = () => {
    const [username, setUsername] = useState('');
    const [password, setPassword] = useState('');
    const { combinedRegisterAndLogin, isLoading, error } = useAuth();

    const handleSubmit = async (e) => {
        e.preventDefault();
        await combinedRegisterAndLogin(username, password);
    };

    return (
        <div className="flex items-center justify-center h-screen">
            <div className="bg-white p-6 rounded-lg shadow-lg w-96">
                <h1 className="text-xl font-bold text-center mb-4">Register</h1>
                <form onSubmit={handleSubmit}>
                    <input
                        type="text"
                        placeholder="Username"
                        value={username}
                        onChange={(e) => setUsername(e.target.value)}
                        className="w-full p-2 mb-3 border rounded"
                        required
                        minLength={10}
                    />
                    <input
                        type="password"
                        placeholder="Password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        className="w-full p-2 mb-3 border rounded"
                        required
                        minLength={20}
                    />
                    <button
                        type="submit"
                        className="w-full bg-red-500 text-white py-2 rounded hover:bg-red-600"
                        disabled={isLoading}
                    >
                        {isLoading ? 'Registering...' : 'Register'}
                    </button>
                </form>

                <Link to="/login">
                    <button className="w-full bg-blue-500 text-white py-2 rounded hover:bg-blue-600 mt-2">
                        Login
                    </button>
                </Link>
                {error && <p className="text-red-500 mt-2">{JSON.stringify(error)}</p>}
            </div>
        </div>
    );
};

export default Register;