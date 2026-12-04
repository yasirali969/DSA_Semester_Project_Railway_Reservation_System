
package user;

import db.ConnectionDb;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserAuthentication {

    public User login(String loginInput, String password) {

        Connection con = ConnectionDb.getConnection();

        String query = "SELECT user_id, user_name, phone_number, "
                     + "CNIC, password_hash "
                     + "FROM user WHERE CNIC = ?";

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, loginInput);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String storedPassword = rs.getString("password_hash");

                    if (password.equals(storedPassword)) {

                        User user = new User(
                            rs.getInt("user_id"),
                            rs.getString("user_name"),
                            rs.getString("phone_number"),
                            rs.getString("CNIC")
                        );

                        System.out.println("Login successful!");

                        return user;

                    } else {

                        System.out.println("Invalid CNIC or password.");
                        return null;
                    }

                } else {

                    System.out.println("Invalid CNIC or password.");
                    return null;
                }
            }

        } catch (Exception e) {

            System.out.println("Login error: " + e.getMessage());
            return null;
        }
    }
}
    