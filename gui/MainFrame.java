
package gui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {

        setTitle("Train Reservation System");
        setSize(700, 500);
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

        JLabel heading = new JLabel("TRAIN RESERVATION SYSTEM");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Your Journey, Our Responsibility");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(200, 215, 235));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(heading);
        headerPanel.add(Box.createVerticalStrut(10));
        headerPanel.add(subtitle);

        // Center panel
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(240, 244, 249));

        // Welcome card
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 235)
                        ),
                        BorderFactory.createEmptyBorder(30, 55, 30, 55)
                )
        );

        JLabel welcomeLabel = new JLabel("Welcome!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 25));
        welcomeLabel.setForeground(new Color(20, 40, 75));
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel messageLabel = new JLabel("Choose an option to continue");
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        messageLabel.setForeground(Color.GRAY);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Buttons
        JButton loginButton = createButton(
                "Login", new Color(35, 100, 180)
        );

        JButton registerButton = createButton(
                "Create Account", new Color(35, 145, 110)
        );

        JButton exitButton = createButton(
                "Exit Application", new Color(190, 65, 65)
        );

        card.add(welcomeLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(messageLabel);
        card.add(Box.createVerticalStrut(30));
        card.add(loginButton);
        card.add(Box.createVerticalStrut(15));
        card.add(registerButton);
        card.add(Box.createVerticalStrut(15));
        card.add(exitButton);

        centerPanel.add(card);

        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(20, 40, 75));
        footerPanel.setBorder(
                BorderFactory.createEmptyBorder(12, 10, 12, 10)
        );

        JLabel footerLabel = new JLabel(
                "Train Reservation System | Secure and Easy Booking"
        );

        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(Color.WHITE);

        footerPanel.add(footerLabel);

        // Add panels
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Login button
        loginButton.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        // Register button
        registerButton.addActionListener(e -> {
            new RegisterFrame();
            dispose();
        });

        // Exit button
        exitButton.addActionListener(e -> {
            System.exit(0);
        });

        setVisible(true);
    }

    // Button design method
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(240, 45));
        button.setPreferredSize(new Dimension(240, 45));

        return button;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MainFrame();
        });
    }
}
