
package Ticket;

import db.ConnectionDb;
import user.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TicketManagement {

    private TicketQueue ticketQueue;
    private Scanner sc;

    public TicketManagement() {
        ticketQueue = new TicketQueue(100);
        sc = new Scanner(System.in);
    }

    // Load tickets from MySQL into Queue
    public void loadTickets() {

        ticketQueue.clearQueue();

        String query = "SELECT * FROM ticket";

        Connection con = ConnectionDb.getConnection();

        if (con == null) {
            System.out.println("Database connection failed!");
            return;
        }

        try (PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int ticketId = rs.getInt("ticket_id");

                LocalDate bookingDate =
                        rs.getDate("booking_date").toLocalDate();

                boolean status = rs.getBoolean("status");
                double ticketPrice = rs.getDouble("ticket_price");

                int scheduleId = rs.getInt("schedule_id");
                int seatId = rs.getInt("seat_id");
                int userId = rs.getInt("user_id");

                Ticket ticket = new Ticket(
                        ticketId,
                        bookingDate,
                        status,
                        ticketPrice,
                        scheduleId,
                        seatId,
                        userId
                );

                ticketQueue.enqueue(ticket);
            }

            System.out.println("Tickets loaded successfully!");

        } catch (SQLException e) {
            System.out.println("Error loading tickets: " + e.getMessage());
        }
    }

    // Display all tickets - O(n)
    public void displayAllTickets() {

        if (ticketQueue.isEmpty()) {
            System.out.println("No tickets found!");
            return;
        }

        ticketQueue.displayQueue();
    }

    // GUI: Get all tickets
    public List<Ticket> getAllTickets() {

        List<Ticket> tickets = new ArrayList<>();

        for (int i = 0; i < ticketQueue.getSize(); i++) {

            Ticket ticket = ticketQueue.getTicketAt(i);
            tickets.add(ticket);
        }

        return tickets;
    }

    // GUI: Get tickets belonging to a user
    public List<Ticket> getTicketsByUser(User user) {

        List<Ticket> tickets = new ArrayList<>();

        for (int i = 0; i < ticketQueue.getSize(); i++) {

            Ticket ticket = ticketQueue.getTicketAt(i);

            if (ticket.getUserId() == user.getUserId()) {
                tickets.add(ticket);
            }
        }

        return tickets;
    }

    // Search ticket by ID - O(n)
    public Ticket searchTicketById(int ticketId) {

        for (int i = 0; i < ticketQueue.getSize(); i++) {

            Ticket ticket = ticketQueue.getTicketAt(i);

            if (ticket.getTicketId() == ticketId) {
                return ticket;
            }
        }

        return null;
    }

    // Console search ticket
    public void searchTicket() {

        System.out.print("Enter Ticket ID: ");
        int ticketId = sc.nextInt();

        Ticket ticket = searchTicketById(ticketId);

        if (ticket != null) {
            System.out.println("Ticket Found!");
            ticket.displayTicket();
        } else {
            System.out.println("Ticket not found!");
        }
    }

    // View tickets by User ID - O(n)
    public void viewTicketsByUser() {

        System.out.print("Enter User ID: ");
        int userId = sc.nextInt();

        boolean found = false;

        System.out.println("\n===== USER TICKETS =====");

        for (int i = 0; i < ticketQueue.getSize(); i++) {

            Ticket ticket = ticketQueue.getTicketAt(i);

            if (ticket.getUserId() == userId) {

                ticket.displayTicket();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No tickets found for this user!");
        }
    }

    // Console: View tickets of logged-in user
    public void viewTicketsByUser(User user) {

        boolean found = false;

        System.out.println("\n===== MY BOOKINGS =====");

        for (int i = 0; i < ticketQueue.getSize(); i++) {

            Ticket ticket = ticketQueue.getTicketAt(i);

            if (ticket.getUserId() == user.getUserId()) {

                ticket.displayTicket();
                found = true;
            }
        }

        if (!found) {
            System.out.println("You have no bookings!");
        }
    }

    // Console: Book a new ticket
    public void bookTicket() {

        System.out.print("Enter User ID: ");
        int userId = sc.nextInt();

        System.out.print("Enter Schedule ID: ");
        int scheduleId = sc.nextInt();

        System.out.print("Enter Seat ID: ");
        int seatId = sc.nextInt();

        System.out.print("Enter Ticket Price: ");
        double ticketPrice = sc.nextDouble();

        String message = bookTicketInDatabase(
                userId, scheduleId, seatId, ticketPrice
        );

        System.out.println(message);
    }

    // Console: Book ticket for logged-in user
    public void bookTicket(User user) {

        System.out.println("Booking ticket for: " + user.getUserName());

        System.out.print("Enter Schedule ID: ");
        int scheduleId = sc.nextInt();

        System.out.print("Enter Seat ID: ");
        int seatId = sc.nextInt();

        System.out.print("Enter Ticket Price: ");
        double ticketPrice = sc.nextDouble();

        String message = bookTicketInDatabase(
                user.getUserId(), scheduleId, seatId, ticketPrice
        );

        System.out.println(message);
    }

    // GUI: Book ticket for logged-in user
    public String bookTicket(User user, int scheduleId,
                             int seatId, double ticketPrice) {

        if (user == null) {
            return "User information is missing!";
        }

        return bookTicketInDatabase(
                user.getUserId(), scheduleId, seatId, ticketPrice
        );
    }

    // Common booking logic for Console and GUI
    private String bookTicketInDatabase(int userId, int scheduleId,
                                        int seatId, double ticketPrice) {

        if (ticketQueue.isFull()) {
            return "Ticket Queue is full!";
        }

        if (ticketPrice <= 0 || Double.isNaN(ticketPrice)
                || Double.isInfinite(ticketPrice)) {
            return "Invalid ticket price!";
        }

        String checkQuery =
                "SELECT s.seat_id " +
                "FROM seat s " +
                "JOIN schedule sch ON s.train_id = sch.train_id " +
                "WHERE sch.schedule_id = ? " +
                "AND s.seat_id = ? " +
                "AND NOT EXISTS (" +
                "SELECT 1 FROM ticket t " +
                "WHERE t.schedule_id = sch.schedule_id " +
                "AND t.seat_id = s.seat_id " +
                "AND t.status = TRUE)";

        String insertQuery =
                "INSERT INTO ticket " +
                "(booking_date, status, ticket_price, schedule_id, seat_id, user_id) " +
                "VALUES (?, TRUE, ?, ?, ?, ?)";

        Connection con = ConnectionDb.getConnection();

        if (con == null) {
            return "Database connection failed!";
        }

        try {

            // Step 1: Check seat availability
            try (PreparedStatement checkPs =
                         con.prepareStatement(checkQuery)) {

                checkPs.setInt(1, scheduleId);
                checkPs.setInt(2, seatId);

                try (ResultSet rs = checkPs.executeQuery()) {

                    if (!rs.next()) {
                        return "Seat is unavailable or does not belong to this train!";
                    }
                }
            }

            // Step 2: Insert ticket into MySQL
            try (PreparedStatement ps = con.prepareStatement(
                    insertQuery, Statement.RETURN_GENERATED_KEYS)) {

                LocalDate today = LocalDate.now();

                ps.setDate(1, java.sql.Date.valueOf(today));
                ps.setDouble(2, ticketPrice);
                ps.setInt(3, scheduleId);
                ps.setInt(4, seatId);
                ps.setInt(5, userId);

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    try (ResultSet keys = ps.getGeneratedKeys()) {

                        if (keys.next()) {

                            int ticketId = keys.getInt(1);

                            Ticket newTicket = new Ticket(
                                    ticketId,
                                    today,
                                    true,
                                    ticketPrice,
                                    scheduleId,
                                    seatId,
                                    userId
                            );

                            ticketQueue.enqueue(newTicket);

                            return "Ticket booked successfully! Ticket ID: "
                                    + ticketId;
                        }
                    }

                    return "Ticket booked successfully! Please reload tickets.";
                }
            }

        } catch (SQLException e) {
            return "Error booking ticket: " + e.getMessage();
        }

        return "Ticket booking failed!";
    }

    // Console: Cancel any ticket (Admin)
    public void cancelTicket() {

        System.out.print("Enter Ticket ID to cancel: ");
        int ticketId = sc.nextInt();

        String message = cancelTicketFromDatabase(ticketId, null);

        System.out.println(message);
    }

    // Console: Cancel ticket belonging to logged-in user
    public void cancelTicket(User user) {

        System.out.print("Enter Ticket ID to cancel: ");
        int ticketId = sc.nextInt();

        String message = cancelTicket(ticketId, user);

        System.out.println(message);
    }

    // GUI: Cancel ticket belonging to logged-in user
    public String cancelTicket(int ticketId, User user) {

        if (user == null) {
            return "User information is missing!";
        }

        return cancelTicketFromDatabase(ticketId, user.getUserId());
    }

    // GUI: Admin can cancel any ticket
    public String cancelTicket(int ticketId) {

        return cancelTicketFromDatabase(ticketId, null);
    }

    // Common cancellation logic
    private String cancelTicketFromDatabase(int ticketId, Integer userId) {

        Ticket selectedTicket = searchTicketById(ticketId);

        if (selectedTicket == null) {
            return "Ticket not found!";
        }

        if (userId != null &&
                selectedTicket.getUserId() != userId) {

            return "Ticket not found in your bookings!";
        }

        if (!selectedTicket.getStatus()) {
            return "This ticket is already cancelled!";
        }

        String query;

        if (userId == null) {

            query = "UPDATE ticket SET status = FALSE "
                    + "WHERE ticket_id = ? AND status = TRUE";

        } else {

            query = "UPDATE ticket SET status = FALSE "
                    + "WHERE ticket_id = ? AND user_id = ? AND status = TRUE";
        }

        Connection con = ConnectionDb.getConnection();

        if (con == null) {
            return "Database connection failed!";
        }

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, ticketId);

            if (userId != null) {
                ps.setInt(2, userId);
            }

            int rows = ps.executeUpdate();

            if (rows > 0) {

                selectedTicket.setStatus(false);

                return "Ticket cancelled successfully!";
            }

            return "Ticket cancellation failed!";

        } catch (SQLException e) {
            return "Error cancelling ticket: " + e.getMessage();
        }
    }

    // Console Ticket Menu
    public void showTicketMenu() {

        int choice;

        do {

            System.out.println("\n========== TICKET MANAGEMENT ==========");
            System.out.println("1. View All Tickets");
            System.out.println("2. Search Ticket");
            System.out.println("3. View Tickets by User");
            System.out.println("4. Book New Ticket");
            System.out.println("5. Cancel Ticket");
            System.out.println("6. Back to Admin Dashboard");
            System.out.println("=======================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayAllTickets();
                    break;

                case 2:
                    searchTicket();
                    break;

                case 3:
                    viewTicketsByUser();
                    break;

                case 4:
                    bookTicket();
                    break;

                case 5:
                    cancelTicket();
                    break;

                case 6:
                    System.out.println("Returning to Admin Dashboard...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);
    }
}
