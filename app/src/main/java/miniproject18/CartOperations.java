package miniproject18;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartOperations {

    public boolean addToCart(String username, String productId) {
        boolean result = false;
        MySqlCon sqlCon = MySqlCon.getInstance();
        Connection con = sqlCon.getDatabase();
        String sql = "INSERT INTO cart_items (product_id, username) VALUES (?, ?)";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, Integer.parseInt(productId));
            pstmt.setString(2, username);

            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                result = true;
            }

            con.close();
        } catch (SQLException e) {
            System.err.format("SQL State: %s\n%s", e.getSQLState(), e.getMessage());
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.format("SQL State: %s\n%s", e.getSQLState(), e.getMessage());
            }
        }
        return result;
    }

    public boolean removeFromCart(String username, String productName) {
        boolean result = false;
        MySqlCon sqlCon = MySqlCon.getInstance();
        Connection con = sqlCon.getDatabase();
        String sql = "DELETE FROM cart_items WHERE product_id = ? AND username = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, productName);

            int rowsDeleted = pstmt.executeUpdate();
            if (rowsDeleted > 0) {
                result = true;
            }

            con.close();
        } catch (SQLException e) {
            System.err.format("SQL State: %s\n%s", e.getSQLState(), e.getMessage());
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.format("SQL State: %s\n%s", e.getSQLState(), e.getMessage());
            }
        }
        return result;
    }

    public List<Product> getCart(String username) {
        List<Product> products = new ArrayList<>();
        MySqlCon sqlCon = MySqlCon.getInstance();
        Connection con = sqlCon.getDatabase();
        String sql = "SELECT ci.cart_item_id, p.product_id, p.username, p.type, p.price, p.year_of_production, p.color, p.condition, p.description, p.status " +
                     "FROM cart_items ci " +
                     "JOIN products p ON ci.product_id = p.product_id " +
                     "WHERE ci.username = ? AND p.status = true";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                products.add(new Product(rs.getString("type"), rs.getBigDecimal("price").toString(), rs.getString("year_of_production"), rs.getString("color"), rs.getString("condition"), rs.getString("description"), rs.getString("username"), rs.getInt("product_id")));
            }

            con.close();
        } catch (SQLException e) {
            System.err.format("SQL State: %s\n%s", e.getSQLState(), e.getMessage());
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.format("SQL State: %s\n%s", e.getSQLState(), e.getMessage());
            }
        }
        return products;
    }
}