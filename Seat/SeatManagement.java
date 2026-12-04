
package Seat;

import db.ConnectionDb;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SeatManagement {

    private SeatCircularQueue seatQueue;
    private Scanner sc;

    // Constructor
    public SeatManagement() {

        seatQueue = new SeatCircularQueue(100);
        sc = new Scanner(System.in);

        loadSeats();
    }

    // Load seats from database
    public void loadSeats() {

        String query = "SELECT * FROM seat";

        Connection con = ConnectionDb.getConnection();

        if (con == null) {
            System.out.println("Database connection failed!");
            return;
        }

        try (PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Seat seat = new Seat(
                        rs.getInt("seat_id"),
                        rs.getInt("seat_no"),
                        rs.getString("class"),
                        rs.getInt("train_id")
                );

                seatQueue.enqueue(seat);
            }

            System.out.println("Seats loaded successfully!");

        } catch (SQLException e) {
            System.out.println("Error loading seats: " + e.getMessage());
        }
    }

    // ================= GUI METHODS =================

    // Get all seats for JTable
    public List<Seat> getAllSeats() {

        List<Seat> seats = new ArrayList<>();

        for (int i = 0; i < seatQueue.getSize(); i++) {

            Seat seat = seatQueue.getSeatAt(i);
            seats.add(seat);
        }

        return seats;
    }

    // Search seat from GUI
    public Seat searchSeatForGUI(int seatId) {

        return searchSeat(seatId);
    }

    // Add seat from GUI
    public String addSeatForGUI(int seatNo, String seatClass,
                                int trainId) {

        String query =
                "INSERT INTO seat (seat_no, class, train_id) "
                + "VALUES (?, ?, ?)";

        Connection con = ConnectionDb.getConnection();

        if (con == null) {
            return "Database connection failed!";
        }

        try (PreparedStatement ps = con.prepareStatement(
                query, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, seatNo);
            ps.setString(2, seatClass);
            ps.setInt(3, trainId);

            int result = ps.executeUpdate();

            if (result > 0) {

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {

                        int seatId = rs.getInt(1);

                        Seat newSeat = new Seat(
                                seatId,
                                seatNo,
                                seatClass,
                                trainId
                        );

                        seatQueue.enqueue(newSeat);

                        return "Seat added successfully! Seat ID: "
                                + seatId;
                    }
                }
            }

            return "Seat could not be added!";

        } catch (SQLException e) {
            return "Error adding seat: " + e.getMessage();
        }
    }

    // Update seat from GUI
    public String updateSeatForGUI(int seatId, int newSeatNo,
                                   String newClass) {

        Seat seat = searchSeat(seatId);

        if (seat == null) {
            return "Seat not found!";
        }

        String query =
                "UPDATE seat SET seat_no = ?, class = ? "
                + "WHERE seat_id = ?";

        Connection con = ConnectionDb.getConnection();

        if (con == null) {
            return "Database connection failed!";
        }

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, newSeatNo);
            ps.setString(2, newClass);
            ps.setInt(3, seatId);

            int result = ps.executeUpdate();

            if (result > 0) {

                seat.setSeatNo(newSeatNo);
                seat.setSeatClass(newClass);

                return "Seat updated successfully!";
            }

            return "Seat update failed!";

        } catch (SQLException e) {
            return "Error updating seat: " + e.getMessage();
        }
    }

    // Delete seat from GUI
    public String deleteSeatForGUI(int seatId) {

        Seat seat = searchSeat(seatId);

        if (seat == null) {
            return "Seat not found!";
        }

        String query = "DELETE FROM seat WHERE seat_id = ?";

        Connection con = ConnectionDb.getConnection();

        if (con == null) {
            return "Database connection failed!";
        }

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, seatId);

            int result = ps.executeUpdate();

            if (result > 0) {

                seatQueue.deleteSeat(seatId);

                return "Seat deleted successfully!";
            }

            return "Seat deletion failed!";

        } catch (SQLException e) {
            return "Error deleting seat: " + e.getMessage()
                    + "\nThe seat may be referenced by an existing booking.";
        }
    }

    // Get available seats for GUI
    public List<Seat> getAvailableSeats(int scheduleId) {

        List<Seat> availableSeats = new ArrayList<>();

        String query =
                "SELECT s.seat_id, s.seat_no, s.class, s.train_id "
                + "FROM seat s "
                + "JOIN schedule sch ON s.train_id = sch.train_id "
                + "WHERE sch.schedule_id = ? "
                + "AND NOT EXISTS ("
                + "SELECT 1 FROM ticket t "
                + "WHERE t.schedule_id = sch.schedule_id "
                + "AND t.seat_id = s.seat_id "
                + "AND t.status = TRUE"
                + ")";

        Connection con = ConnectionDb.getConnection();

        if (con == null) {
            return availableSeats;
        }

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, scheduleId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Seat seat = new Seat(
                            rs.getInt("seat_id"),
                            rs.getInt("seat_no"),
                            rs.getString("class"),
                            rs.getInt("train_id")
                    );

                    availableSeats.add(seat);
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error viewing available seats: " + e.getMessage()
            );
        }

        return availableSeats;
    }

    // Reload seats
    public void reloadSeats() {

        loadSeats();
    }

    // ================= EXISTING METHODS =================

    // Display all seats - O(n)
    public void displayAllSeats() {

        if (seatQueue.isEmpty()) {
            System.out.println("No seats available!");
            return;
        }

        System.out.println("\n===== ALL SEATS =====");

        seatQueue.displayQueue();
    }

    // Search seat - O(n)
    public Seat searchSeat(int seatId) {

        for (int i = 0; i < seatQueue.getSize(); i++) {

            Seat seat = seatQueue.getSeatAt(i);

            if (seat.getSeatId() == seatId) {
                return seat;
            }
        }

        return null;
    }

    // Search seat menu
    public void searchSeatMenu() {

        System.out.print("Enter Seat ID: ");
        int seatId = sc.nextInt();

        Seat seat = searchSeat(seatId);

        if (seat != null) {
            System.out.println("\nSeat Found!");
            seat.displaySeat();
        } else {
            System.out.println("Seat not found!");
        }
    }

    // Add seat - O(1) queue insertion
    public void addSeat() {

        System.out.print("Enter Seat Number: ");
        int seatNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Seat Class: ");
        String seatClass = sc.nextLine();

        System.out.print("Enter Train ID: ");
        int trainId = sc.nextInt();

        String message = addSeatForGUI(
                seatNo, seatClass, trainId
        );

        System.out.println(message);
    }

    // Update seat - O(n) search
    public void updateSeat() {

        System.out.print("Enter Seat ID to update: ");
        int seatId = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter New Seat Number: ");
        int newSeatNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Seat Class: ");
        String newClass = sc.nextLine();

        String message = updateSeatForGUI(
                seatId, newSeatNo, newClass
        );

        System.out.println(message);
    }

    // Delete seat - O(n) search
    public void deleteSeat() {

        System.out.print("Enter Seat ID to delete: ");
        int seatId = sc.nextInt();

        String message = deleteSeatForGUI(seatId);

        System.out.println(message);
    }

    // Console: View available seats
    public void viewAvailableSeats() {

        System.out.print("Enter Schedule ID: ");
        int scheduleId = sc.nextInt();

        List<Seat> seats = getAvailableSeats(scheduleId);

        System.out.println("\n===== AVAILABLE SEATS =====");

        if (seats.isEmpty()) {
            System.out.println("No available seats found!");
            return;
        }

        for (Seat seat : seats) {

            seat.displaySeat();
            System.out.println("--------------------");
        }
    }

    // Console Seat Menu
    public void seatMenu() {

        int choice;

        do {

            System.out.println("\n========== SEAT MANAGEMENT ==========");
            System.out.println("1. View All Seats");
            System.out.println("2. Search Seat");
            System.out.println("3. Add New Seat");
            System.out.println("4. Update Seat");
            System.out.println("5. Delete Seat");
            System.out.println("6. View Available Seats");
            System.out.println("7. Back to Admin Dashboard");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayAllSeats();
                    break;

                case 2:
                    searchSeatMenu();
                    break;

                case 3:
                    addSeat();
                    break;

                case 4:
                    updateSeat();
                    break;

                case 5:
                    deleteSeat();
                    break;

                case 6:
                    viewAvailableSeats();
                    break;

                case 7:
                    System.out.println(
                            "Returning to Admin Dashboard..."
                    );
                    break;

                default:
                    System.out.println(
                            "Invalid choice! Try again."
                    );
            }

        } while (choice != 7);
    }
}
