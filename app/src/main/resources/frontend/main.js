function populateItemsListed(searchResults) {
    var product;
    const productList = document.querySelector(".product-list");
    productList.innerHTML = "";

    searchResults.forEach((searchResult) => {
        product = {
            name: searchResult.name,
            type: searchResult.type,
            year: searchResult.year,
            condition: searchResult.condition,
            color: searchResult.color,
            price: searchResult.price,
            seller: searchResult.seller,
            productId: searchResult.productId,
          };
      
        const listItem = document.createElement("li");
        listItem.classList.add("product-item");

        const productNameContainer = document.createElement("div");
        productNameContainer.classList.add("col");
    
        const productName = document.createElement("h4");
        productName.textContent = product.name;
        productNameContainer.appendChild(productName);
    
        const productInfoContainer = document.createElement("div");
        productInfoContainer.classList.add("row");

        const productTypeLabel = document.createElement("span");
        productTypeLabel.textContent = "Type:";
        const productType = document.createElement("span");
        productType.textContent = product.type;
    
        const productYearLabel = document.createElement("span");
        productYearLabel.textContent = "Year:";
        const productYear = document.createElement("span");
        productYear.textContent = product.year;
    
        const productConditionLabel = document.createElement("span");
        productConditionLabel.textContent = "Condition:";
        const productCondition = document.createElement("span");
        productCondition.textContent = product.condition;
    
        const productColorLabel = document.createElement("span");
        productColorLabel.textContent = "Color:";
        const productColor = document.createElement("span");
        productColor.textContent = product.color;

        const productPriceLabel = document.createElement("span");
        productPriceLabel.textContent = "Price:";
        const productPrice = document.createElement("span");
        productPrice.textContent = product.price;

        const productSellerLabel = document.createElement("span");
        productSellerLabel.textContent = "Seller:";
        const productSeller = document.createElement("span");
        productSeller.textContent = product.seller;
    
        const productTypeDiv = document.createElement("div");
        productTypeDiv.classList.add("col");
        productTypeDiv.appendChild(productTypeLabel);
        productTypeDiv.appendChild(productType);
    
        const productYearDiv = document.createElement("div");
        productYearDiv.classList.add("col");
        productYearDiv.appendChild(productYearLabel);
        productYearDiv.appendChild(productYear);
    
        const productConditionDiv = document.createElement("div");
        productConditionDiv.classList.add("col");
        productConditionDiv.appendChild(productConditionLabel);
        productConditionDiv.appendChild(productCondition);
    
        const productColorDiv = document.createElement("div");
        productColorDiv.classList.add("col");
        productColorDiv.appendChild(productColorLabel);
        productColorDiv.appendChild(productColor);

        const productPriceDiv = document.createElement("div");
        productPriceDiv.classList.add("col");
        productPriceDiv.appendChild(productPriceLabel);
        productPriceDiv.appendChild(productPrice);

        const productSellerDiv = document.createElement("div");
        productSellerDiv.classList.add("col");
        productSellerDiv.appendChild(productSellerLabel);
        productSellerDiv.appendChild(productSeller);
    
        productInfoContainer.appendChild(productTypeDiv);
        productInfoContainer.appendChild(productYearDiv);
        productInfoContainer.appendChild(productConditionDiv);
        productInfoContainer.appendChild(productColorDiv);
        productInfoContainer.appendChild(productPriceDiv);
        productInfoContainer.appendChild(productSellerDiv);
    
        const addToCartButton = document.createElement("button");
        addToCartButton.textContent = "Add to Cart";
        addToCartButton.dataset.productId = product.productId;
        addToCartButton.addEventListener("click", function() {
          handleAddToCart(this.dataset.productId); 
        });
        listItem.appendChild(addToCartButton);
    
        listItem.appendChild(productNameContainer);
        listItem.appendChild(productInfoContainer);
        listItem.appendChild(addToCartButton);
    
        document.querySelector(".product-list").appendChild(listItem);
    });
  }

  function handleAddToCart(productId) {
    const username = localStorage.getItem("username");
    fetch('/add-to-cart', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify({ productId: productId, username: username})
    })
    .then(response => response.json())
    .then(data => {
        if (data.status === "success") {
            getCart();
            search();
        } else if (data.status === "error") {
            alert('Failed to add product to cart.');
        }
    })
    .catch(error => {
        console.error('Error:', error);
    });
}

  function search() {
    const type = document.getElementById("product-type").value;
    const minPrice = document.getElementById("price-min").value;
    const maxPrice = document.getElementById("price-max").value;
    const condition = document.getElementById("condition").value;
    const username = localStorage.getItem("username");
  
    fetch("/search?username=" + encodeURIComponent(username), {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        type: type,
        minPrice: minPrice,
        maxPrice: maxPrice,
        condition: condition,
      }),
    })
      .then((response) => response.json())
      .then((data) => {
        if (data.status === "success") {
          populateItemsListed(data.products);
        } else if (data.status === "error") {
          alert("No search results!");
        }
      })
      .catch((error) => {
        console.error("Error:", error);
      });
  }

  function populateCartItems(cartItems) {
    var item;
    const cartList = document.querySelector(".cart-list");
    cartList.innerHTML = "";

    cartItems.forEach((cartItem) => {
        item = {
            name: cartItem.name,
            type: cartItem.type,
            year: cartItem.year,
            condition: cartItem.condition,
            color: cartItem.color,
            price: cartItem.price,
            seller: cartItem.seller,
            productId: cartItem.productId,
          };
      
        const listItem = document.createElement("li");
        listItem.classList.add("product-item");
    
        
        const cartItemNameContainer = document.createElement("div");
        cartItemNameContainer.classList.add("col");
    
        const cartItemName = document.createElement("h4");
        cartItemName.textContent = item.name;
        cartItemNameContainer.appendChild(cartItemName);
    
        const cartItemInfoContainer = document.createElement("div");
        cartItemInfoContainer.classList.add("row");
    
        const cartItemTypeLabel = document.createElement("span");
        cartItemTypeLabel.textContent = "Type:";
        const cartItemType = document.createElement("span");
        cartItemType.textContent = item.type;
    
        const cartItemYearLabel = document.createElement("span");
        cartItemYearLabel.textContent = "Year:";
        const cartItemYear = document.createElement("span");
        cartItemYear.textContent = item.year;
    
        const cartItemConditionLabel = document.createElement("span");
        cartItemConditionLabel.textContent = "Condition:";
        const cartItemCondition = document.createElement("span");
        cartItemCondition.textContent = item.condition;
    
        const cartItemColorLabel = document.createElement("span");
        cartItemColorLabel.textContent = "Color:";
        const cartItemColor = document.createElement("span");
        cartItemColor.textContent = item.color;

        const cartItemPriceLabel = document.createElement("span");
        cartItemPriceLabel.textContent = "Price:";
        const cartItemPrice = document.createElement("span");
        cartItemPrice.textContent = item.price;

        const cartItemSellerLabel = document.createElement("span");
        cartItemSellerLabel.textContent = "Seller:";
        const cartItemSeller = document.createElement("span");
        cartItemSeller.textContent = item.seller;
    
        const cartItemTypeDiv = document.createElement("div");
        cartItemTypeDiv.classList.add("col");
        cartItemTypeDiv.appendChild(cartItemTypeLabel);
        cartItemTypeDiv.appendChild(cartItemType);
    
        const cartItemYearDiv = document.createElement("div");
        cartItemYearDiv.classList.add("col");
        cartItemYearDiv.appendChild(cartItemYearLabel);
        cartItemYearDiv.appendChild(cartItemYear);
    
        const cartItemConditionDiv = document.createElement("div");
        cartItemConditionDiv.classList.add("col");
        cartItemConditionDiv.appendChild(cartItemConditionLabel);
        cartItemConditionDiv.appendChild(cartItemCondition);
    
        const cartItemColorDiv = document.createElement("div");
        cartItemColorDiv.classList.add("col");
        cartItemColorDiv.appendChild(cartItemColorLabel);
        cartItemColorDiv.appendChild(cartItemColor);

        const cartItemPriceDiv = document.createElement("div");
        cartItemPriceDiv.classList.add("col");
        cartItemPriceDiv.appendChild(cartItemPriceLabel);
        cartItemPriceDiv.appendChild(cartItemPrice);

        const cartItemSellerDiv = document.createElement("div");
        cartItemSellerDiv.classList.add("col");
        cartItemSellerDiv.appendChild(cartItemSellerLabel);
        cartItemSellerDiv.appendChild(cartItemSeller);
    
        cartItemInfoContainer.appendChild(cartItemTypeDiv);
        cartItemInfoContainer.appendChild(cartItemYearDiv);
        cartItemInfoContainer.appendChild(cartItemConditionDiv);
        cartItemInfoContainer.appendChild(cartItemColorDiv);
        cartItemInfoContainer.appendChild(cartItemPriceDiv);
        cartItemInfoContainer.appendChild(cartItemSellerDiv);
    
        listItem.appendChild(cartItemNameContainer);
        listItem.appendChild(cartItemInfoContainer);
    
        document.querySelector(".cart-list").appendChild(listItem);
    });
  }

  window.onload = function() {
    search();
    getCart();
    getNumberOfNotifications();
    getLoggedInUser();
  }

  function getCart() {
    const username = localStorage.getItem("username");
    fetch('/get-cart?username=' + encodeURIComponent(username))
      .then(response => response.json())
      .then(data => {
        if (data.status === 'success') {
          populateCartItems(data.cartItems);
        } else {
          console.error("Error fetching cart items");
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