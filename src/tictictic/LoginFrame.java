package tictictic;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    private PlayerService playerService;

    public LoginFrame() {
        playerService = new PlayerService();
 
        setTitle("Tic-Tac-Toe : Login");
        setSize(360, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
 
        JPanel panel = new JPanel(new GridLayout(4, 1, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
 
        JLabel lblTitle = new JLabel("Tic-Tac-Toe Login", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(lblTitle);
 
        JPanel rowUser = new JPanel(new BorderLayout(8, 0));
        rowUser.add(new JLabel("Username:"), BorderLayout.WEST);
        txtUsername = new JTextField();
        rowUser.add(txtUsername, BorderLayout.CENTER);
        panel.add(rowUser);
 
        JPanel rowPass = new JPanel(new BorderLayout(8, 0));
        rowPass.add(new JLabel("Password:"), BorderLayout.WEST);
        txtPassword = new JPasswordField();
        rowPass.add(txtPassword, BorderLayout.CENTER);
        panel.add(rowPass);
 
        btnLogin = new JButton("Login");
        panel.add(btnLogin);
 
        add(panel);
 
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });

    }   
    private void handleLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
 
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Username and password must not be empty!",
                    "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
 
        Player player = playerService.login(username, password);
 
        if (player != null) {
            JOptionPane.showMessageDialog(this, "Login successful! Welcome, " + player.getUsername());
            MainMenuFrame menuFrame = new MainMenuFrame(player);
            menuFrame.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid username or password!",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
        }
    }
}

