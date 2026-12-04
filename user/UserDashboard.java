
package user;

import java.util.Scanner;
import train.*;

//import dao.UserDao;
import Ticket.TicketManagement;
import train.TrainManagement;

public class UserDashboard {

    public void showDashboard(User user) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n===== USER DASHBOARD =====");
            System.out.println("Welcome, " + user.getUserName());

            System.out.println("1. View My Profile");
            System.out.println("2. Update My Profile");
            System.out.println("3. Search Trains");
            System.out.println("4. Book Ticket");
            System.out.println("5. View My Bookings");
            System.out.println("6. Cancel Ticket");
            System.out.println("7. Logout");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n===== MY PROFILE =====");

                    System.out.println("User ID: " + user.getUserId());
                    System.out.println("Name: " + user.getUserName());
                    System.out.println("Phone: " + user.getPhoneNumber());
                    System.out.println("CNIC: " + user.getCNIC());

                    break;

                case 2:

                    System.out.print("Enter new name: ");
                    user.setUserName(sc.nextLine());

                    System.out.print("Enter new phone number: ");
                    user.setPhoneNumber(sc.nextLine());

                    System.out.print("Enter new CNIC: ");
                    user.setCNIC(sc.nextLine());

                    UserDao dao = new UserDao();
                    dao.updateuser(user);

                    break;

                case 3:

          TrainManagement trainManagement = new TrainManagement();
          trainManagement.loadTrains();

    System.out.println("\n===== TRAIN MENU =====");
    System.out.println("1. View All Trains");
    System.out.println("2. Search Train");
    System.out.print("Enter your choice: ");

    int trainChoice = sc.nextInt();

    switch (trainChoice) {

        case 1:
            trainManagement.displayavailableTrain();
            break;

        case 2:
            trainManagement.searchTrain();
            break;

        default:
            System.out.println("Invalid choice!");
    }

    break;

                case 4:

    TicketManagement ticketManagement = new TicketManagement();
    ticketManagement.loadTickets();
    ticketManagement.bookTicket(user);

    break;

case 5:

    TicketManagement ticketManagement2 = new TicketManagement();
    ticketManagement2.loadTickets();
    ticketManagement2.viewTicketsByUser(user);

    break;

case 6:

    TicketManagement ticketManagement3 = new TicketManagement();
    ticketManagement3.loadTickets();
    ticketManagement3.cancelTicket(user);

    break;

                case 7:

                    System.out.println("Logging out...");

                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);
    }
}
