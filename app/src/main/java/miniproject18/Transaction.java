package miniproject18;

import java.math.BigDecimal;
import java.sql.*;

public class Transaction {
    private int transactionId;
    private String buyerUsername;
    private String sellerUsername;
    private int productId;
    private Timestamp transactionDate;
    private String productDescription;
    private String productType;
    private BigDecimal productPrice;

    public Transaction(int transactionId, String buyerUsername, String sellerUsername, int productId, Timestamp transactionDate) {
        this.transactionId = transactionId;
        this.buyerUsername = buyerUsername;
        this.sellerUsername = sellerUsername;
        this.productId = productId;
        this.transactionDate = transactionDate;
    }

    public Transaction(int transactionId, String buyerUsername, String sellerUsername, int productId, Timestamp transactionDate, String productDescription, String productType, BigDecimal productPrice) {
        this.transactionId = transactionId;
        this.buyerUsername = buyerUsername;
        this.sellerUsername = sellerUsername;
        this.productId = productId;
        this.transactionDate = transactionDate;
        this.productDescription = productDescription;
        this.productType = productType;
        this.productPrice = productPrice;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public String getBuyerUsername() {
        return buyerUsername;
    }

    public String getSellerUsername() {
        return sellerUsername;
    }

    public int getProductId() {
        return productId;
    }

    public Timestamp getTransactionDate() {
        return transactionDate;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public BigDecimal getProductPrice() {
        return productPrice;
    }
    public String getProductType() {
        return productType;
    }

    
    @Override
    public String toString() {
        return "Transaction id: " + transactionId + "\n"
                + "Buyer username: " + buyerUsername + "\n"
                + "Seller username: " + sellerUsername + "\n"
                + "Product id: " + productId + "\n"
                + "Transaction date: " + transactionDate;
    }
}
