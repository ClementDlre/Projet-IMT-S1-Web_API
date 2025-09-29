import { useQuery, useQueryClient } from '@tanstack/react-query';

const fetchUserProfile = async () => {
    const token = localStorage.getItem('token');
    if (!token) throw new Error('No token found');

    const response = await fetch('http://localhost:8082/player/me', {
        method: 'GET',
        headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token}`
        }
    });

    if (!response.ok) {
        throw new Error('Failed to fetch user profile');
    }

    return response.json();
};

export const useUserProfile = () => {
    return useQuery({
        queryKey: ['userProfile'],
        queryFn: fetchUserProfile,
        staleTime: 5 * 60 * 1000, // Cache data for 5 minutes
    });
};

export const useInvalidateUserProfile = () => {
    const queryClient = useQueryClient();
    return () => {
        queryClient.removeQueries(['userProfile']); // Remove the cached query
        queryClient.invalidateQueries(['userProfile']); // Invalidate the query to force a refetch
    };
};