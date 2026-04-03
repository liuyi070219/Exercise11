package Exercise11;
import java.util.Scanner;

public class AdminPanel {
    private UserService userService;
    private Scanner scanner;

    public AdminPanel() {
        this.userService = new UserService();
        this.scanner = new Scanner(System.in);
    }

    public void userManagementOptions() {
        while (true) {
            System.out.println("\nWelcome to E-Ryder Administrator Panel.");
            System.out.println("What do you want to do?");
            System.out.println("1. Add New Users");
            System.out.println("2. View Registered Users");
            System.out.println("3. Remove Registered Users");
            System.out.println("4. Update Registered Users");
            System.out.println("5. Demo the Bike Rental System");
            System.out.println("6. View System Logs");
            System.out.println("7. Manage Pending Bike Requests");
            System.out.println("8. EXIT");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please try again (enter a number 1-8)");
                continue;
            }

            switch (choice) {
                case 1:
                    userService.addNewUsers();
                    break;
                case 2:
                    userService.viewRegisteredUsers();
                    break;
                case 3:
                    userService.removeRegisteredUsers();
                    break;
                case 4:
                    userService.updateRegisteredUsers();
                    break;
                case 5:
                    demoBikeRentalSystem();
                    break;
                case 6:
                    viewSystemLogs();
                    break;
                case 7:
                    managePendingRequests();
                    break;
                case 8:
                    System.out.println("Exiting Admin Panel... Thank you!");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again");
            }
        }
    }

    private void viewSystemLogs() {
        Exercise8.BikeService bikeService = new Exercise8.BikeService();
        bikeService.viewSystemLogs();
    }

    private void managePendingRequests() {
        Exercise8.BikeService bikeService = new Exercise8.BikeService();
        while (true) {
            System.out.println("\n=== Manage Pending Bike Requests ===");
            System.out.println("1. View Queue");
            System.out.println("2. Update Queue");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please try again.");
                continue;
            }

            switch (choice) {
                case 1:
                    bikeService.viewPendingRequests();
                    break;
                case 2:
                    bikeService.updateQueue();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void demoBikeRentalSystem() {
        System.out.println("\n=== Demo the Bike Rental System ===");

        RegisteredUsers newUser = userService.addNewUsers();

        if (newUser != null) {
            System.out.println("Created user type: " + newUser.getUserType());
            newUser.displayUserType();

            double baseFare = 3.0;
            double finalFare = newUser.calculateFare(baseFare);
            System.out.println("\n--- Fare Calculation Test ---");
            System.out.println("Base Fare: €" + baseFare);
            System.out.println("Final Fare: €" + String.format("%.2f", finalFare));

            if (newUser instanceof VIPUser) {
                System.out.println("✓ VIP user got 20% discount!");
            } else {
                System.out.println("✓ Regular user pays full price.");
            }
        } else {
            System.out.println("No user was added.");
        }
    }
}
