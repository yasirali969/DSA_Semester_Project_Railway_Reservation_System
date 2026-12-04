
package gui;

import javax.swing.*;
import java.awt.*;

import admin.Admin;
import admin.AdminAuthentication;
import user.User;
import user.UserAuthentication;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("Train Reservation System - Login");
        setSize(550, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main background
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 244, 249));

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(new Color(20, 40, 75));
        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 10, 25, 10)
        );

        JLabel heading = new JLabel("SYSTEM LOGIN");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Train Reservation System");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(200, 215, 235));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(heading);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(subtitle);

        // Login form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(240, 244, 249));

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 235)
                        ),
                        BorderFactory.createEmptyBorder(25, 35, 25, 35)
                )
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 8, 10, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Role
        JLabel roleLabel = createLabel("Select Role:");

        String[] roles = {"Admin", "User"};
        JComboBox<String> roleBox = new JComboBox<>(roles);

        styleComboBox(roleBox);

        // Username / CNIC
        JLabel usernameLabel = createLabel("Username:");

        JTextField usernameField = new JTextField(18);
        styleTextField(usernameField);

        // Password
        JLabel passwordLabel = createLabel("Password:");

        JPasswordField passwordField = new JPasswordField(18);
        styleTextField(passwordField);

        // Buttons
        JButton loginButton = createButton(
                "Login", new Color(35, 100, 180)
        );

        JButton backButton = createButton(
                "Back", new Color(100, 110, 125)
        );

        // Add role
        gbc.gridx = 0;
        gbc.gridy = 0;
        card.add(roleLabel, gbc);

        gbc.gridx = 1;
        card.add(roleBox, gbc);

        // Add username
        gbc.gridx = 0;
        gbc.gridy = 1;
        card.add(usernameLabel, gbc);

        gbc.gridx = 1;
        card.add(usernameField, gbc);

        // Add password
        gbc.gridx = 0;
        gbc.gridy = 2;
        card.add(passwordLabel, gbc);

        gbc.gridx = 1;
        card.add(passwordField, gbc);

        // Add buttons
        gbc.gridx = 0;
        gbc.gridy = 3;
        card.add(loginButton, gbc);

        gbc.gridx = 1;
        card.add(backButton, gbc);

        formPanel.add(card);

        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(20, 40, 75));
        footerPanel.setBorder(
                BorderFactory.createEmptyBorder(12, 10, 12, 10)
        );

        JLabel footerLabel = new JLabel(
                "Secure Login | Train Reservation System"
        );

        footerLabel.setForeground(Color.WHITE);
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        footerPanel.add(footerLabel);

        // Add panels
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Role selection
        roleBox.addActionListener(e -> {

            if (roleBox.getSelectedItem().equals("Admin")) {
                usernameLabel.setText("Username:");
            } else {
                usernameLabel.setText("CNIC:");
            }

            usernameField.setText("");
            passwordField.setText("");
        });

        // Login button
        loginButton.addActionListener(e -> {

            String role = roleBox.getSelectedItem().toString();
            String loginInput = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (loginInput.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please enter all fields.");

                return;
            }

            if (role.equals("Admin")) {

                AdminAuthentication authentication =
                        new AdminAuthentication();

                Admin admin = authentication.login(
                        loginInput, password
                );

                if (admin != null) {

                    JOptionPane.showMessageDialog(this,
                            "Admin login successful!");

                    new AdminDashboard();
                    dispose();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Invalid username or password.");
                }

            } else {

                UserAuthentication authentication =
                        new UserAuthentication();

                User user = authentication.login(
                        loginInput, password
                );

                if (user != null) {

                    JOptionPane.showMessageDialog(this,
                            "User login successful!");

                    new UserDashboard(user);
                    dispose();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Invalid CNIC or password.");
                }
            }
        });

        // Back button
        backButton.addActionListener(e -> {

            new MainFrame();
            dispose();
        });

        setVisible(true);
    }

    // Label design
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(new Color(35, 50, 75));

        return label;
    }

    // Text field design
    private void styleTextField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(200, 38));
        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(200, 210, 225)
                        ),
                        BorderFactory.createEmptyBorder(5, 8, 5, 8)
                )
        );
    }

    // Combo box design
    private void styleComboBox(JComboBox<String> comboBox) {

        comboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        comboBox.setPreferredSize(new Dimension(200, 38));
    }

    // Button design
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(130, 40));

        return button;
    }
}
