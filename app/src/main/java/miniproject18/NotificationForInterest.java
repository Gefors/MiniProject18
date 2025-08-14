package miniproject18;

import java.sql.*;
import java.util.*;

public class NotificationForInterest implements IObserver {
    
    @Override
    public void update(String productType) {
        createNotificationsForProductType(productType);
    }

    private void createNotificationsForProductType(String productType) {
        Connection con = MySqlCon.getInstance().getDatabase();
        
        String getProductSql = "SELECT product_id FROM products WHERE type = ? ORDER BY product_id DESC LIMIT 1";
        String createNotificationSql = "INSERT INTO notifications (username, product_id, message, read, notification_date) VALUES (?, ?, ?, FALSE, CURRENT_TIMESTAMP)";

        try (CallableStatement getProductStmt = con.prepareCall(getProductSql)) {
            getProductStmt.setString(1, productType);
            ResultSet rs = getProductStmt.executeQuery();
            if (rs.next()) {
                int productId = rs.getInt("product_id");
                try (CallableStatement createNotificationStmt = con.prepareCall(createNotificationSql)) {
                    for (String username : getInterestedUsers(productType)) {
                        createNotificationStmt.setString(1, username);
                        createNotificationStmt.setInt(2, productId);
                        createNotificationStmt.setString(3, "A new product of your interest has been added!");
                        createNotificationStmt.executeUpdate();
                    }
                }
            }
            con.close();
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
    
    private List<String> getInterestedUsers(String productType) {
        Connection con = MySqlCon.getInstance().getDatabase();
        List<String> usernames = new ArrayList<>();
        String sql = "SELECT username FROM product_interests WHERE product_type = ?";
        try (CallableStatement stmt = con.prepareCall(sql)) {
            stmt.setString(1, productType);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                usernames.add(rs.getString("username"));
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
        return usernames;
    } 

}
