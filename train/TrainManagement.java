
package train;

import db.ConnectionDb;
import java.sql.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class TrainManagement {

    private TrainBST bst = new TrainBST();
    private boolean trainsLoaded = false;

    public TrainManagement() {
        loadTrains();
    }

    // Load existing trains from MySQL into BST
    public void loadTrains() {

        if (trainsLoaded) {
            return;
        }

        String query = "SELECT * FROM train";

        try {
            Connection con = ConnectionDb.getConnection();

            if (con == null) {
                System.out.println("Database connection unavailable.");
                return;
            }

            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("train_id");
                String name = rs.getString("train_name");
                String type = rs.getString("train_type");

                Train train = new Train(id, name, type);

                bst.insert(train);
            }

            rs.close();
            ps.close();

            trainsLoaded = true;

            System.out.println("Train records loaded successfully!");

        } catch (Exception e) {
            System.out.println("Error loading trains: " + e.getMessage());
        }
    }


    // GUI METHOD: Add Train
    public String addTrain(int id, String name, String type) {

        if (name == null || name.trim().isEmpty()
                || type == null || type.trim().isEmpty()) {
            return "Please enter all train details!";
        }

        String query = "INSERT INTO train (train_id, train_name, train_type) VALUES (?, ?, ?)";

        try {
            Connection con = ConnectionDb.getConnection();

            if (con == null) {
                return "Database connection unavailable.";
            }

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, type);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                Train train = new Train(id, name, type);

                if (!bst.contains(id)) {
                    bst.insert(train);
                }

                ps.close();

                return "Train added successfully!";
            }

            ps.close();

            return "Train could not be added!";

        } catch (SQLIntegrityConstraintViolationException e) {
            return "Train ID already exists!";

        } catch (Exception e) {
            return "Error adding train: " + e.getMessage();
        }
    }


    // GUI METHOD: Update Train
    public String updateTrain(int id, String name, String type) {

        if (name == null || name.trim().isEmpty()
                || type == null || type.trim().isEmpty()) {
            return "Please enter all train details!";
        }

        String query = "UPDATE train SET train_name = ?, train_type = ? WHERE train_id = ?";

        try {
            Connection con = ConnectionDb.getConnection();

            if (con == null) {
                return "Database connection unavailable.";
            }

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, type);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                Train train = bst.search(id);

                if (train != null) {
                    train.setTrainName(name);
                    train.setTrainType(type);
                }

                ps.close();

                return "Train updated successfully!";
            }

            ps.close();

            return "Train not found!";

        } catch (Exception e) {
            return "Error updating train: " + e.getMessage();
        }
    }


    // GUI METHOD: Delete Train
    public String deleteTrain(int id) {

        String query = "DELETE FROM train WHERE train_id = ?";

        try {
            Connection con = ConnectionDb.getConnection();

            if (con == null) {
                return "Database connection unavailable.";
            }

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                if (bst.search(id) != null) {
                    bst.delete(id);
                }

                ps.close();

                return "Train deleted successfully!";
            }

            ps.close();

            return "Train not found!";

        } catch (SQLIntegrityConstraintViolationException e) {

            return "Cannot delete this train because it is referenced by another table.";

        } catch (Exception e) {
            return "Error deleting train: " + e.getMessage();
        }
    }


    // GUI METHOD: Search Train
    public Train findTrain(int id) {

        return bst.search(id);
    }


    // GUI METHOD: Get All Trains for JTable
    public List<Object[]> getAllTrains() {

        List<Object[]> trains = new ArrayList<>();

        String query = "SELECT * FROM train";

        try {
            Connection con = ConnectionDb.getConnection();

            if (con == null) {
                return trains;
            }

            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Object[] row = {
                    rs.getInt("train_id"),
                    rs.getString("train_name"),
                    rs.getString("train_type")
                };

                trains.add(row);
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println("Error displaying trains: " + e.getMessage());
        }

        return trains;
    }


    // Existing Console METHOD: Update Train
    public void updateTrain() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Train ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Train Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Train Type: ");
        String type = sc.nextLine();

        System.out.println(updateTrain(id, name, type));
    }


    // Existing Console METHOD: Add Train
    public void addTrain() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Train ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Train Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Train Type: ");
        String type = sc.nextLine();

        System.out.println(addTrain(id, name, type));
    }


    // Existing Console METHOD: Delete Train
    public void deleteTrain() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Train ID to delete: ");
        int id = sc.nextInt();

        System.out.print("Are you sure you want to delete? (yes/no): ");
        sc.nextLine();

        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {

            System.out.println(deleteTrain(id));

        } else {
            System.out.println("Deletion cancelled.");
        }
    }


    // Existing Console METHOD: Search Train
    public void searchTrain() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Train ID to search: ");
        int id = sc.nextInt();

        Train train = findTrain(id);

        if (train != null) {
            System.out.println("Train Found!");
            train.displayTrain();
        } else {
            System.out.println("Train not found!");
        }
    }


    // Existing Console METHOD: Display Available Trains
    public void displayavailableTrain() {

        bst.displayAll();
    }


    // Existing Console Menu
    public void showTrainMenu() {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== TRAIN MANAGEMENT =====");
            System.out.println("1. Add New Train");
            System.out.println("2. View All Trains");
            System.out.println("3. Search Train");
            System.out.println("4. Update Train");
            System.out.println("5. Delete Train");
            System.out.println("6. Back to Admin Dashboard");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addTrain();
                    break;

                case 2:
                    bst.displayAll();
                    break;

                case 3:
                    searchTrain();
                    break;

                case 4:
                    updateTrain();
                    break;

                case 5:
                    deleteTrain();
                    break;

                case 6:
                    System.out.println("Returning to Admin Dashboard...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }
}
