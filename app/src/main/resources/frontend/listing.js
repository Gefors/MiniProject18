function addProduct() {
  const productTypeSelect = document.getElementById("product-type").value;
  const nameInput = document.getElementById("name").value;
  const priceInput = document.getElementById("price").value;
  const yearInput = document.getElementById("year").value;
  const colorInput = document.getElementById("color").value;
  const conditionSelect = document.getElementById("condition").value;
  const username = localStorage.getItem("username");

  fetch("/add-product", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({
      productType: productTypeSelect,
      name: nameInput,
      price: priceInput,
      year: yearInput,
      color: colorInput,
      condition: conditionSelect,
      username: username,
    }),
  })
    .then((response) => response.json())
    .then((data) => {
      if (data.status === "success") {
        alert("Product Added!");
        populateMyListings();
      } else {
        alert("Product not added!");
      }
    })
    .catch((error) => {
      console.error("Error:", error);
    });
}



window.onload = function() {
  populateMyListings();
  populateMyOffers();
  getNumberOfNotifications();
  getLoggedInUser();
};

function populateMyOffers() {
  const username = localStorage.getItem("username");

  const offerList = document.querySelector(".offer-list");

  while (offerList.firstChild) {
    offerList.removeChild(offerList.firstChild);
  }

  fetch('/your-offers?username=' + encodeURIComponent(username))
    .then(response => response.json())
    .then(data => {
      if (data.status === 'success') {
        const offerInfo = data.yourOffers;

        offerInfo.forEach(offer => {
          const listItem = document.createElement("li");
          listItem.classList.add("offer-list");

          const offerInfoContainer = document.createElement("div");
          offerInfoContainer.classList.add("offer-info");

          const offerName = document.createElement("h4");
          offerName.textContent = offer.name;
          offerInfoContainer.appendChild(offerName);

          const offerType = document.createElement("p");
          offerType.textContent = "Type: " + offer.productType;
          const offerYear = document.createElement("p");
          offerYear.textContent = "Year: " + offer.year;
          const offerPrice = document.createElement("p");
          offerYear.textContent = "Price: " + offer.price;
          const offerColor = document.createElement("p");
          offerColor.textContent = "Color: " + offer.color;
          const offerCondition = document.createElement("p");
          offerCondition.textContent = "Condition: " + offer.condition;
          const offerBuyer = document.createElement("p");
          offerBuyer.textContent = "Buyer: " + offer.buyerUsername;
          
          const acceptButton = document.createElement("button");
          acceptButton.textContent = "Accept";
          acceptButton.classList.add("btn", "btn-outline-primary");
          acceptButton.addEventListener("click", () => {
            acceptOffer(offer.productId, offer.buyerUsername, offer.sellerUsername);
          });

          const declineButton = document.createElement("button");
          declineButton.textContent = "Decline";
          declineButton.classList.add("btn", "btn-outline-danger");
          declineButton.addEventListener("click", () => {
            declineOffer(offer.productId, offer.buyerUsername);
          });

          offerInfoContainer.appendChild(offerType);
          offerInfoContainer.appendChild(offerYear);
          offerInfoContainer.appendChild(offerPrice);
          offerInfoContainer.appendChild(offerColor);
          offerInfoContainer.appendChild(offerCondition);
          offerInfoContainer.appendChild(offerBuyer);

          offerInfoContainer.appendChild(acceptButton);
          offerInfoContainer.appendChild(declineButton);

          listItem.appendChild(offerInfoContainer);

          offerList.appendChild(listItem);
      });
  } else {
      console.log("Error fetching offers");
  }
})
.catch(error => {
  console.error('Error fetching offers:', error);
    });
}

function populateMyListings() {
  const username = localStorage.getItem("username");

  const listingList = document.querySelector(".listing-list");

  while (listingList.firstChild) {
    listingList.removeChild(listingList.firstChild);
  }

  fetch('/get-listed-products?username=' + encodeURIComponent(username))  
      .then(response => response.json())
      .then(data => {
          if (data.status === 'success') {
              const productList = data.products;

              productList.forEach(product => {
                  const listItem = document.createElement("li");
                  listItem.classList.add("listing-list");

                  const productInfoContainer = document.createElement("div");
                  productInfoContainer.classList.add("product-info");

                  const productName = document.createElement("h4");
                  productName.textContent = product.name;
                  productInfoContainer.appendChild(productName);

                  const productType = document.createElement("p");
                  productType.textContent = "Type: " + product.productType;
                  const productYear = document.createElement("p");
                  productYear.textContent = "Year: " + product.year;
                  const productPrice = document.createElement("p");
                  productPrice.textContent = "Price: " + product.price;
                  const productColor = document.createElement("p");
                  productColor.textContent = "Color: " + product.color;
                  const productCondition = document.createElement("p");
                  productCondition.textContent = "Condition: " + product.condition;

                  productInfoContainer.appendChild(productType);
                  productInfoContainer.appendChild(productYear);
                  productInfoContainer.appendChild(productPrice);
                  productInfoContainer.appendChild(productColor);
                  productInfoContainer.appendChild(productCondition);

                  listItem.appendChild(productInfoContainer);

                  listingList.appendChild(listItem);
              });
          } else {
              console.log("Error fetching products");
          }
      })
      .catch(error => {
          console.error('Error fetching products:', error);
      });
}

function acceptOffer(productId, buyerUsername, sellerUsername) {
  fetch('/accept-offer', {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({
      productId: productId,
      buyerUsername: buyerUsername,
      sellerUsername: sellerUsername,
    }),
  })
    .then(response => response.json())
    .then(data => {
      if (data.status === "success") {
        populateMyListings();
        populateMyOffers();
      } else {
        alert("Offer not accepted!");
      }
    })
    .catch(error => {
      console.error("Error:", error);
    });
}

function declineOffer(productId, buyerUsername) {
  fetch('/decline-offer', {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({
      productId: productId,
      buyerUsername: buyerUsername,
    }),
  })
    .then(response => response.json())
    .then(data => {
      if (data.status === "success") {
        populateMyOffers();
      } else {
        alert("Offer not declined!");
      }
    })
    .catch(error => {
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