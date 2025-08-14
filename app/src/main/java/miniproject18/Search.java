package miniproject18;
import java.sql.*;
import java.util.ArrayList;

public class Search {
    public ArrayList<Product> search(String type, String minPrice, String maxPrice, String condition, String username) {
        int minPriceInt = 0;
        int maxPriceInt = 0;

        if (type.equals("")) {
            type = null;
        }
        if (condition.equals("")) {
            condition = null;
        }
        if (minPrice.equals("")) {
            minPriceInt = 0;
        } else {
            minPriceInt = Integer.parseInt(minPrice);
        }
        if (maxPrice.equals("")) {
            maxPriceInt = Integer.MAX_VALUE;
        } else {
            maxPriceInt = Integer.parseInt(maxPrice);
        }

        MySqlCon sqlCon = MySqlCon.getInstance();
        Connection con = sqlCon.getDatabase();
        String sql = "SELECT * FROM Search(?, ?, ?, ?, ?)";
        ArrayList<Product> products = new ArrayList<Product>();
        try (CallableStatement cstmt = con.prepareCall(sql)) {
            cstmt.setString(1, username);
            cstmt.setString(2, type);
            cstmt.setInt(3, minPriceInt);
            cstmt.setInt(4, maxPriceInt);
            cstmt.setString(5, condition);
            ResultSet rs = cstmt.executeQuery();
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
