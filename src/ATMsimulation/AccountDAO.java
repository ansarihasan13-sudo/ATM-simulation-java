package ATMsimulation;

import java.sql.*;

public class AccountDAO {

    // LOGIN
    public static Account login(String accNo, String pin) {
        try (Connection con = DBConnection.getConnection()) {

            String sql =
                    "SELECT * FROM accounts WHERE account_number=? AND pin=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, accNo);
            ps.setString(2, pin);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Account(
                        rs.getString("account_number"),
                        rs.getString("name"),
                        rs.getString("pin"),
                        rs.getDouble("balance")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // BALANCE
    public static double getBalance(String accNo) {
        try (Connection con = DBConnection.getConnection()) {
            String sql =
                    "SELECT balance FROM accounts WHERE account_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, accNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("balance");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // DEPOSIT
    public static void deposit(String accNo, double amount) {
        if (amount <= 0) return;

        try (Connection con = DBConnection.getConnection()) {
            String sql =
                    "UPDATE accounts SET balance = balance + ? WHERE account_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setString(2, accNo);
            ps.executeUpdate();

            TransactionDAO.saveTransaction(accNo, "DEPOSIT", amount);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // WITHDRAW
    public static boolean withdraw(String accNo, double amount) {

        double bal = getBalance(accNo);
        if (bal < amount) return false;

        try (Connection con = DBConnection.getConnection()) {
            String sql =
                    "UPDATE accounts SET balance = balance - ? WHERE account_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setString(2, accNo);
            ps.executeUpdate();

            TransactionDAO.saveTransaction(accNo, "WITHDRAW", amount);
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
