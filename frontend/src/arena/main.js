import {getToken, isAuthenticated, login} from "../shared/js/auth.js";
import "../shared/js/navbar.js";

const elements = {
    findMatchModal: document.getElementById("find-match-modal"),
    findMatchBtnContainer: document.getElementById("find-match-btn-container"),
    findMatchBtn: document.getElementById("find-match-btn"),
    findingMatch: document.getElementById("finding-match"),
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

function findMatch() {
    if (!isAuthenticated()) {
        login();
        return;
    }
    elements.findMatchBtnContainer.style.display = "none";
    elements.findingMatch.style.display = "block";
}

// Find Match functionality
elements.findMatchBtn.addEventListener("click", findMatch);