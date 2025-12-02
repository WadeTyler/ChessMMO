import {isAuthenticated, login, logout} from "./auth.js";
import '../css/navbar.css';

function setupNavbar() {
    document.body.prepend(createNavbarSpacer());
    document.body.prepend(createNavbar());

    if (isAuthenticated()) {
        document.getElementById("logout-btn").addEventListener("click", logout);
    } else {
        document.getElementById("login-btn").addEventListener("click", login);
    }
}

function createNavbarSpacer() {
    const navbarSpacer = document.createElement("div");
    navbarSpacer.id = "navbar-spacer";
    return navbarSpacer;
}

function createNavbar() {
    const nav = document.createElement("nav");
    nav.id = "navbar";
    nav.innerHTML = `
    <ul>
      <li>
        <a href="/">Chess MMO</a>
      </li>
      <li>
        <a href="/arena">Battle Arena</a>
      </li>
      <li>
        <a href="/guilds">Guilds</a>
      </li>
      <li>
        ${!isAuthenticated()
        ? '<button id="login-btn">Login</button>'
        : '<button id="logout-btn">Logout</button>'
    }
      </li>
    </ul>
    `;

    return nav;
}

setupNavbar();