package com.timecapsule.gui;

import javax.swing.*;
import java.awt.*;

import com.timecapsule.service.AuthService;
import com.timecapsule.model.User;

public class LoginFrame extends JFrame {

    public LoginFrame(){

        setTitle("Login");
        setSize(500,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initUI();
    }

    private void initUI(){

        setLayout(new BorderLayout());

        JPanel container = new JPanel(new GridBagLayout());
        container.setBackground(Color.WHITE);

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(300,250));
        card.setLayout(new GridLayout(6,1,10,10));
        card.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        card.setBackground(new Color(245,245,245));

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        card.add(new JLabel("Username"));
        card.add(usernameField);
        card.add(new JLabel("Password"));
        card.add(passwordField);
        card.add(loginBtn);
        card.add(registerBtn);

        container.add(card);
        add(container, BorderLayout.CENTER);

        loginBtn.addActionListener(e -> {

            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if(username.isEmpty() || password.isEmpty()){
                JOptionPane.showMessageDialog(this,"Enter username and password");
                return;
            }

            User user = AuthService.login(username,password);

            if(user != null){
                new DashboardFrame().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Invalid login");
            }
        });

        registerBtn.addActionListener(e -> {

            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if(username.isEmpty() || password.isEmpty()){
                JOptionPane.showMessageDialog(this,"Username and Password cannot be empty");
                return;
            }

            if(password.length() < 4){
                JOptionPane.showMessageDialog(this,"Password must be at least 4 characters");
                return;
            }

            if(AuthService.register(username,password)){
                JOptionPane.showMessageDialog(this,"Registered!");
            } else {
                JOptionPane.showMessageDialog(this,"User already exists!");
            }
        });
    }
}