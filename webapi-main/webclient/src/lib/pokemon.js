// pokemon.js
import {useMutation, useQuery, useQueryClient} from "@tanstack/react-query";

const API_BASE_URL = 'http://localhost:8083/monster';
const PLAYER_API_BASE_URL = 'http://localhost:8082/player';

export const usePokemonList = (token) => {
    return useQuery({
        queryKey: ['pokemonList'],
        queryFn: async () => {
            const response = await fetch(`${API_BASE_URL}/me`, {
                headers: { Authorization: `Bearer ${token}` },
            });
            if (!response.ok) {
                throw new Error('Failed to fetch pokemon list');
            }
            return response.json();
        },
        enabled: !!token,
    });
};

export const useSummonPokemon = (token) => {
    const queryClient = useQueryClient();
    return useMutation({
        mutationFn: async () => {
            const response = await fetch(`${PLAYER_API_BASE_URL}/me/invoke`, {
                method: 'GET',
                headers: { Authorization: `Bearer ${token}` },
            });
            if (!response.ok) {
                throw new Error('Failed to summon pokemon');
            }
            return response.json();
        },
        onSuccess: () => {
            queryClient.invalidateQueries(['pokemonList']);
        },
    });
};

export const useUpgradeSkill = (token) => {
    const queryClient = useQueryClient();
    return useMutation({
        mutationFn: async ({ pokemonId, skillNum }) => {
            const response = await fetch(`${API_BASE_URL}/${pokemonId}/skills/${skillNum}`, {
                method: 'GET',
                headers: { Authorization: `Bearer ${token}` },
            });
            if (!response.ok) {
                throw new Error('Failed to upgrade skill');
            }
            return response.ok;
        },
        onSuccess: () => {
            queryClient.invalidateQueries(['pokemonList']);
        },
    });
};

export const useDeletePokemon = (token) => {
    const queryClient = useQueryClient();
    return useMutation({
        mutationFn: async (pokemonId) => {
            const response = await fetch(`${API_BASE_URL}/${pokemonId}`, {
                method: 'DELETE',
                headers: { Authorization: `Bearer ${token}` },
            });

            return response.ok;
        },
        onSuccess: () => {
            console.log("ici")
            queryClient.invalidateQueries(['pokemonList']);
        },
    });
};