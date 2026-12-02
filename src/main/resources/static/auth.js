"use strict";

// La sesión dura lo que dure esta pestaña. No se guarda la contraseña.
const tokenKey = "cotizador.token";
const form = document.getElementById("auth-form");
const message = document.getElementById("form-message");

function showMessage(text, kind = "error") {
    message.textContent = text;
    message.dataset.kind = kind;
    message.hidden = false;
    message.focus();
}

if (form) {
    const mode = form.dataset.mode;
    const password = document.getElementById("password");
    const toggle = document.querySelector(".password-toggle");
    toggle.addEventListener("click", () => {
        const visible = password.type === "password";
        password.type = visible ? "text" : "password";
        toggle.textContent = visible ? "Ocultar" : "Mostrar";
        toggle.setAttribute("aria-pressed", String(visible));
    });

    const birthDate = document.getElementById("fechaDeNacimiento");
    if (birthDate) {
        const yesterday = new Date();
        yesterday.setDate(yesterday.getDate() - 1);
        birthDate.max = [yesterday.getFullYear(), String(yesterday.getMonth() + 1).padStart(2, "0"), String(yesterday.getDate()).padStart(2, "0")].join("-");
    }

    if (mode === "login" && new URLSearchParams(location.search).get("registro") === "exitoso") {
        showMessage("Su cuenta ya está creada. Inicie sesión con su email y contraseña.", "success");
    }

    form.addEventListener("submit", async (event) => {
        event.preventDefault();
        if (!form.reportValidity()) return;
        const submit = form.querySelector('[type="submit"]');
        if (submit.disabled) return;
        const originalLabel = submit.textContent;
        const data = Object.fromEntries(new FormData(form));
        for (const key of Object.keys(data)) {
            if (key !== "password") data[key] = data[key].trim();
        }
        // Los campos de texto obligatorios tampoco pueden contener solo espacios.
        if (Object.values(data).some(value => !value.trim())) {
            showMessage("Complete todos los campos con datos válidos.");
            return;
        }
        message.hidden = true;
        submit.disabled = true;
        submit.textContent = mode === "login" ? "Ingresando…" : "Creando cuenta…";
        form.setAttribute("aria-busy", "true");
        try {
            const response = await fetch("/api/auth/" + (mode === "login" ? "login" : "register"), {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(data)
            });
            const body = await response.json().catch(() => null);
            if (!response.ok) {
                let text = "No pudimos completar la solicitud. Inténtelo nuevamente.";
                if (response.status === 400) text = "Revise los datos: complete todos los campos, use una fecha pasada y un DNI de 7 u 8 números.";
                if (response.status === 401) text = mode === "login" ? "El email o la contraseña son incorrectos." : "No pudimos realizar el registro. Inténtelo nuevamente.";
                if (response.status === 409) text = body?.message || "Ya existe una cuenta con ese email o DNI.";
                if (response.status >= 500) text = "El servidor no está disponible en este momento. Inténtelo más tarde.";
                showMessage(text);
                return;
            }
            if (mode === "register") {
                form.reset();
                location.assign("/login.html?registro=exitoso");
            } else {
                if (!body || typeof body.token !== "string" || !body.token) {
                    showMessage("El servidor no devolvió una sesión válida. Inténtelo nuevamente.");
                    return;
                }
                try {
                    sessionStorage.setItem(tokenKey, body.token);
                } catch {
                    showMessage("El navegador bloqueó el almacenamiento de la sesión. Permítalo para continuar.");
                    return;
                }
                password.value = "";
                location.assign("/");
            }
        } catch {
            showMessage("No pudimos conectar con el servidor. Revise su conexión e inténtelo nuevamente.");
        } finally {
            submit.disabled = false;
            submit.textContent = originalLabel;
            form.removeAttribute("aria-busy");
        }
    });
}

// El indicador visual no reemplaza la validación del JWT en el backend.
const accountLink = document.getElementById("account-link");
if (accountLink) {
    const logout = document.getElementById("logout-button");
    let token = null;
    try { token = sessionStorage.getItem(tokenKey); } catch { /* Navegación pública disponible. */ }
    if (token) {
        try {
            const encoded = token.split(".")[1].replace(/-/g, "+").replace(/_/g, "/");
            const claims = JSON.parse(atob(encoded));
            if (!claims.exp || claims.exp * 1000 <= Date.now()) token = null;
        } catch { token = null; }
        if (!token) {
            try { sessionStorage.removeItem(tokenKey); } catch { /* No impide ver los planes. */ }
        }
    }
    accountLink.hidden = Boolean(token);
    logout.hidden = !token;
    document.getElementById("session-notice").hidden = !token;
    logout.addEventListener("click", () => {
        try { sessionStorage.removeItem(tokenKey); } catch { /* Sesión local. */ }
        location.assign("/login.html");
    });
}

