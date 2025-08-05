import java.util.List;
import java.util.Scanner;

public class IRCTCAPP {

    private final Scanner scanner = new Scanner(System.in);
    private final UserService userService = new UserService();
    private final BookingServices bookingServices = new BookingServices();

    public static void main(String[] args) {
        new IRCTCAPP().start();
    }

    public void start() {
        while (true) {
            System.out.println("\n********** Welcome to IRCTC APP ************");
            if (!userService.isLoggedIn()) {
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1 -> register();
                    case 2 -> login();
                    case 3 -> exitApp();
                    default -> System.out.println("Invalid choice");
                }
            } else {
                showUserMenu(); // Show user menu after login
            }
        }
    }

    public void register() {
        System.out.print("Enter username: ");
        String username = scanner.next();
        System.out.print("Enter password: ");
        String password = scanner.next();
        System.out.print("Enter full name: ");
        
        String fullName = scanner.nextLine();
        System.out.println("Enter your contact: ");
        String contact = scanner.next();

        userService.registerUser(username, fullName, password, contact);
    }

    public void login() {
        System.out.print("Enter username: ");
        String username = scanner.next();
        System.out.print("Enter your password: ");
        String password = scanner.next();
        userService.loginUser(username, password);
    }

    private void showUserMenu() {
        while (userService.isLoggedIn()) {
            System.out.println("\n******** User Menu ********");
            System.out.println("1. Search Trains");
            System.out.println("2. Book Tickets");
            System.out.println("3. View My Tickets");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. View All Trains");
            System.out.println("6. Logout");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> searchTrain();
                case 2 -> bookTicket();
                case 3 -> viewMyTickets();
                case 4 -> cancelTicket();
                case 5 -> bookingServices.listAllTrains();
                case 6 -> logoutUser();
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void searchTrain() {
        System.out.print("Enter source station: ");
        String source = scanner.next();
        System.out.print("Enter destination station: ");
        String destination = scanner.next();

        List<Train> trains = bookingServices.searchTrain(source, destination);
        if (trains.isEmpty()) {
            System.out.println("No train found between " + source + " and " + destination);
            return;
        }

        System.out.println("Trains found:");
        for (Train train : trains) {
            System.out.println(train);
        }

        System.out.print("Do you want to book a ticket? (Yes/No): ");
        String choice = scanner.next();
        if (choice.equalsIgnoreCase("Yes")) {
            System.out.print("Enter train ID to book: ");
            int trainID = scanner.nextInt();
            System.out.print("Enter number of seats to book: ");
            int seats = scanner.nextInt();

            Ticket ticket = bookingServices.bookTicket(userService.getCurrentUser(), trainID, seats);
            if (ticket != null) {
                System.out.println("Booking successful!");
                System.out.println(ticket);
            }
        } else {
            System.out.println("Returning to main menu...");
        }
    }

    private void bookTicket() {
        System.out.print("Enter source station: ");
        String source = scanner.next();
        System.out.print("Enter destination station: ");
        String destination = scanner.next();

        List<Train> trains = bookingServices.searchTrain(source, destination);
        if (trains.isEmpty()) {
            System.out.println("No trains available for booking.");
            return;
        }

        System.out.println("Available trains:");
        for (Train train : trains) {
            System.out.println(train);
        }

        System.out.print("Enter train ID to book: ");
        int trainID = scanner.nextInt();
        System.out.print("Enter number of seats to book: ");
        int seats = scanner.nextInt();

        Ticket ticket = bookingServices.bookTicket(userService.getCurrentUser(), trainID, seats);
        if (ticket != null) {
            System.out.println("Booking successful!");
            System.out.println(ticket);
        }
    }

    private void viewMyTickets() {
        List<Ticket> ticketByUser = bookingServices.getTicketByUser(userService.getCurrentUser());
        if (ticketByUser.isEmpty()) {
            System.out.println("No tickets booked yet.");
        } else {
            System.out.println("Your tickets:");
            for (Ticket ticket : ticketByUser) {
                System.out.println(ticket);
            }
        }
    }

    private void cancelTicket() {
        System.out.print("Enter your ticket ID: ");
        int ticketID = scanner.nextInt();
        bookingServices.cancleTicket(ticketID, userService.getCurrentUser());
    }

    public void logoutUser() {
        System.out.println("Logging out " + userService.getCurrentUser().getFullName());
        // logOutUser() method must be public in UserService
        userService.logOutUser(); 
    }

    private void exitApp() {
        System.out.println("Thank you for using IRCTC APP...");
        System.exit(0); // correct System.exit() syntax
    }
}
