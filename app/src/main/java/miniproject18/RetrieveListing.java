package miniproject18;

import java.util.*;
import java.sql.*;

public class RetrieveListing {

    public List<Product> getUserListedProducts(String username) {
        List<Product> productList = new ArrayList<>();
        MySqlCon sqlCon = MySqlCon.getInstance();
        Connection con = sqlCon.getDatabase();

        try {
            String sql = "SELECT * FROM Products WHERE username = ? AND status=true";
            try (CallableStatement cstmt = con.prepareCall(sql)) {
                cstmt.setString(1, username);

                ResultSet resultSet = cstmt.executeQuery();
                while (resultSet.next()) {
                    String productType = resultSet.getString("type");
                    String price = resultSet.getString("price");
                    String year = resultSet.getString("year_of_production");
                    String color = resultSet.getString("color");
                    String condition = resultSet.getString("condition");
                    String name = resultSet.getString("description");

                    Product product = new Product(productType, price, year, color, condition, name).clone();
                    productList.add(product);
                }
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
        return productList;
    }
}
