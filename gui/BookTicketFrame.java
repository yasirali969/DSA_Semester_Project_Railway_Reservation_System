
package gui;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

import user.User;
import Ticket.TicketManagement;
import Seat.Seat;
import Seat.SeatManagement;
import Schedule.Schedule;
import Schedule.ScheduleManagement;

public class BookTicketFrame extends JFrame {

    private User loggedInUser;

    private TicketManagement ticketManagement;
    private SeatManagement seatManagement;
    private ScheduleManagement scheduleManagement;

    private List<Schedule> schedules;
    private List<Seat> availableSeats;

    private JComboBox<String> scheduleDropdown;
    private JComboBox<String> seatDropdown;

    private int loadedScheduleId = -1;

    public BookTicketFrame(User user) {

        loggedInUser = user;

        ticketManagement = new TicketManagement();
        ticketManagement.loadTickets();

        seatManagement = new SeatManagement();
        scheduleManagement = new ScheduleManagement();

        schedules = scheduleManagement.getAllSchedulesForGUI();

        if (schedules == null) {
            schedules = new ArrayList<>();
        }

        availableSeats = new ArrayList<>();

        setTitle("Train Reservation System - Book Ticket");
        setSize(700, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 244, 249));

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(new Color(20, 40, 75));
        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 10, 25, 10)
        );

        JLabel heading = new JLabel("BOOK YOUR TICKET");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Select your travel schedule and available seat"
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
                        BorderFactory.createEmptyBorder(30, 35, 30, 35)
                )
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 10, 12, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Schedule dropdown
        JLabel scheduleLabel = createLabel("Select Schedule:");

        scheduleDropdown = new JComboBox<>();

        for (Schedule schedule : schedules) {

            String scheduleInfo =
                    "Schedule ID: " + schedule.getScheduleId()
                    + " | Train ID: " + schedule.getTrainId()
                    + " | Date: " + schedule.getTravelDate()
                    + " | Departure: " + schedule.getDepartureTime();

            scheduleDropdown.addItem(scheduleInfo);
        }

        styleComboBox(scheduleDropdown);

        // Seat dropdown
        JLabel seatLabel = createLabel("Available Seats:");

        seatDropdown = new JComboBox<>();
        seatDropdown.setEnabled(false);
        styleComboBox(seatDropdown);

        // Ticket price
        JLabel priceLabel = createLabel("Ticket Price:");

        JTextField ticketPrice = new JTextField();
        styleTextField(ticketPrice);

        // Buttons
        JButton loadButton = createButton(
                "Load Seats", new Color(35, 100, 180)
        );

        JButton bookButton = createButton(
                "Book Ticket", new Color(35, 145, 110)
        );

        JButton clearButton = createButton(
                "Clear", new Color(100, 110, 125)
        );

        // Add form components
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        card.add(scheduleLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        card.add(scheduleDropdown, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        card.add(seatLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        card.add(seatDropdown, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        card.add(priceLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        card.add(ticketPrice, gbc);

        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 12, 10));
        buttonPanel.setBackground(Color.WHITE);

        buttonPanel.add(loadButton);
        buttonPanel.add(bookButton);
        buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.weightx = 1;
        gbc.insets = new Insets(25, 10, 10, 10);

        card.add(buttonPanel, gbc);

        centerPanel.add(card);

        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(20, 40, 75));
        footerPanel.setBorder(
                BorderFactory.createEmptyBorder(12, 10, 12, 10)
        );

        JLabel footerLabel = new JLabel(
                "Train Reservation System | Passenger Booking"
        );

        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(Color.WHITE);

        footerPanel.add(footerLabel);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Reset seats when schedule changes
        scheduleDropdown.addActionListener(e -> resetSeats());

        // Load available seats
        loadButton.addActionListener(e -> {

            int selectedIndex = scheduleDropdown.getSelectedIndex();

            if (selectedIndex == -1) {

                JOptionPane.showMessageDialog(this,
                        "No schedule available.");

                return;
            }

            Schedule selectedSchedule = schedules.get(selectedIndex);

            int scheduleId = selectedSchedule.getScheduleId();
            int trainId = selectedSchedule.getTrainId();

            resetSeats();

            System.out.println("Selected Schedule ID: " + scheduleId);
            System.out.println("Selected Train ID: " + trainId);

            availableSeats = seatManagement.getAvailableSeats(scheduleId);

            System.out.println("Seats returned from database: "
                    + availableSeats.size());

            if (availableSeats == null || availableSeats.isEmpty()) {

                availableSeats = new ArrayList<>();

                JOptionPane.showMessageDialog(this,
                        "No available seats found for this schedule.");

                return;
            }

            for (Seat seat : availableSeats) {

                System.out.println("Seat ID: " + seat.getSeatId()
                        + " | Seat No: " + seat.getSeatNo()
                        + " | Class: " + seat.getSeatClass()
                        + " | Train ID: " + seat.getTrainId());

                String seatInfo =
                        "Seat No: " + seat.getSeatNo()
                        + " | Seat ID: " + seat.getSeatId()
                        + " | Class: " + seat.getSeatClass();

                seatDropdown.addItem(seatInfo);
            }

            loadedScheduleId = scheduleId;
            seatDropdown.setEnabled(true);

            System.out.println("Seats added to dropdown: "
                    + seatDropdown.getItemCount());

            JOptionPane.showMessageDialog(this,
                    "Available seats loaded successfully!");
        });

        // Book ticket
        bookButton.addActionListener(e -> {

            int scheduleIndex = scheduleDropdown.getSelectedIndex();
            int seatIndex = seatDropdown.getSelectedIndex();

            String priceText = ticketPrice.getText().trim();

            if (scheduleIndex == -1) {

                JOptionPane.showMessageDialog(this,
                        "Please select a schedule.");

                return;
            }

            int selectedScheduleId =
                    schedules.get(scheduleIndex).getScheduleId();

            if (loadedScheduleId != selectedScheduleId) {

                JOptionPane.showMessageDialog(this,
                        "Please load seats for the selected schedule first.");

                return;
            }

            if (seatIndex == -1 || priceText.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Select a seat and enter ticket price.");

                return;
            }

            try {

                Schedule selectedSchedule =
                        schedules.get(scheduleIndex);

                Seat selectedSeat =
                        availableSeats.get(seatIndex);

                int scheduleId = selectedSchedule.getScheduleId();
                int seatId = selectedSeat.getSeatId();

                double price = Double.parseDouble(priceText);

                if (!Double.isFinite(price) || price <= 0) {

                    JOptionPane.showMessageDialog(this,
                            "Enter a valid ticket price.");

                    return;
                }

                String result = ticketManagement.bookTicket(
                        loggedInUser,
                        scheduleId,
                        seatId,
                        price
                );

                JOptionPane.showMessageDialog(this, result);

                if (result.startsWith("Ticket booked successfully!")) {

                    ticketPrice.setText("");
                    resetSeats();
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Enter a valid ticket price.");

            } catch (IndexOutOfBoundsException ex) {

                JOptionPane.showMessageDialog(this,
                        "Seat selection is invalid. Please load seats again.");

                resetSeats();
            }
        });

        // Clear fields
        clearButton.addActionListener(e -> {

            scheduleDropdown.setSelectedIndex(-1);
            ticketPrice.setText("");
            resetSeats();
        });

        setVisible(true);
    }

    // Reset available seats
    private void resetSeats() {

        seatDropdown.removeAllItems();
        seatDropdown.setEnabled(false);

        availableSeats = new ArrayList<>();
        loadedScheduleId = -1;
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
        field.setPreferredSize(new Dimension(250, 38));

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

        comboBox.setFont(new Font("Arial", Font.PLAIN, 13));
        comboBox.setPreferredSize(new Dimension(250, 38));
        comboBox.setBackground(Color.WHITE);
    }

    // Button design
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(140, 42));

        return button;
    }
}
