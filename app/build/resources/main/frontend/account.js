window.onload = function() {
    getInterest();
    getNumberOfNotifications();
    getLoggedInUser();
};

document.addEventListener("DOMContentLoaded", function() {
    const today = new Date().toISOString().substring(0, 10);
    document.getElementById('start-date').value = today;
    document.getElementById('end-date').value = today;
});

function follow(type) {
    const username = localStorage.getItem("username");
    fetch('/add-remove-interest', {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
        },
        body: JSON.stringify({
            username: username,
            type: type,
        }),
    })
        .then((response) => response.json())
        .then((data) => {
            if (data.status === "success") {
                getInterest();
            } else {
                alert("Already following!");
            }
        })
        .catch((error) => {
            console.error("Error:", error);
        });
}

function getInterest() {
    const username = localStorage.getItem("username");
    fetch('/get-interest?username=' + encodeURIComponent(username), {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
        },
        body: JSON.stringify({
            username: username,
        }),
    })
        .then((response) => response.json())
        .then((data) => {
            if (data.status === "success") {
                updateFollowButtons(data.interests);
            } else {
                alert("Already following!");
            }
        })
        .catch((error) => {
            console.error("Error:", error);
        });
}

function updateFollowButtons(interest) {
    const followButtons = document.querySelectorAll(".follow-button");
    followButtons.forEach((button) => {
        if (interest.includes(button.id)) {
            button.textContent = "Unfollow";
            button.classList.add("btn-outline-danger");
            button.classList.remove("btn-outline-dark");
        } else {
            button.textContent = "Follow";
            button.classList.add("btn-outline-dark");
            button.classList.remove("btn-outline-danger");
        }
    });
}

function getHistory() {
    const username = localStorage.getItem("username");
    const startDate = document.getElementById("start-date").value;
    const endDate = document.getElementById("end-date").value;
    fetch('/get-transaction-history?username=' + encodeURIComponent(username), {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
        },
        body: JSON.stringify({
            startDate: startDate,
            endDate: endDate,
        }),
    })
        .then((response) => response.json())
        .then((data) => {
            if (data.status === "success") {
                populateHistoryItems(data.history);
            } else {
                alert("Error getting history");
            }
        })
        .catch((error) => {
            console.error("Error:", error);
        });
}

function populateHistoryItems(historyItems) {
    var item;
    const historyList = document.querySelector(".history-list");
    historyList.innerHTML = "";

    if (historyItems.length === 0) {
        alert("No history found for the selected date range.");
        return;
    }

    historyItems.forEach((historyItem) => {
        item = {
            name: historyItem.name,
            type: historyItem.type,
            price: historyItem.price,
            timestamp: historyItem.timestamp,
            seller: historyItem.seller,
            buyer: historyItem.buyer,
          };
      
        const listItem = document.createElement("li");
        listItem.classList.add("history-item");
    
        const historyItemNameContainer = document.createElement("div");
        historyItemNameContainer.classList.add("col");
    
        const historyItemName = document.createElement("h4");
        historyItemName.textContent = item.name;
        historyItemNameContainer.appendChild(historyItemName);
    
        const historyItemInfoContainer = document.createElement("div");
        historyItemInfoContainer.classList.add("row");
    
        const historyItemTypeLabel = document.createElement("span");
        historyItemTypeLabel.textContent = "Type:";
        const historyItemType = document.createElement("span");
        historyItemType.textContent = item.type;

        const historyItemPriceLabel = document.createElement("span");
        historyItemPriceLabel.textContent = "Price:";
        const historyItemPrice = document.createElement("span");
        historyItemPrice.textContent = item.price;

        const historyItemTimestampLabel = document.createElement("span");
        historyItemTimestampLabel.textContent = "Timestamp:";
        const historyItemTimestamp = document.createElement("span");
        historyItemTimestamp.textContent = item.timestamp;

        const historyItemSellerLabel = document.createElement("span");
        historyItemSellerLabel.textContent = "Seller:";
        const historyItemSeller = document.createElement("span");
        historyItemSeller.textContent = item.seller;

        const historyItemBuyerLabel = document.createElement("span");
        historyItemBuyerLabel.textContent = "Buyer:";
        const historyItemBuyer = document.createElement("span");
        historyItemBuyer.textContent = item.buyer;
    
        const historyItemTypeDiv = document.createElement("div");
        historyItemTypeDiv.classList.add("col");
        historyItemTypeDiv.appendChild(historyItemTypeLabel);
        historyItemTypeDiv.appendChild(historyItemType);

        const historyItemPriceDiv = document.createElement("div");
        historyItemPriceDiv.classList.add("col");
        historyItemPriceDiv.appendChild(historyItemPriceLabel);
        historyItemPriceDiv.appendChild(historyItemPrice);

        const historyItemTimestampDiv = document.createElement("div");
        historyItemTimestampDiv.classList.add("col");
        historyItemTimestampDiv.appendChild(historyItemTimestampLabel);
        historyItemTimestampDiv.appendChild(historyItemTimestamp);

        const historyItemSellerDiv = document.createElement("div");
        historyItemSellerDiv.classList.add("col");
        historyItemSellerDiv.appendChild(historyItemSellerLabel);
        historyItemSellerDiv.appendChild(historyItemSeller);

        const historyItemBuyerDiv = document.createElement("div");
        historyItemBuyerDiv.classList.add("col");
        historyItemBuyerDiv.appendChild(historyItemBuyerLabel);
        historyItemBuyerDiv.appendChild(historyItemBuyer);
    
        historyItemInfoContainer.appendChild(historyItemTypeDiv);
        historyItemInfoContainer.appendChild(historyItemPriceDiv);
        historyItemInfoContainer.appendChild(historyItemTimestampDiv);
        historyItemInfoContainer.appendChild(historyItemSellerDiv);
        historyItemInfoContainer.appendChild(historyItemBuyerDiv);
    
        listItem.appendChild(historyItemNameContainer);
        listItem.appendChild(historyItemInfoContainer);
    
        document.querySelector(".history-list").appendChild(listItem);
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