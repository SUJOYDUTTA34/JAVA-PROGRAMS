// Exercise 1. Run this script in a browser on a blank page.
// JavaScript creates the controls and updates the preview as you type.
function createWelcomeCard() {
    const card = document.createElement("section");
    const heading = document.createElement("h1");
    const label = document.createElement("label");
    const name = document.createElement("input");
    const greeting = document.createElement("p");
    const reset = document.createElement("button");

    heading.textContent = "Computer Science Lab";
    label.textContent = "Your name";
    name.type = "text";
    name.placeholder = "Enter your name";
    name.maxLength = 50;
    label.append(name);
    greeting.setAttribute("aria-live", "polite");
    reset.type = "button";
    reset.textContent = "Reset";

    function updateGreeting() {
        const student = name.value.trim();
        greeting.textContent = student ? `Welcome, ${student}!` : "Welcome to the lab!";
    }

    name.addEventListener("input", updateGreeting);
    reset.addEventListener("click", () => {
        name.value = "";
        updateGreeting();
        name.focus();
    });

    Object.assign(card.style, {
        maxWidth: "420px", margin: "60px auto", padding: "28px",
        fontFamily: "system-ui", backgroundColor: "#eef5ff",
        color: "#17365d", borderRadius: "16px"
    });
    Object.assign(name.style, {
        display: "block", marginTop: "8px", padding: "10px",
        width: "100%", boxSizing: "border-box"
    });
    Object.assign(reset.style, {
        backgroundColor: "#174c95", color: "white", padding: "8px 20px",
        border: "none", borderRadius: "6px", cursor: "pointer"
    });
    updateGreeting();
    card.append(heading, label, greeting, reset);
    document.body.append(card);
}

if (document.readyState === "loading") {
    document.addEventListener("DOMContentLoaded", createWelcomeCard, { once: true });
} else {
    createWelcomeCard();
}
