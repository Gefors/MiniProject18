package miniproject18;

import java.sql.*;
import java.util.*;


public class ProductsInCarts {
    Connection con = MySqlCon.getInstance().getDatabase();

    public ArrayList<Product> getProductsInCarts(String sellerUsername) {
        ArrayList<Product> products = new ArrayList<>();
        String sql = "SELECT ci.username, p.username AS seller_username, p.product_id, p.type, p.price, " +
                        "p.year_of_production, p.color, p.condition, p.description, p.status " +
                        "FROM cart_items ci " +
                        "JOIN products p ON ci.product_id = p.product_id " +
                        "WHERE p.username = ? AND ci.username != ? AND p.status = TRUE";

        try (CallableStatement cstmt = con.prepareCall(sql)) {
            cstmt.setString(1, sellerUsername);
            cstmt.setString(2, sellerUsername);
            ResultSet rs = cstmt.executeQuery();
            while (rs.next()) {
                products.add(new Product(rs.getString("type"), 
                    rs.getBigDecimal("price").toString(), 
                    rs.getString("year_of_production"), 
                    rs.getString("color"), 
                    rs.getString("condition"), 
                    rs.getString("description"), 
                    rs.getString("seller_username"),
                    rs.getInt("product_id"),
                    rs.getString("username")
                ));;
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
        return products;
    }
}
