package miniproject18;

import java.sql.*;

public class MySqlCon {
    private static MySqlCon instance;

    private MySqlCon() {
    }

    public static MySqlCon getInstance() {
        if (instance == null) {
            instance = new MySqlCon();
        }
        return instance;
    }

    public Connection getDatabase() {
        Connection con = null;

        try {

            Class.forName("org.postgresql.Driver");
            con = DriverManager
                    .getConnection("jdbc:postgresql://pgserver.mau.se:5432/miniprojectmarketplace",
                            "username", "password");
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println(e.getClass().getName() + ": " + e.getMessage());
            System.exit(0);
        }
        return con;
    }
}