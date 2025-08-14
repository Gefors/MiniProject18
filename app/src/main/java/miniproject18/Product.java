package miniproject18;

public class Product implements IProductPrototype{
    private int productId;
    private String productType;
    private String price;
    private String year;
    private String color;
    private String condition;
    private String name;
    private String seller;
    private String buyer;

    public Product(String productType, String price, String year, String color, String condition, String name) {
        this.productType = productType;
        this.price = price;
        this.year = year;
        this.color = color;
        this.condition = condition;
        this.name = name;
    }

    public Product(String productType, String price, String year, String color, String condition, String name, String seller, int productId) {
        this.productType = productType;
        this.price = price;
        this.year = year;
        this.color = color;
        this.condition = condition;
        this.name = name;
        this.seller = seller;
        this.productId = productId;
    }

    public Product(String productType, String price, String year, String color, String condition, String name, String seller, int productId, String buyer) {
        this.productType = productType;
        this.price = price;
        this.year = year;
        this.color = color;
        this.condition = condition;
        this.name = name;
        this.seller = seller;
        this.productId = productId;
        this.buyer = buyer;
    }
    
    @Override
    public Product clone() {
        return new Product(productType, price, year, color, condition, name);
    }

    public String getProductType() {
        return productType;
    }

    public String getPrice() {
        return price;
    }

    public String getYear() {
        return year;
    }

    public String getColor() {
        return color;
    }

    public String getCondition() {
        return condition;
    }

    public String getName() {
        return name;
    }

    public String getSeller() {
        return seller;
    }


    public int getProductId() {
        return productId;
    }

    public String getBuyer() {
        return buyer;
    }

    @Override
    public String toString() {
        return "Product type: " + productType + "\n"
                + "Price: " + price + "\n"
                + "Year: " + year + "\n"
                + "Color: " + color + "\n"
                + "Condition: " + condition + "\n"
                + "Name: " + name;
    }


}