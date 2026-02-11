package ATMsimulation;

import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame {

    public LoginUI() {

        setTitle("ATM Login");
        setSize(350, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 10, 10));

        JLabel accLbl = new JLabel("Account Number:");
        JTextField accField = new JTextField();

        JLabel pinLbl = new JLabel("PIN:");
        JPasswordField pinField = new JPasswordField();

        JButton loginBtn = new JButton("Login");

        add(accLbl);
        add(accField);
        add(pinLbl);
        add(pinField);
        add(new JLabel());
        add(loginBtn);

        loginBtn.addActionListener(e -> {
            Account acc = AccountDAO.login(
                    accField.getText(),
                    new String(pinField.getPassword())
            );

            if (acc != null) {
                dispose();
                new DashboardUI(acc);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid Account or PIN");
            }
        });

        setVisible(true);
    }
}
