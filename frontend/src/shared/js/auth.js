
import Keycloak from "keycloak-js";
import {userService} from "./userService.js";

const keycloak = new Keycloak({
    url: import.meta.env.VITE_AUTH_URL,
    realm: import.meta.env.VITE_AUTH_REALM,
    clientId: import.meta.env.VITE_AUTH_CLIENT_ID,
});

let _authUser = null;
let _isAuthenticated = false;

try {
    const authenticated = await keycloak.init({
        onLoad: "check-sso",
    });
    if (authenticated) {
        console.log("User is authenticated");
        _isAuthenticated = true;
        refreshAuthUser();
    } else {
        console.log("User is not authenticated");
        _isAuthenticated = false;
    }

    keycloak.onTokenExpired = async () => {
        try {
            const isRefreshed = await keycloak.updateToken(10);
            if (isRefreshed) {
                console.log("Token refreshed successfully");
            } else {
                console.warn("Token failed to refresh.");
            }
        } catch (error) {
            console.error("Failed to refresh token:", error);
        }
    }

} catch (error) {
    console.error("Error during Keycloak initialization:", error);
}

export function getAuthUser() {
    return _authUser;
}

export async function refreshAuthUser() {
    if (_isAuthenticated) {
        const user = await userService.getAuthenticatedUser(getToken());
        _authUser = user;
        console.log("Authenticated user:", _authUser);
        return user;
    } else {
        _authUser = null;
        return null;
    }
}

export function isAuthenticated() {
    return _isAuthenticated;
}

export async function login() {
    await keycloak.login();
}

export async function logout() {
    await keycloak.logout();
}

export function getToken() {
    return keycloak.token;
}