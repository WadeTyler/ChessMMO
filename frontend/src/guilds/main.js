import "../shared/js/navbar.js";
import {isAuthenticated, getToken, refreshAuthUser} from "../shared/js/auth.js";
import {userService} from "../shared/js/userService.js";

const elements = {
    yellowBtn: document.getElementById("yellow-btn"),
    blueBtn: document.getElementById("blue-btn"),
    redBtn: document.getElementById("red-btn"),
}

async function joinGuild(guild) {

    if (!isAuthenticated()) {
        window.location.href = "/login";
        return;
    }

    await userService.updateGuild(getToken(), guild);
    await refreshAuthUser();
}

elements.yellowBtn.addEventListener("click", () => joinGuild("YELLOW"));
elements.blueBtn.addEventListener("click", () => joinGuild("BLUE"));
elements.redBtn.addEventListener("click", () => joinGuild("RED"));