
package gui;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;

import train.TrainManagement;
import Schedule.ScheduleManagement;

public class ManageTrainsFrame extends JFrame {

    private TrainManagement trainManagement;
    private ScheduleManagement scheduleManagement;

    public ManageTrainsFrame() {

        trainManagement = new TrainManagement();
        scheduleManagement = new ScheduleManagement();

        setTitle("Train Reservation System - Manage Trains");
        setSize(650, 480);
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
                BorderFactory.createEmptyBorder(22, 10, 22, 10)
        );

        JLabel heading = new JLabel("MANAGE TRAINS");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Delete trains or update their schedules"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(200, 215, 235));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(heading);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(subtitle);

        // Center panel
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(240, 244, 249));

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 235)
                        ),
                        BorderFactory.createEmptyBorder(25, 30, 25, 30)
                )
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 10, 12, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Train ID
        JLabel idLabel = new JLabel("Enter Train ID:");
        idLabel.setFont(new Font("Arial", Font.BOLD, 14));
        idLabel.setForeground(new Color(35, 50, 75));

        JTextField trainId = new JTextField(18);
        styleTextField(trainId);

        gbc.gridx = 0;
        gbc.gridy = 0;
        card.add(idLabel, gbc);

        gbc.gridx = 1;
        card.add(trainId, gbc);

        // Delete button
        JButton deleteButton = createButton(
                "Delete Train", new Color(190, 65, 65)
        );

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        card.add(deleteButton, gbc);

        // Separator
        JSeparator separator = new JSeparator();

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 5, 15, 5);
        card.add(separator, gbc);

        // Schedule heading
        JLabel scheduleHeading = new JLabel("Schedule Management");
        scheduleHeading.setFont(new Font("Arial", Font.BOLD, 17));
        scheduleHeading.setForeground(new Color(20, 40, 75));
        scheduleHeading.setHorizontalAlignment(JLabel.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.insets = new Insets(10, 10, 10, 10);
        card.add(scheduleHeading, gbc);

        // Change schedule button
        JButton scheduleButton = createButton(
                "Change Schedule", new Color(35, 100, 180)
        );

        gbc.gridx = 0;
        gbc.gridy = 4;
        card.add(scheduleButton, gbc);

        centerPanel.add(card);

        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(20, 40, 75));
        footerPanel.setBorder(
                BorderFactory.createEmptyBorder(12, 10, 12, 10)
        );

        JLabel footerLabel = new JLabel(
                "Train Reservation System | Administration"
        );

        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(Color.WHITE);

        footerPanel.add(footerLabel);

        // Add panels
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Delete Train
        deleteButton.addActionListener(e -> {

            String idText = trainId.getText().trim();

            if (idText.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please enter Train ID.");

                return;
            }

            try {

                int id = Integer.parseInt(idText);

                if (id <= 0) {

                    JOptionPane.showMessageDialog(this,
                            "Train ID must be positive.");

                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this train?",
                        "Confirm Deletion",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );

                if (confirm == JOptionPane.YES_OPTION) {

                    String result = trainManagement.deleteTrain(id);

                    JOptionPane.showMessageDialog(this, result);

                    if ("Train deleted successfully!".equals(result)) {
                        trainId.setText("");
                    }
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Train ID must contain numbers only.");
            }
        });

        // Change Schedule
        scheduleButton.addActionListener(e -> showScheduleForm());

        setVisible(true);
    }

    // Schedule update form
    private void showScheduleForm() {

        JTextField scheduleId = new JTextField(15);
        JTextField date = new JTextField(15);
        JTextField departureTime = new JTextField(15);
        JTextField arrivalTime = new JTextField(15);
        JTextField trainId = new JTextField(15);
        JTextField routeId = new JTextField(15);

        styleTextField(scheduleId);
        styleTextField(date);
        styleTextField(departureTime);
        styleTextField(arrivalTime);
        styleTextField(trainId);
        styleTextField(routeId);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addScheduleRow(panel, gbc, 0, "Schedule ID:", scheduleId);
        addScheduleRow(panel, gbc, 1, "Travel Date:", date);
        addScheduleRow(panel, gbc, 2, "Departure Time:", departureTime);
        addScheduleRow(panel, gbc, 3, "Arrival Time:", arrivalTime);
        addScheduleRow(panel, gbc, 4, "Train ID:", trainId);
        addScheduleRow(panel, gbc, 5, "Route ID:", routeId);

        int choice = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Change Schedule",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (choice != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            int id = Integer.parseInt(scheduleId.getText().trim());

            LocalDate travelDate = LocalDate.parse(
                    date.getText().trim()
            );

            LocalTime departure = LocalTime.parse(
                    departureTime.getText().trim()
            );

            LocalTime arrival = LocalTime.parse(
                    arrivalTime.getText().trim()
            );

            int newTrainId = Integer.parseInt(
                    trainId.getText().trim()
            );

            int newRouteId = Integer.parseInt(
                    routeId.getText().trim()
            );

            if (id <= 0 || newTrainId <= 0 || newRouteId <= 0) {

                JOptionPane.showMessageDialog(this,
                        "IDs must be positive numbers.");

                return;
            }

            String result = scheduleManagement.updateScheduleForGUI(
                    id,
                    travelDate,
                    departure,
                    arrival,
                    newTrainId,
                    newRouteId
            );

            JOptionPane.showMessageDialog(this, result);

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "IDs must contain numbers only.");

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Invalid date or time format.\n"
                    + "Date: yyyy-MM-dd\n"
                    + "Time: HH:mm");
        }
    }

    // Add schedule form row
    private void addScheduleRow(JPanel panel, GridBagConstraints gbc,
            int row, String labelText, JTextField field) {

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 13));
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
        field.setPreferredSize(new Dimension(190, 36));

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
        button.setPreferredSize(new Dimension(190, 42));

        return button;
    }
}
