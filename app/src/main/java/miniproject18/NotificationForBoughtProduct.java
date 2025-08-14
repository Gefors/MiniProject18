package miniproject18;

import java.sql.*;

public class NotificationForBoughtProduct implements IObserver {

    @Override
    public void update(String buyerUsername) {
        createNotificationForBuyer(buyerUsername);
    }
    
    private void createNotificationForBuyer(String buyerUsername) {
        Connection con = MySqlCon.getInstance().getDatabase();
        String getLatestTransactionSql = "SELECT product_id FROM transactions WHERE buyer_username = ? ORDER BY transaction_date DESC LIMIT 1";
        String createNotificationSql = "INSERT INTO notifications (username, product_id, message, read, notification_date) VALUES (?, ?, ?, FALSE, CURRENT_TIMESTAMP)";

        try (CallableStatement getLatestTransactionStmt = con.prepareCall(getLatestTransactionSql)) {
            getLatestTransactionStmt.setString(1, buyerUsername);
            ResultSet rs = getLatestTransactionStmt.executeQuery();
            if (rs.next()) {
                int productId = rs.getInt("product_id");
                try (CallableStatement createNotificationStmt = con.prepareCall(createNotificationSql)) {
                    createNotificationStmt.setString(1, buyerUsername);
                    createNotificationStmt.setInt(2, productId);
                    createNotificationStmt.setString(3, "You bought an item successfully!");
                    createNotificationStmt.executeUpdate();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.format("SQL State: %s\n%s", e.getSQLState(), e.getMessage());
            }
        }
    }
}

