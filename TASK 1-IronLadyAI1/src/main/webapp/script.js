const userInputEl = document.getElementById("userInput");
const chatBoxEl = document.getElementById("chatBox");
const typingIndicatorEl = document.getElementById("typingIndicator");

function addMessageToChat(text, sender) {
    const msg = document.createElement("div");
    msg.className = `message ${sender}`;

    const avatar = document.createElement("div");
    avatar.className = "avatar";
    avatar.innerHTML = sender === "user"
        ? '<i class="fas fa-user"></i>'
        : '<i class="fas fa-crown"></i>';

    const content = document.createElement("div");
    content.className = "message-content";

    const name = document.createElement("div");
    name.className = "message-sender";
    name.textContent = sender === "user" ? "You" : "Iron Lady AI";

    const body = document.createElement("div");
    body.className = "message-text";
    body.textContent = text;

    const time = document.createElement("div");
    time.className = "message-time";
    time.textContent = "Just now";

    content.append(name, body, time);
    msg.append(avatar, content);
    chatBoxEl.appendChild(msg);
    chatBoxEl.scrollTop = chatBoxEl.scrollHeight;
}

function showTyping(show) {
    typingIndicatorEl.style.display = show ? "flex" : "none";
}

function sendMessage() {
    const message = userInputEl.value.trim();
    if (!message) return;

    addMessageToChat(message, "user");
    userInputEl.value = "";
    showTyping(true);

    const chatUrl =
        window.location.pathname.replace(/\/[^\/]*$/, '') + "/chat";

    fetch(chatUrl, {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body: "message=" + encodeURIComponent(message)
    })
    .then(res => res.json())
    .then(data => {
        showTyping(false);
        addMessageToChat(
            data.reply || "I'm still learning. Please try again.",
            "bot"
        );
    })
    .catch(err => {
        showTyping(false);
        console.error(err);
        addMessageToChat(
            "⚠️ Server not reachable. Please check Tomcat.",
            "bot"
        );
    });
}

function setQuickMessage(text) {
    userInputEl.value = text;
    sendMessage();
}

userInputEl.addEventListener("keydown", e => {
    if (e.key === "Enter") sendMessage();
});