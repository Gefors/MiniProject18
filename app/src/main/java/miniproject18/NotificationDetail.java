package miniproject18;

public class NotificationDetail {
    public int notificationId;
    public String message;
    public boolean read;
    public java.sql.Timestamp notificationDate;
    public String productType;
    public String description;

    public NotificationDetail(int notificationId, String message, boolean read, java.sql.Timestamp notificationDate, String productType, String description) {
        this.notificationId = notificationId;
        this.message = message;
        this.read = read;
        this.notificationDate = notificationDate;
        this.productType = productType;
        this.description = description;
    }
    public String getDescription() {
        return description;
    }
    public String getMessage() {
        return message;
    }
    public java.sql.Timestamp getNotificationDate() {
        return notificationDate;
    }
    public int getNotificationId() {
        return notificationId;
    }
    public String getProductType() {
        return productType;
    }

    public boolean getRead() {
        return read;
    }
}
