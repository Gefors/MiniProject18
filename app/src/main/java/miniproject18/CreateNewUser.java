package miniproject18;

import java.sql.*;



public class CreateNewUser  {
    public boolean registeruser(String firstName, String lastName, String birthDate, String email, String username, String password) {
        boolean result = false;
        MySqlCon sqlCon = MySqlCon.getInstance();
        Connection con = sqlCon.getDatabase();
        try {
            String sql = "SELECT * FROM users WHERE username = ?";
            try (CallableStatement cstmt2 = con.prepareCall(sql)) {
                cstmt2.setString(1, username);
                ResultSet results = cstmt2.executeQuery();
                if (!results.next()) {
                    sql = "SELECT AddUser(?, ?, ?, ?, ?, ?)";
                    try (CallableStatement cstmt = con.prepareCall(sql)) {
                        cstmt.setString(1, username);
                        cstmt.setString(2, firstName);
                        cstmt.setString(3, lastName);
                        cstmt.setDate(4, java.sql.Date.valueOf(birthDate));
                        cstmt.setString(5, email);
                        cstmt.setString(6, password);

                        results = cstmt.executeQuery();

                        result = true;
                    }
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
        return result;
    }
}   