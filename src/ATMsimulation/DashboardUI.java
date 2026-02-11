package ATMsimulation;

import javax.swing.*;
import java.awt.*;

public class DashboardUI extends JFrame {

    private Account user;

    public DashboardUI(Account user) {
        this.user = user;

        setTitle("ATM Dashboard");
        setSize(400, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel welcome =
                new JLabel("Welcome " + user.getName(), JLabel.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 16));
        add(welcome, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JButton balBtn = new JButton("Check Balance");
        JButton depBtn = new JButton("Deposit");
        JButton witBtn = new JButton("Withdraw");
        JButton exitBtn = new JButton("Exit");

        panel.add(balBtn);
        panel.add(depBtn);
        panel.add(witBtn);
        panel.add(exitBtn);

        add(panel, BorderLayout.CENTER);

        // Balance
        balBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Current Balance: ₹" +
                                AccountDAO.getBalance(user.getAccountNumber()))
        );

        // Deposit
        depBtn.addActionListener(e -> {
            String amt = JOptionPane.showInputDialog(this,
                    "Enter Deposit Amount");
            if (amt != null) {
                double amount = Double.parseDouble(amt);
                AccountDAO.deposit(user.getAccountNumber(), amount);
                JOptionPane.showMessageDialog(this,
                        "Deposit Successful");
            }
        });

        // Withdraw
        witBtn.addActionListener(e -> {
            String amt = JOptionPane.showInputDialog(this,
                    "Enter Withdraw Amount");
            if (amt != null) {
                double amount = Double.parseDouble(amt);
                boolean success =
                        AccountDAO.withdraw(user.getAccountNumber(), amount);

                JOptionPane.showMessageDialog(this,
                        success ? "Withdraw Successful"
                                : "Insufficient Balance");
            }
        });

        // Exit
        exitBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Thank you for using ATM");
            System.exit(0);
        });

        setVisible(true);
    }
}
