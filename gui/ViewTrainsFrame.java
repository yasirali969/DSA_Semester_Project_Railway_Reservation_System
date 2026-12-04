
package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

import train.*;

public class ViewTrainsFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private TrainManagement trainManagement;
    private JLabel countLabel;

    public ViewTrainsFrame() {

        setTitle("Train Reservation System - Available Trains");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        trainManagement = new TrainManagement();

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 244, 249));

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(new Color(20, 40, 75));
        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 15, 20, 15)
        );

        JLabel heading = new JLabel("AVAILABLE TRAINS");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Explore all registered trains");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(200, 215, 235));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(heading);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(subtitle);

        // Table columns
        String[] columns = {
            "Train ID", "Train Name", "Train Type"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        // Table design
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(35);
        table.setBackground(Color.WHITE);
        table.setForeground(new Color(35, 50, 75));
        table.setGridColor(new Color(225, 230, 238));
        table.setSelectionBackground(new Color(210, 225, 245));
        table.setSelectionForeground(Color.BLACK);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));

        // Table header design
        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        table.getTableHeader().setBackground(
                new Color(35, 100, 180)
        );

        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(
                new Dimension(0, 40)
        );

        table.getTableHeader().setReorderingAllowed(false);

        // Center table data
        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(JLabel.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i)
                    .setCellRenderer(centerRenderer);
        }

        // Column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(120);
        table.getColumnModel().getColumn(1).setPreferredWidth(250);
        table.getColumnModel().getColumn(2).setPreferredWidth(180);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 15, 25)
        );

        scrollPane.getViewport().setBackground(Color.WHITE);

        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(240, 244, 249));
        bottomPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 25, 20, 25)
        );

        countLabel = new JLabel("Total Trains: 0");
        countLabel.setFont(new Font("Arial", Font.BOLD, 14));
        countLabel.setForeground(new Color(20, 40, 75));

        JButton refreshButton = new JButton("Refresh");
        styleButton(refreshButton);

        bottomPanel.add(countLabel, BorderLayout.WEST);
        bottomPanel.add(refreshButton, BorderLayout.EAST);

        // Add components
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Refresh button
        refreshButton.addActionListener(e -> loadTrains());

        loadTrains();

        setVisible(true);
    }

    // Load trains from database
    private void loadTrains() {

        model.setRowCount(0);

        List<Object[]> trains = trainManagement.getAllTrains();

        for (Object[] train : trains) {
            model.addRow(train);
        }

        countLabel.setText("Total Trains: " + trains.size());

        if (trains.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "No trains found in database.",
                    "Train Information",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Button design
    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(35, 100, 180));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(120, 38));
    }
}
