package miniproject18;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import com.google.gson.*;
import java.util.*;
import java.text.SimpleDateFormat;
import io.javalin.Javalin;

public class Server {
    EventManager eventManager = new EventManager();
    AddListing addListing = new AddListing(eventManager);
    NotificationForInterest notificationForInterest = new NotificationForInterest();
    NotificationForBoughtProduct notificationForBoughtProduct = new NotificationForBoughtProduct();
    CartOperations cartOperations = new CartOperations();
    ProductInterest productInterest = new ProductInterest();
    TransactionManager transactionManager = new TransactionManager(eventManager);
    NotificationManager notificationManager = new NotificationManager();

    public void startServer() {
        eventManager.subscribe("newProduct", notificationForInterest);
        eventManager.subscribe("transactionCompleted", notificationForBoughtProduct);

        Javalin app = Javalin.create(config -> {
            config.addStaticFiles("/frontend");
        }).start(7000);

        app.get("/", ctx -> {
            String htmlContent = new String(Files.readAllBytes(Paths.get("app/src/main/resources/frontend/login.html")), StandardCharsets.UTF_8);
            ctx.html(htmlContent);
        });

        app.post("/register", ctx -> {
            JsonObject jsonObject = JsonParser.parseString(ctx.body()).getAsJsonObject();
            String fname = jsonObject.get("fname").getAsString();
            String lname = jsonObject.get("lname").getAsString();
            String dob = jsonObject.get("dob").getAsString();
            String email = jsonObject.get("email").getAsString();
            String usernameregister = jsonObject.get("usernameregister").getAsString();
            String passwordregister = jsonObject.get("passwordregister").getAsString();

            CreateNewUser newUser = new CreateNewUser();
            boolean result = newUser.registeruser(fname, lname, dob, email, usernameregister, passwordregister);
            JsonObject response = new JsonObject();
            response.addProperty("status", result ? "success" : "error");

            ctx.result(response.toString());
        });

        app.post("/login", ctx -> {
            JsonObject jsonObject = JsonParser.parseString(ctx.body()).getAsJsonObject();
            String username = jsonObject.get("usernamelogin").getAsString();
            String password = jsonObject.get("passwordlogin").getAsString();

            LogIn loginUser = new LogIn();
            boolean result = loginUser.login(username, password);

            JsonObject response = new JsonObject();
            response.addProperty("status", result ? "success" : "error");

            ctx.result(response.toString());
        });

        app.post("/search", ctx -> {
            String username = ctx.queryParam("username");

            JsonObject jsonObject = JsonParser.parseString(ctx.body()).getAsJsonObject();
            String type = jsonObject.get("type").getAsString();
            String minPrice = jsonObject.get("minPrice").getAsString();
            String maxPrice = jsonObject.get("maxPrice").getAsString();
            String condition = jsonObject.get("condition").getAsString();

            Search search = new Search();
            ArrayList<Product> products = search.search(type, minPrice, maxPrice, condition, username);

            JsonObject response = new JsonObject();
            if (products.size() < 1) {
                response.addProperty("status", "error");
            } else {
                response.addProperty("status", "success");
                JsonArray productsArray = new JsonArray();
                for (Product product : products) {
                    JsonObject productObject = new JsonObject();
                    productObject.addProperty("type", product.getProductType());
                    productObject.addProperty("price", product.getPrice());
                    productObject.addProperty("condition", product.getCondition());
                    productObject.addProperty("year", product.getYear());
                    productObject.addProperty("color", product.getColor());
                    productObject.addProperty("name", product.getName());
                    productObject.addProperty("seller", product.getSeller());
                    productObject.addProperty("productId", product.getProductId());
                    productsArray.add(productObject);
                }
                response.add("products", productsArray);
            }
            ctx.result(response.toString());
        });

        app.post("/add-product", ctx -> {
            JsonObject jsonObject = JsonParser.parseString(ctx.body()).getAsJsonObject();
            String productType = jsonObject.get("productType").getAsString();
            String price = jsonObject.get("price").getAsString();
            String year = jsonObject.get("year").getAsString();
            String color = jsonObject.get("color").getAsString();
            String condition = jsonObject.get("condition").getAsString();
            String name = jsonObject.get("name").getAsString();
            String username = jsonObject.get("username").getAsString();

            IProductPrototype newProduct = new Product(productType, price, year, color, condition, name).clone();

            boolean result = addListing.addListing(username, newProduct);

            JsonObject response = new JsonObject();
            response.addProperty("status", result ? "success" : "error");
            ctx.result(response.toString());
        });

        app.post("/add-to-cart", ctx -> {
            JsonObject jsonObject = JsonParser.parseString(ctx.body()).getAsJsonObject();
            String username = jsonObject.get("username").getAsString();
            String productId = jsonObject.get("productId").getAsString();
        
            boolean result = cartOperations.addToCart(username, productId);
        
            JsonObject response = new JsonObject();
            response.addProperty("status", result ? "success" : "error");
            ctx.result(response.toString());
        });

        app.post("/remove-from-cart", ctx -> {
            JsonObject jsonObject = JsonParser.parseString(ctx.body()).getAsJsonObject();
            String username = jsonObject.get("username").getAsString();
            String productName = jsonObject.get("productName").getAsString();
        
            CartOperations cartOperations = new CartOperations();
        
            boolean result = cartOperations.removeFromCart(username, productName);
        
            JsonObject response = new JsonObject();
            response.addProperty("status", result ? "success" : "error");
            ctx.result(response.toString());
        });

        app.get("/get-cart", ctx -> {
            String username = ctx.queryParam("username");

            CartOperations cartOperations = new CartOperations();

            List<Product> cartItems = cartOperations.getCart(username);

            JsonObject response = new JsonObject();
            if (cartItems.size() < 1) {
                response.addProperty("status", "error");
            } else {
                response.addProperty("status", "success");
                JsonArray cartItemsArray = new JsonArray();
                for (Product product : cartItems) {
                    JsonObject productObject = new JsonObject();
                    productObject.addProperty("type", product.getProductType());
                    productObject.addProperty("price", product.getPrice());
                    productObject.addProperty("condition", product.getCondition());
                    productObject.addProperty("year", product.getYear());
                    productObject.addProperty("color", product.getColor());
                    productObject.addProperty("name", product.getName());
                    productObject.addProperty("seller", product.getSeller());
                    productObject.addProperty("productId", product.getProductId());
                    cartItemsArray.add(productObject);
                }
                response.add("cartItems", cartItemsArray);
            }
            ctx.result(response.toString());
        });

        app.get("/get-listed-products", ctx -> {
            String username = ctx.queryParam("username");
        
            RetrieveListing retrieveListing = new RetrieveListing();
            List<Product> productList = retrieveListing.getUserListedProducts(username);
        
            JsonArray productArray = new JsonArray();
            for (Product product : productList) {
                JsonObject productJson = new JsonObject();
                productJson.addProperty("name", product.getName());
                productJson.addProperty("productType", product.getProductType());
                productJson.addProperty("price", product.getPrice());
                productJson.addProperty("year", product.getYear());
                productJson.addProperty("color", product.getColor());
                productJson.addProperty("condition", product.getCondition());
                productArray.add(productJson);
            }
        
            JsonObject response = new JsonObject();
            response.addProperty("status", "success");
            response.add("products", productArray);
        
            Gson gson = new Gson();
            String jsonResponse = gson.toJson(response); 
            ctx.result(jsonResponse).contentType("application/json"); 
        });

        app.get("/your-offers", ctx -> {
            String username = ctx.queryParam("username");

            ProductsInCarts productsInCarts = new ProductsInCarts();
            List<Product> productInCartList = productsInCarts.getProductsInCarts(username);

            JsonArray productArray = new JsonArray();
            for(Product product : productInCartList) {
                JsonObject productJson = new JsonObject();
                productJson.addProperty("name", product.getName());
                productJson.addProperty("productType", product.getProductType());
                productJson.addProperty("price", product.getPrice());
                productJson.addProperty("year", product.getYear());
                productJson.addProperty("color", product.getColor());
                productJson.addProperty("condition", product.getCondition());
                productJson.addProperty("productId", product.getProductId());
                productJson.addProperty("buyerUsername", product.getBuyer());
                productJson.addProperty("sellerUsername", product.getSeller());
                productArray.add(productJson);
            }

            JsonObject response = new JsonObject();
            response.addProperty("status", "success");
            response.add("yourOffers", productArray);
            
            Gson gson = new Gson();
            String jsonResponse = gson.toJson(response); 
            ctx.result(jsonResponse).contentType("application/json"); 

        });

        app.post("/accept-offer", ctx -> {
            JsonObject jsonObject = JsonParser.parseString(ctx.body()).getAsJsonObject();
            String productId = jsonObject.get("productId").getAsString();
            String buyerUsername = jsonObject.get("buyerUsername").getAsString();
            String sellerUsername = jsonObject.get("sellerUsername").getAsString();

            boolean result = transactionManager.acceptTransaction(buyerUsername, sellerUsername, Integer.parseInt(productId));
            JsonObject response = new JsonObject();
            response.addProperty("status", result ? "success" : "error");
            ctx.result(response.toString());
        });

        app.post("/decline-offer", ctx -> {
            JsonObject jsonObject = JsonParser.parseString(ctx.body()).getAsJsonObject();
            String productId = jsonObject.get("productId").getAsString();
            String buyerUsername = jsonObject.get("buyerUsername").getAsString();

            boolean result = transactionManager.declineTransaction(buyerUsername, Integer.parseInt(productId));
            JsonObject response = new JsonObject();
            response.addProperty("status", result ? "success" : "error");
            ctx.result(response.toString());
        });

        app.post("/add-remove-interest", ctx -> {
            JsonObject jsonObject = JsonParser.parseString(ctx.body()).getAsJsonObject();
            String username = jsonObject.get("username").getAsString();
            String productType = jsonObject.get("type").getAsString();

            boolean result = productInterest.toggleProductInterest(username, productType);
            JsonObject response = new JsonObject();
            response.addProperty("status", result ? "success" : "error");
            ctx.result(response.toString());
        });

        app.post("/get-interest", ctx -> {
            String username = ctx.queryParam("username");

            List<String> interests = productInterest.getInterest(username);

            JsonObject response = new JsonObject();
            response.addProperty("status", "success");
            JsonArray interestsArray = new JsonArray();
            for (String interest : interests) {
                interestsArray.add(interest);
            }
            response.add("interests", interestsArray);
            ctx.result(response.toString());
        });
        
        app.post("/get-transaction-history", ctx -> {
            SearchTransactionHistory searchTransactionHistory = new SearchTransactionHistory();

            JsonObject jsonObject = JsonParser.parseString(ctx.body()).getAsJsonObject();
            String username = ctx.queryParam("username");
            String start = jsonObject.get("startDate").getAsString();
            String end = jsonObject.get("endDate").getAsString();

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd' 'HH:mm:ss");
            Date startDate = dateFormat.parse(start);
            Date endDate = dateFormat.parse(end);
            java.sql.Date sqlStartDate = new java.sql.Date(startDate.getTime());
            java.sql.Date sqlEndDate = new java.sql.Date(endDate.getTime());

            List<Transaction> searchTransactionHistories = searchTransactionHistory.getUserTransactions(username, sqlStartDate, sqlEndDate);
            
            JsonArray transactionsArray = new JsonArray();
            for(Transaction transaction : searchTransactionHistories) {
                JsonObject transactionJson = new JsonObject();
                transactionJson.addProperty("name", transaction.getProductDescription());
                transactionJson.addProperty("type", transaction.getProductType());
                transactionJson.addProperty("price", transaction.getProductPrice());
                transactionJson.addProperty("seller", transaction.getSellerUsername());
                transactionJson.addProperty("buyer", transaction.getBuyerUsername());

                String formattedDate = dateTimeFormat.format(transaction.getTransactionDate());
                transactionJson.addProperty("timestamp", formattedDate);
                transactionsArray.add(transactionJson);
            }

            JsonObject response = new JsonObject();
            response.addProperty("status", "success");
            response.add("history", transactionsArray);
            
            Gson gson = new Gson();
            String jsonResponse = gson.toJson(response); 
            ctx.result(jsonResponse).contentType("application/json"); 
        });

        app.get("/get-notifications", ctx -> {
            String username = ctx.queryParam("username");

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd' 'HH:mm:ss");
            
            List<NotificationDetail> notifications = notificationManager.loadUserNotifications(username);

            JsonArray notificationArray = new JsonArray();
            for(NotificationDetail notification : notifications) {
                JsonObject notificationJson = new JsonObject();
                notificationJson.addProperty("notification_id", notification.getNotificationId());
                notificationJson.addProperty("message", notification.getMessage());
                notificationJson.addProperty("is_read", notification.getRead());

                String formattedDate = dateFormat.format(notification.getNotificationDate());
                notificationJson.addProperty("notification_date", formattedDate);
                notificationJson.addProperty("product_type", notification.getProductType());
                notificationJson.addProperty("description", notification.getDescription());
                notificationArray.add(notificationJson);
            }

            JsonObject response = new JsonObject();
            response.addProperty("status", "success");
            response.add("notifications", notificationArray);
            
            Gson gson = new Gson();
            String jsonResponse = gson.toJson(response); 
            ctx.result(jsonResponse).contentType("application/json"); 

        });

        app.get("/get-unread-count", ctx -> {
            String username = ctx.queryParam("username");
            int unreadCount = notificationManager.getUnreadNotificationCount(username);

            JsonObject response = new JsonObject();
            response.addProperty("status", "success");
            response.addProperty("unread_count", unreadCount);

            ctx.result(response.toString()).contentType("application/json");

        });

        app.post("/mark-notification-as-read", ctx -> {
            JsonObject jsonObject = JsonParser.parseString(ctx.body()).getAsJsonObject();
            int notification_id = jsonObject.get("notification_id").getAsInt();

            boolean result = notificationManager.markNotificationAsRead(notification_id);
            JsonObject response = new JsonObject();
            response.addProperty("status", result ? "success" : "error");
            ctx.result(response.toString());
        });

    }

    public static void main(String[] args) {
        new Server().startServer();
    }
}

