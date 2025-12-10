import {getAuthUser, isAuthenticated, login} from "../shared/js/auth.js";
import "../shared/js/navbar.js";
import {arenaSocket} from "./arena-handler.js";

const elements = {
    findMatchModal: document.getElementById("find-match-modal"),
    findMatchBtnContainer: document.getElementById("find-match-btn-container"),
    findMatchBtn: document.getElementById("find-match-btn"),
    findingMatch: document.getElementById("finding-match"),
    cancelFindMatchBtn: document.getElementById("cancel-find-match-btn"),
    arenaContainer: document.getElementById("arena-container"),
    arena: document.getElementById("arena"),
    gameInfo: document.getElementById("game-info"),
    playersUsername: document.getElementById("players-username"),
    playersGuild: document.getElementById("players-guild"),
    opponentsUsername: document.getElementById("opponents-username"),
    opponentsGuild: document.getElementById("opponents-guild"),
};

// Warn if any element is not found
for (const el of Object.values(elements)) {
    if (!el) {
        console.error("Element not found:", el);
    }
}

/**
 * Initiates the process of finding a match for an authenticated user.
 * Handles authentication, user validation, and updates UI elements accordingly.
 *
 * @return {Promise<void>} A promise that resolves when the match-finding process is initiated,
 * or when the user is redirected due to authentication or validation issues.
 */
async function findMatch() {
    if (!isAuthenticated()) {
        await login();
        return;
    }

    const authUser = getAuthUser();
    if (!hasValidGuild(authUser)) {
        window.location.href = "/guilds";
        return;
    }

    await arenaSocket.findMatch();
    showMatchFindingState(authUser);
}

function hasValidGuild(user) {
    return user.guild && user.guild.trim() !== "";
}

function showMatchFindingState(user) {
    elements.findMatchBtnContainer.style.display = "none";
    elements.findingMatch.style.display = "block";
    elements.playersUsername.textContent = user.username;
    elements.playersGuild.textContent = user.guild;
}

// Find Match functionality
elements.findMatchBtn.addEventListener("click", findMatch);

elements.cancelFindMatchBtn.addEventListener("click", async () => {
    await arenaSocket.leaveFindMatchQueue();

    elements.findMatchBtnContainer.style.display = "block";
    elements.findingMatch.style.display = "none";

    elements.playersUsername.textContent = "";
    elements.playersGuild.textContent = "";

    elements.opponentsUsername.textContent = "";
    elements.opponentsGuild.textContent = "";
});

arenaSocket.onGameFound(gameData => {
    elements.findMatchModal.style.display = "none";
    elements.arenaContainer.style.display = "block";

    const opponentUser =
        gameData.playerOne.user.id === getAuthUser().id
            ? gameData.playerTwo.user
            : gameData.playerOne.user;
    elements.opponentsUsername.textContent = opponentUser.username;
    elements.opponentsGuild.textContent = opponentUser.guild;
});