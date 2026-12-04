
package user;

import java.sql.*;
import db.ConnectionDb;

public class UserDao {

    private Linkedlist userlist = new Linkedlist();

    // Load users from database into LinkedList
    public void loaduser() {

        String query = "SELECT user_id, user_name, phone_number, CNIC FROM user";

        try (Connection conn = ConnectionDb.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            Linkedlist loadedUsers = new Linkedlist();

            while (rs.next()) {

                User u = new User(
                    rs.getInt("user_id"),
                    rs.getString("user_name"),
                    rs.getString("phone_number"),
                    rs.getString("CNIC")
                );

                loadedUsers.adduser(u);
            }

            userlist = loadedUsers;

            System.out.println("Users loaded successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    // Display users
    public void displayuser() {

        userlist.displayuser();
    }


    // GUI METHOD: User Registration
   public String registerUser(User u) {

    String query = "INSERT INTO user "
            + "(user_id, user_name, phone_number, CNIC, password_hash) "
            + "VALUES (?, ?, ?, ?, ?)";

    try (Connection conn = ConnectionDb.getConnection()) {

        if (conn == null) {
            return "Database connection unavailable!";
        }

        // Get the next unique ID from the table
        int newId = 1;
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COALESCE(MAX(user_id), 0) + 1 FROM user")) {
            if (rs.next()) {
                newId = rs.getInt(1);
            }
        }

        try (PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, newId);
            ps.setString(2, u.getUserName());
            ps.setString(3, u.getPhoneNumber());
            ps.setString(4, u.getCNIC());
            ps.setString(5, u.getPasswordHash());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                u.setUserId(newId);
                userlist.adduser(u);
                return "User registered successfully!";
            }

            return "Registration failed!";
        }

    } catch (SQLIntegrityConstraintViolationException e) {
        e.printStackTrace();
        return "CNIC already exists!";
    } catch (Exception e) {
        e.printStackTrace();
        return "Error registering user: " + e.getMessage();
    }
}


    // Existing method for console compatibility
    public void adduser(User u) {

        System.out.println(registerUser(u));
    }


    // GUI METHOD: Login Authentication
    public boolean authenticateUser(String username, String passwordHash) {

        String query = "SELECT user_id FROM user "
                + "WHERE username = ? AND password_hash = ?";

        try (Connection conn = ConnectionDb.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            if (conn == null) {
                return false;
            }

            ps.setString(1, username);
            ps.setString(2, passwordHash);

            try (ResultSet rs = ps.executeQuery()) {

                return rs.next();
            }

        } catch (Exception e) {

            System.out.println("Login error: " + e.getMessage());
            return false;
        }
    }


    // Search user
    public void searchuser(int user_id) {

        userlist.searchuser(user_id);
    }


    // GUI METHOD: Update User
    public String updateUser(User u) {

        String query = "UPDATE user SET user_name = ?, "
                + "phone_number = ?, CNIC = ? WHERE user_id = ?";

        try (Connection conn = ConnectionDb.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            if (conn == null) {
                return "Database connection unavailable!";
            }

            ps.setString(1, u.getUserName());
            ps.setString(2, u.getPhoneNumber());
            ps.setString(3, u.getCNIC());
            ps.setInt(4, u.getUserId());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                userlist.updateuser(u);

                return "User updated successfully!";
            }

            return "User not found!";

        } catch (Exception e) {

            return "Error updating user: " + e.getMessage();
        }
    }


    // Existing method for console compatibility
    public void updateuser(User u) {

        System.out.println(updateUser(u));
    }


    // GUI METHOD: Delete User
    public String deleteUser(int user_id) {

        String query = "DELETE FROM user WHERE user_id = ?";

        try (Connection conn = ConnectionDb.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            if (conn == null) {
                return "Database connection unavailable!";
            }

            ps.setInt(1, user_id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                userlist.deleteuser(user_id);

                return "User deleted successfully!";
            }

            return "User not found!";

        } catch (Exception e) {

            return "Error deleting user: " + e.getMessage();
        }
    }


    // Existing method for console compatibility
    public void deleteuser(int user_id) {

        System.out.println(deleteUser(user_id));
    }
}
