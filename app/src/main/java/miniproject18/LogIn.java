package miniproject18;

import java.sql.*;

public class LogIn {
    public boolean login(String username, String password) {
        MySqlCon sqlCon = MySqlCon.getInstance();
        Connection con = sqlCon.getDatabase();
        try {
            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
            try (CallableStatement cstmt = con.prepareCall(sql)) {
                cstmt.setString(1, username);
                cstmt.setString(2, password);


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
}
