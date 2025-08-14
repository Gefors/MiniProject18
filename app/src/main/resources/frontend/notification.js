window.onload = function() {
    if (window.location.href.includes("notification.html")) {
        getNotifications();
        getNumberOfNotifications();
        getLoggedInUser();
    }
}

function getNotifications() {
    const username = localStorage.getItem("username");

    fetch('/get-notifications?username=' + encodeURIComponent(username))
        .then(response => response.json())
        .then(data => {
            if (data.status === 'success') {
                const notifications = data.notifications;
                const notificationList = document.querySelector(".notification-list");

                while (notificationList.firstChild) {
                    notificationList.removeChild(notificationList.firstChild);
                }

                notifications.forEach((notification) => {
                    const notificationItem = document.createElement("li");
                    notificationItem.classList.add("notification-list");

                    const createSpan = (label, value) => {
                        const span = document.createElement("span");
                        span.textContent = `${label}: ${value}`;
                        return span;
                    };

                    const createDiv = (className, ...children) => {
                        const div = document.createElement("div");
                        div.classList.add(className);
                        children.forEach(child => div.appendChild(child));
                        return div;
                    };

                    const notificationDescriptionDiv = createDiv("col", createSpan("Description", notification.description));
                    const notificationTypeDiv = createDiv("col", createSpan("Type", notification.product_type));
                    const notificationMessageDiv = createDiv("col", createSpan("Message", notification.message));
                    const notificationTimestampDiv = createDiv("col", createSpan("Timestamp", notification.notification_date));
                    const markAsReadButton = document.createElement("button");

                    if (!notification.is_read) {
                        markAsReadButton.textContent = "Mark as Read";
                        markAsReadButton.onclick = function() {
                            fetch('/mark-notification-as-read', {
                                method: "POST",
                                headers: {
                                    "Content-Type": "application/json",
                                },
                                body: JSON.stringify({
                                    notification_id: notification.notification_id,
                                }),
                            })
                                .then((response) => response.json())
                                .then((data) => {
                                    if (data.status === "success") {
                                        getNotifications();
                                        getNumberOfNotifications();
                                        markAsReadButton.disabled = true;
                                    }
                                })
                                .catch((error) => {
                                    console.error("Error:", error);
                                });
                        }
                    }

                    const infoDiv = createDiv("row", notificationDescriptionDiv, notificationTypeDiv, notificationMessageDiv, notificationTimestampDiv, markAsReadButton);

                    notificationItem.appendChild(infoDiv);
                    notificationList.appendChild(notificationItem);
                });
            }
        })
        .catch((error) => {
            console.error("Error:", error);
        });
}

function getNumberOfNotifications() {
    const username = localStorage.getItem("username");

    fetch('/get-unread-count?username=' + encodeURIComponent(username))
        .then(response => response.json())
        .then(data => {
            if (data.status === 'success') {
                const numberOfNotifications = data.unread_count;
                const notificationBadge = document.querySelector("#notification-badge");
                notificationBadge.textContent = numberOfNotifications + " unread notifications";
            }
        })
        .catch((error) => {
            console.error("Error:", error);
        });
}

function getLoggedInUser() {
    const username = localStorage.getItem("username");
    const loggedInUser = document.querySelector("#usernameText");
    loggedInUser.textContent = "Logged in as: " + username;
}