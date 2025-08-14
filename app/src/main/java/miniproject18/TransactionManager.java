package miniproject18;

import java.sql.*;

public class TransactionManager {

    private EventManager eventManager;

    public TransactionManager(EventManager eventManager) {
        this.eventManager = eventManager;
    }

    public boolean acceptTransaction(String buyerUsername, String sellerUsername, int productId) {
        Connection con = MySqlCon.getInstance().getDatabase();
        String insertTransactionSql = "INSERT INTO transactions (buyer_username, seller_username, product_id) VALUES (?, ?, ?)";
        String updateProductSql = "UPDATE products SET status = false WHERE product_id = ?";

        try (CallableStatement insertPstmt = con.prepareCall(insertTransactionSql);
             CallableStatement updatePstmt = con.prepareCall(updateProductSql)) {

            insertPstmt.setString(1, buyerUsername);
            insertPstmt.setString(2, sellerUsername);
            insertPstmt.setInt(3, productId);
            insertPstmt.executeUpdate();
            updatePstmt.setInt(1, productId);
            updatePstmt.executeUpdate();

            eventManager.notify("transactionCompleted", buyerUsername);
            con.close();
            return true;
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

    public boolean declineTransaction(String buyerUsername, int productId) {
        Connection con = MySqlCon.getInstance().getDatabase();
        String sql = "DELETE FROM cart_items WHERE username = ? AND product_id = ?";

        try (CallableStatement cstmt = con.prepareCall(sql)) {
            cstmt.setString(1, buyerUsername);
            cstmt.setInt(2, productId);

            int affectedRows = cstmt.executeUpdate();
            return affectedRows > 0;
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
