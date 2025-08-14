package miniproject18;

import java.sql.*;
import java.util.ArrayList;

public class ProductInterest {
    public boolean toggleProductInterest(String username, String productType) {
        Connection con = MySqlCon.getInstance().getDatabase();
        String sql = "SELECT FollowOrUnfollowType(?, ?)";
        try {
            try (CallableStatement cstmt = con.prepareCall(sql)) {
                cstmt.setString(1, username);
                cstmt.setString(2, productType);


                ResultSet results = cstmt.executeQuery();
                if (results.next()) {
                    return true;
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
        return false;
    } 

    public ArrayList<String> getInterest(String username) {
        ArrayList<String> interest = new ArrayList<>();
        Connection con = MySqlCon.getInstance().getDatabase();
        String sql = "SELECT product_type FROM product_interests WHERE username = ?";
        try (CallableStatement cstmt = con.prepareCall(sql)) {
            cstmt.setString(1, username);
            ResultSet rs = cstmt.executeQuery();
            while (rs.next()) {
                interest.add(rs.getString("product_type"));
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
        return interest;
    }
}
