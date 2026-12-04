
package gui;

import javax.swing.*;
import java.awt.*;

import train.TrainManagement;

public class AddTrainFrame extends JFrame {

    private TrainManagement trainManagement;

    public AddTrainFrame() {

        trainManagement = new TrainManagement();

        setTitle("Train Reservation System - Add Train");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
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
                BorderFactory.createEmptyBorder(22, 10, 22, 10)
        );

        JLabel heading = new JLabel("ADD NEW TRAIN");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Enter train information");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(200, 215, 235));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(heading);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(subtitle);

        // Form panel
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
        gbc.insets = new Insets(12, 10, 12, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Input fields
        JTextField trainId = new JTextField(18);
        JTextField trainName = new JTextField(18);
        JTextField trainType = new JTextField(18);

        styleTextField(trainId);
        styleTextField(trainName);
        styleTextField(trainType);

        // Labels
        addFormRow(card, gbc, 0, "Train ID:", trainId);
        addFormRow(card, gbc, 1, "Train Name:", trainName);
        addFormRow(card, gbc, 2, "Train Type:", trainType);

        // Buttons
        JButton addButton = createButton(
                "Add Train", new Color(35, 145, 110)
        );

        JButton clearButton = createButton(
                "Clear", new Color(100, 110, 125)
        );

        gbc.gridx = 0;
        gbc.gridy = 3;
        card.add(addButton, gbc);

        gbc.gridx = 1;
        card.add(clearButton, gbc);

        formPanel.add(card);

        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(20, 40, 75));
        footerPanel.setBorder(
                BorderFactory.createEmptyBorder(12, 10, 12, 10)
        );

        JLabel footerLabel = new JLabel(
                "Train Reservation System | Train Management"
        );

        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(Color.WHITE);

        footerPanel.add(footerLabel);

        // Add panels
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Add Train button
        addButton.addActionListener(e -> {

            String idText = trainId.getText().trim();
            String name = trainName.getText().trim();
            String type = trainType.getText().trim();

            if (idText.isEmpty() || name.isEmpty()
                    || type.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please fill all fields.");

                return;
            }

            try {

                int id = Integer.parseInt(idText);

                if (id <= 0) {

                    JOptionPane.showMessageDialog(this,
                            "Train ID must be a positive number.");

                    return;
                }

                String result = trainManagement.addTrain(
                        id, name, type
                );

                JOptionPane.showMessageDialog(this, result);

                if ("Train added successfully!".equals(result)) {

                    trainId.setText("");
                    trainName.setText("");
                    trainType.setText("");
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Train ID must contain numbers only.");
            }
        });

        // Clear button
        clearButton.addActionListener(e -> {

            trainId.setText("");
            trainName.setText("");
            trainType.setText("");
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
        gbc.weightx = 0;

        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;

        panel.add(field, gbc);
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

    // Button design
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(140, 40));

        return button;
    }
}
