package miniproject18;

import java.util.*;
import java.sql.Date;
import java.sql.*;


public class SearchTransactionHistory {

    public ArrayList<Transaction> getUserTransactions(String username, Date startDate, Date endDate) {
    Connection con = MySqlCon.getInstance().getDatabase();
    ArrayList<Transaction> transactions = new ArrayList<>();
    String sql = "SELECT * FROM getTransactionsWithinDates(?, ?, ?)";

    Calendar calStart = Calendar.getInstance();
        calStart.setTime(startDate);
        calStart.set(Calendar.HOUR_OF_DAY, 0);
        calStart.set(Calendar.MINUTE, 0);
        calStart.set(Calendar.SECOND, 0);
        calStart.set(Calendar.MILLISECOND, 0);

        Calendar calEnd = Calendar.getInstance();
        calEnd.setTime(endDate);
        calEnd.set(Calendar.HOUR_OF_DAY, 23);
        calEnd.set(Calendar.MINUTE, 59);
        calEnd.set(Calendar.SECOND, 59);
        calEnd.set(Calendar.MILLISECOND, 999);

    try (CallableStatement cstmt = con.prepareCall(sql)) {
        cstmt.setString(1, username);
        cstmt.setTimestamp(2, new Timestamp(calStart.getTimeInMillis()));
        cstmt.setTimestamp(3, new Timestamp(calEnd.getTimeInMillis()));
        ResultSet rs = cstmt.executeQuery();

        while (rs.next()) {
            transactions.add(new Transaction(
                rs.getInt("transaction_id"),
                rs.getString("buyer_username"),
                rs.getString("seller_username"),
                rs.getInt("product_id"),
                rs.getTimestamp("transaction_date"),
                rs.getString("product_description"),
                rs.getString("product_type"),
                rs.getBigDecimal("product_price")
            ));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    } finally {
        try {
            if (con != null) con.close();
        } catch (SQLException e) {
            System.err.format("SQL State: %s\n%s", e.getSQLState(), e.getMessage());
        }
    }
    return transactions;
}
}
 

