import {useUserProfile, useInvalidateUserProfile} from "@/lib/player.js";
import {useAuth} from "@/lib/auth.js";

export default function Profile() {    
    const {logout} = useAuth();
    const invalidateUserProfile = useInvalidateUserProfile();
    const { data, isLoading, error } = useUserProfile();
    
    const handleLogout = () => {
        invalidateUserProfile();
        logout();
    };

    if (isLoading) return <p>Loading...</p>;
    if (error) return <p>Error: {error.message}</p>;

    return (
        <div className="flex flex-col items-center p-4 border rounded-lg shadow-lg w-80">
            <h1 className="text-xl font-bold">{data.name}</h1>
            <p>Level: {data.level}</p>
            <p>XP: {data.xp}</p>
            <button
                onClick={handleLogout}
                className="mb-5 bg-red-500 text-white px-4 py-2 rounded hover:bg-red-600"
            >
                Logout
            </button>
        </div>
    );
}