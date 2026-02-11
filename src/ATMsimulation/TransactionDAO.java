package ATMsimulation;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TransactionDAO {

    public static void saveTransaction(String accNo, String type, double amount) {

        try (Connection con = DBConnection.getConnection()) {

            String sql =
                    "INSERT INTO transactions(account_number, type, amount) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, accNo);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
