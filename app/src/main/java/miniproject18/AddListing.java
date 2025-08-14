package miniproject18;

import java.math.BigDecimal;
import java.sql.*;


public class AddListing {
    private EventManager eventManager;

    public AddListing(EventManager eventManager) {
        this.eventManager = eventManager;
    }
    

    public boolean addListing(String username, IProductPrototype product) {
        boolean result = false;
        MySqlCon sqlCon = MySqlCon.getInstance();
        Connection con = sqlCon.getDatabase();
        String sql = "SELECT AddProduct(?, ?, ?, ?, ?, ?, ?)";
        try (CallableStatement cstmt = con.prepareCall(sql)) {
            cstmt.setString(1, username);
            cstmt.setString(2, product.getProductType());
            cstmt.setBigDecimal(3, new BigDecimal(product.getPrice()));
            cstmt.setInt(4, Integer.parseInt(product.getYear()));
            cstmt.setString(5, product.getColor());
            cstmt.setString(6, product.getCondition());
            cstmt.setString(7, product.getName());

            cstmt.execute();
            eventManager.notify("newProduct", product.getProductType());

            result = true;
            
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
}

