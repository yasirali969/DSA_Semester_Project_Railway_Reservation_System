
import admin.Admin;
import admin.AdminAuthentication;
import admin.AdminDashboard;

import user.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== TRAIN TICKET RESERVATION SYSTEM =====");

        System.out.println("1. Admin Login");
        System.out.println("2. User Login");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {

            AdminAuthentication auth = new AdminAuthentication();
            AdminDashboard dashboard = new AdminDashboard();

            System.out.print("Enter username: ");
            String username = sc.nextLine();

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            Admin admin = auth.login(username, password);

            if (admin != null) {
                dashboard.showDashboard(admin);
            } else {
                System.out.println("Admin login failed. Please try again.");
            }

        } else if (choice == 2) {

            UserAuthentication auth = new UserAuthentication();
            UserDashboard dashboard = new UserDashboard();

            System.out.print("Enter username or CNIC: ");
            String loginInput = sc.nextLine();

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            User user = auth.login(loginInput, password);

            if (user != null) {
                dashboard.showDashboard(user);
            } else {
                System.out.println("User login failed. Please try again.");
            }

        } else {

            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
