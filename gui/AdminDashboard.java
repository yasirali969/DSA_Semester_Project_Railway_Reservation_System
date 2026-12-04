
package gui;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {

        setTitle("Train Reservation System - Admin Dashboard");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 244, 249));

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(20, 40, 75));
        sidebar.setPreferredSize(new Dimension(220, 550));
        sidebar.setBorder(
                BorderFactory.createEmptyBorder(30, 15, 20, 15)
        );
 
        JLabel systemTitle = new JLabel("TRAIN SYSTEM");
        systemTitle.setFont(new Font("Arial", Font.BOLD, 20));
        systemTitle.setForeground(Color.WHITE);
        systemTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel adminLabel = new JLabel("ADMIN PANEL");
        adminLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        adminLabel.setForeground(new Color(190, 205, 225));
        adminLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(systemTitle);
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(adminLabel);
        sidebar.add(Box.createVerticalStrut(50));

        // Sidebar buttons
        JButton addTrain = createButton("Add Train");
        JButton viewTrains = createButton("View All Trains");
        JButton manageTrains = createButton("Manage Trains");

        sidebar.add(addTrain);
        sidebar.add(Box.createVerticalStrut(15));
        sidebar.add(viewTrains);
        sidebar.add(Box.createVerticalStrut(15));
        sidebar.add(manageTrains);

        sidebar.add(Box.createVerticalGlue());

        JButton logout = createButton("Logout");
        sidebar.add(logout);

        // Content panel
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(new Color(240, 244, 249));
        contentPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Welcome section
        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        welcomePanel.setBackground(new Color(240, 244, 249));

        JLabel heading = new JLabel("Admin Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(new Color(20, 40, 75));

        JLabel subtitle = new JLabel(
                "Manage trains and monitor your reservation system."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        welcomePanel.add(heading);
        welcomePanel.add(Box.createVerticalStrut(10));
        welcomePanel.add(subtitle);

        // Dashboard cards
        JPanel cardsPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        cardsPanel.setBackground(new Color(240, 244, 249));
        cardsPanel.setBorder(
                BorderFactory.createEmptyBorder(35, 0, 20, 0)
        );

        cardsPanel.add(createCard(
                "ADD TRAIN",
                "Register a new train in the system.",
                new Color(35, 100, 180)
        ));

        cardsPanel.add(createCard(
                "VIEW TRAINS",
                "See all available train records.",
                new Color(35, 145, 110)
        ));

        cardsPanel.add(createCard(
                "MANAGE TRAINS",
                "Update or delete train records.",
                new Color(190, 125, 35)
        ));

        cardsPanel.add(createCard(
                "ADMIN ACCESS",
                "Control train management operations.",
                new Color(115, 85, 165)
        ));

        contentPanel.add(welcomePanel, BorderLayout.NORTH);
        contentPanel.add(cardsPanel, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel(
                "Train Reservation System | Administrator"
        );
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setForeground(Color.GRAY);
        footer.setHorizontalAlignment(JLabel.CENTER);

        contentPanel.add(footer, BorderLayout.SOUTH);

        // Add panels
        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);

        // Add Train
        addTrain.addActionListener(e -> {
            new AddTrainFrame();
        });

        // View Trains
        viewTrains.addActionListener(e -> {
            new ViewTrainsFrame();
        });

        // Manage Trains
        manageTrains.addActionListener(e -> {
            new ManageTrainsFrame();
        });

        // Logout
        logout.addActionListener(e -> {
            new MainFrame();
            dispose();
        });

        setVisible(true);
    }

    // Sidebar button design
    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(40, 65, 105));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(190, 45));
        button.setPreferredSize(new Dimension(190, 45));

        return button;
    }

    // Dashboard card design
    private JPanel createCard(String title, String description, Color color) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 235)
                        ),
                        BorderFactory.createEmptyBorder(20, 15, 20, 15)
                )
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 17));
        titleLabel.setForeground(color);

        JLabel descriptionLabel = new JLabel(
                "<html>" + description + "</html>"
        );
        descriptionLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        descriptionLabel.setForeground(Color.GRAY);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(descriptionLabel);

        return card;
    }
}
