
const apiUrl = import.meta.env.VITE_API_URL;

class UserService {
    async getAuthenticatedUser(accessToken) {
        const response = await fetch(`${apiUrl}/api/users/auth`, {
            method: "GET",
            headers: {
                Authorization: `Bearer ${accessToken}`
            },
            signal: AbortSignal.timeout(10000) // 10 seconds timeout
        });

        const user = await response.json();

        if (!response.ok) {
            throw new Error(`Error fetching authenticated user: ${response.message}`);
        }

        return user;
    }
}

export const userService = new UserService();