
package gui;

import javax.swing.*;
import java.awt.*;

import user.User;
import user.UserDao;

public class RegisterFrame extends JFrame {

    public RegisterFrame() {

        setTitle("Train Reservation System - Registration");
        setSize(650, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 244, 249));

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(new Color(20, 40, 75));
        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 10, 25, 10)
        );

        JLabel heading = new JLabel("CREATE ACCOUNT");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Register to access the Train Reservation System"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(200, 215, 235));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(heading);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(subtitle);

        // Form card
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(240, 244, 249));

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
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Input fields
        JTextField nameField = new JTextField(20);
        JTextField usernameField = new JTextField(20);
        JTextField phoneField = new JTextField(20);
        JTextField cnicField = new JTextField(20);
        JPasswordField passwordField = new JPasswordField(20);

        styleTextField(nameField);
        styleTextField(usernameField);
        styleTextField(phoneField);
        styleTextField(cnicField);
        styleTextField(passwordField);

        // Add form rows
        addFormRow(card, gbc, 0, "user_id:", nameField);
        addFormRow(card, gbc, 1, "Username:", usernameField);
        addFormRow(card, gbc, 2, "Phone Number:", phoneField);
        addFormRow(card, gbc, 3, "CNIC:", cnicField);
        addFormRow(card, gbc, 4, "Password:", passwordField);

        // Buttons
        JButton registerButton = createButton(
                "Register", new Color(35, 145, 110)
        );

        JButton backButton = createButton(
                "Back", new Color(100, 110, 125)
        );

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 15, 10));
        buttonPanel.setBackground(Color.WHITE);

        buttonPanel.add(registerButton);
        buttonPanel.add(backButton);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(22, 10, 5, 10);

        card.add(buttonPanel, gbc);

        centerPanel.add(card);

        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(20, 40, 75));
        footerPanel.setBorder(
                BorderFactory.createEmptyBorder(12, 10, 12, 10)
        );

        JLabel footerLabel = new JLabel(
                "Train Reservation System | User Registration"
        );

        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(Color.WHITE);

        footerPanel.add(footerLabel);

        // Add panels
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Register button
        registerButton.addActionListener(e -> {

            String name = nameField.getText().trim();
            String username = usernameField.getText().trim();
            String phone = phoneField.getText().trim();
            String cnic = cnicField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (name.isEmpty() || username.isEmpty()
                    || phone.isEmpty() || cnic.isEmpty()
                    || password.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please fill all fields.");

                return;
            }

            if (!phone.matches("[0-9]{11}")) {

                JOptionPane.showMessageDialog(this,
                        "Phone number must contain exactly 11 digits.");

                return;
            }

            if (!cnic.matches("[0-9]{13}")) {

                JOptionPane.showMessageDialog(this,
                        "CNIC must contain exactly 13 digits.");

                return;
            }

            if (password.length() < 6) {

                JOptionPane.showMessageDialog(this,
                        "Password must contain at least 6 characters.");

                return;
            }

            User user = new User(
                    name,
                    username,
                    password,
                    phone,
                    cnic
            );

            UserDao dao = new UserDao();

            String result = dao.registerUser(user);

            if ("User registered successfully!".equals(result)) {

                JOptionPane.showMessageDialog(this, result);

                new LoginFrame();
                dispose();

            } else {

                JOptionPane.showMessageDialog(this, result);
            }
        });

        // Back button
        backButton.addActionListener(e -> {

            new MainFrame();
            dispose();
        });

        setVisible(true);
    }

    // Add form row
    private void addFormRow(JPanel panel, GridBagConstraints gbc,
            int row, String labelText, JTextField field) {

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(new Color(35, 50, 75));

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.weightx = 0;

        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;

        panel.add(field, gbc);
    }

    // Text field design
    private void styleTextField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(230, 38));

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(200, 210, 225)
                        ),
                        BorderFactory.createEmptyBorder(5, 8, 5, 8)
                )
        );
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
        button.setPreferredSize(new Dimension(150, 42));

        return button;
    }
}
