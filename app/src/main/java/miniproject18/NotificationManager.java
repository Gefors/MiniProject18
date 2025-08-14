package miniproject18;

import java.sql.*;
import java.util.*;


public class NotificationManager {
    public ArrayList<NotificationDetail> loadUserNotifications(String username) {
        Connection con = MySqlCon.getInstance().getDatabase();
        ArrayList<NotificationDetail> notifications = new ArrayList<>();
        String sql = "SELECT n.notification_id, n.message, n.read, n.notification_date, " +
                     "p.type, p.description " +
                     "FROM notifications n " +
                     "JOIN products p ON n.product_id = p.product_id " +
                     "WHERE n.username = ? " +
                     "ORDER BY n.notification_date DESC";

        try (CallableStatement cstmt = con.prepareCall(sql)) {
            cstmt.setString(1, username);
            ResultSet rs = cstmt.executeQuery();
            while (rs.next()) {
                notifications.add(new NotificationDetail(
                    rs.getInt("notification_id"),
                    rs.getString("message"),
                    rs.getBoolean("read"),
                    rs.getTimestamp("notification_date"),
                    rs.getString("type"),
                    rs.getString("description")
                ));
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

        return notifications;
    }

    public int getUnreadNotificationCount(String username) {
        Connection con = MySqlCon.getInstance().getDatabase();
        int unreadCount = 0;
        String sql = "SELECT COUNT(*) AS unread_count FROM notifications WHERE username = ? AND read = FALSE";

        try (CallableStatement cstmt = con.prepareCall(sql)) {
            cstmt.setString(1, username);
            ResultSet rs = cstmt.executeQuery();
            if (rs.next()) {
                unreadCount = rs.getInt("unread_count");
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

        return unreadCount;
    }

    public boolean markNotificationAsRead(int notificationId) {
        Connection con = MySqlCon.getInstance().getDatabase();
        String sql = "UPDATE notifications SET read = TRUE WHERE notification_id = ?";

        try (CallableStatement cstmt = con.prepareCall(sql)) {
            cstmt.setInt(1, notificationId);
            int updatedRows = cstmt.executeUpdate();
            return updatedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.format("SQL State: %s\n%s", e.getSQLState(), e.getMessage());
            }
        }
    }

}
