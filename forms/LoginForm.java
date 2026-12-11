package forms;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import database.DBConnection;

public class LoginForm extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public LoginForm() {

        setTitle("Clinic Management System - Login");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 248, 255));

        JLabel lblTitle = new JLabel("CLINIC MANAGEMENT SYSTEM");
        lblTitle.setBounds(55, 30, 350, 30);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(lblTitle);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(60, 100, 100, 25);
        panel.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(160, 100, 220, 30);
        panel.add(txtUsername);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(60, 150, 100, 25);
        panel.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(160, 150, 220, 30);
        panel.add(txtPassword);

        JButton btnLogin = new JButton("LOGIN");
        btnLogin.setBounds(160, 210, 220, 35);
        panel.add(btnLogin);

        btnLogin.addActionListener(e -> login());

        add(panel);
    }

    private void login() {

        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please enter your username and password."
            );
            return;
        }

        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(this, "Login successful!");

                dispose();

                // Dashboard will be added next.

            } else {

                JOptionPane.showMessageDialog(
                    this, "Invalid username or password."
                );
            }

            rs.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this, "Login error: " + ex.getMessage()
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }
}