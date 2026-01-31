import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountDAO {

    public double getBalance(int accountId) throws SQLException {

        String sql = "SELECT balance FROM accounts WHERE account_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, accountId);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("balance");
            } else {
                throw new SQLException("Account not found");
            }
        }
    }

    public void deposit(int accountId, double amount) throws SQLException {

        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";

        Connection conn = null;

        try {
            conn = DBConnection.getConnection();

            // 1. start transaction
            conn.setAutoCommit(false);

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setDouble(1, amount);
            stmt.setInt(2, accountId);

            int rows = stmt.executeUpdate();

            if (rows == 0) {
                throw new SQLException("Account not found!");
            }

            // 2. save changes
            conn.commit();

        } catch (SQLException e) {

            // 3. undo changes if error
            if (conn != null) {
                conn.rollback();
            }
            throw e;

        } 
        finally {

            // 4. clean up
            if (conn != null) {
                conn.close();
            }
        }
    
    }

    public void withdraw(int accountId, double amount) throws SQLException {

        String checkSql = "SELECT balance FROM accounts WHERE account_id = ?";
        String updateSql = "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";

        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            // 1. check balance
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setInt(1, accountId);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                throw new SQLException("Account not found");
            }

            double currentBalance = rs.getDouble("balance");

            if (currentBalance < amount) {
                throw new SQLException("Insufficient balance");
            }

            // 2. update balance
            PreparedStatement updateStmt = conn.prepareStatement(updateSql);
            updateStmt.setDouble(1, amount);
            updateStmt.setInt(2, accountId);
            updateStmt.executeUpdate();

            // 3. save
            conn.commit();

        } catch (SQLException e) {

            if (conn != null) {
                conn.rollback();
            }
            throw e;

        } finally {

            if (conn != null) {
                conn.close();
            }
        }
    }


}
