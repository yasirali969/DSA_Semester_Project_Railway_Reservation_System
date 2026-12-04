
package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

import user.User;
import Ticket.Ticket;
import Ticket.TicketManagement;

public class BookingHistoryFrame extends JFrame {

    private User loggedInUser;
    private TicketManagement ticketManagement;

    private DefaultTableModel model;
    private JTable table;

    private JLabel totalLabel;
    private JLabel activeLabel;
    private JLabel cancelledLabel;

    public BookingHistoryFrame(User user) {

        loggedInUser = user;

        ticketManagement = new TicketManagement();
        ticketManagement.loadTickets();

        setTitle("Train Reservation System - Booking History");
        setSize(850, 550);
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

        JLabel heading = new JLabel("MY BOOKING HISTORY");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "View all your train ticket bookings"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(200, 215, 235));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(heading);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(subtitle);

        // Statistics panel
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 15, 10));
        statsPanel.setBackground(new Color(240, 244, 249));
        statsPanel.setBorder(
                BorderFactory.createEmptyBorder(18, 20, 10, 20)
        );

        totalLabel = new JLabel("Total Bookings: 0", JLabel.CENTER);
        activeLabel = new JLabel("Active: 0", JLabel.CENTER);
        cancelledLabel = new JLabel("Cancelled: 0", JLabel.CENTER);

        statsPanel.add(createStatCard(totalLabel));
        statsPanel.add(createStatCard(activeLabel));
        statsPanel.add(createStatCard(cancelledLabel));

        // Table columns
        String[] columns = {
            "Ticket ID",
            "Schedule ID",
            "Seat ID",
            "Booking Date",
            "Price",
            "Status"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        // Table design
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(35);
        table.setBackground(Color.WHITE);
        table.setForeground(new Color(35, 50, 75));
        table.setSelectionBackground(new Color(210, 225, 245));
        table.setSelectionForeground(Color.BLACK);
        table.setGridColor(new Color(225, 230, 238));
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        table.getTableHeader().setBackground(
                new Color(35, 65, 105)
        );

        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(
                new Dimension(100, 38)
        );

        // Center table data
        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(JLabel.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 225, 235)
                )
        );

        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(new Color(240, 244, 249));
        tablePanel.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 15, 20)
        );

        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Refresh button
        JButton refreshButton = createButton(
                "Refresh History", new Color(35, 100, 180)
        );

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 244, 249));
        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(0, 20, 15, 20)
        );

        buttonPanel.add(refreshButton);

        tablePanel.add(buttonPanel, BorderLayout.SOUTH);

        // Center content
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(new Color(240, 244, 249));

        centerPanel.add(statsPanel, BorderLayout.NORTH);
        centerPanel.add(tablePanel, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(20, 40, 75));
        footerPanel.setBorder(
                BorderFactory.createEmptyBorder(12, 10, 12, 10)
        );

        JLabel footerLabel = new JLabel(
                "Train Reservation System | Passenger Records"
        );

        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(Color.WHITE);

        footerPanel.add(footerLabel);

        // Add panels
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Load booking history
        refreshBookingHistory();

        // Refresh button action
        refreshButton.addActionListener(e -> refreshBookingHistory());

        setVisible(true);
    }

    // Load and display user's booking history
    private void refreshBookingHistory() {

        model.setRowCount(0);

        ticketManagement.loadTickets();

        List<Ticket> tickets =
                ticketManagement.getTicketsByUser(loggedInUser);

        if (tickets == null) {
            tickets = new ArrayList<>();
        }

        int activeCount = 0;
        int cancelledCount = 0;

        for (Ticket ticket : tickets) {

            String status;

            if (ticket.getStatus()) {
                status = "Active";
                activeCount++;
            } else {
                status = "Cancelled";
                cancelledCount++;
            }

            Object[] row = {
                ticket.getTicketId(),
                ticket.getScheduleId(),
                ticket.getSeatId(),
                ticket.getBookingDate(),
                ticket.getTicketPrice(),
                status
            };

            model.addRow(row);
        }

        // Update statistics
        totalLabel.setText("Total Bookings: " + tickets.size());
        activeLabel.setText("Active: " + activeCount);
        cancelledLabel.setText("Cancelled: " + cancelledCount);

        if (tickets.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "You have no booking history.");
        }
    }

    // Statistics card
    private JPanel createStatCard(JLabel label) {

        JPanel card = new JPanel(new BorderLayout());

        card.setBackground(Color.WHITE);
        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 235)
                        ),
                        BorderFactory.createEmptyBorder(18, 10, 18, 10)
                )
        );

        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setForeground(new Color(35, 65, 105));

        card.add(label, BorderLayout.CENTER);

        return card;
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
        button.setPreferredSize(new Dimension(170, 38));

        return button;
    }
}
