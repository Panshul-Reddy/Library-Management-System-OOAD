import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {
        Library library = new Library();
        LibraryController controller = new LibraryController(library);
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Library Management System (Console) ===");
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Enter choice: ");
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter title: ");
                        String addTitle = scanner.nextLine().trim();
                        System.out.print("Enter author: ");
                        String addAuthor = scanner.nextLine().trim();
                        controller.addBook(addTitle, addAuthor);
                        break;
                    case "2":
                        System.out.print("Enter user id: ");
                        String userId = scanner.nextLine().trim();
                        System.out.print("Enter user name: ");
                        String userName = scanner.nextLine().trim();
                        controller.registerUser(userId, userName);
                        break;
                    case "3":
                        System.out.print("Enter user id: ");
                        String borrowUserId = scanner.nextLine().trim();
                        System.out.print("Enter title: ");
                        String borrowTitle = scanner.nextLine().trim();
                        System.out.print("Enter author: ");
                        String borrowAuthor = scanner.nextLine().trim();
                        controller.borrowBook(borrowUserId, borrowTitle, borrowAuthor);
                        break;
                    case "4":
                        System.out.print("Enter user id: ");
                        String returnUserId = scanner.nextLine().trim();
                        System.out.print("Enter title: ");
                        String returnTitle = scanner.nextLine().trim();
                        System.out.print("Enter author: ");
                        String returnAuthor = scanner.nextLine().trim();
                        controller.returnBook(returnUserId, returnTitle, returnAuthor);
                        break;
                    case "5":
                        controller.printAvailableBooks();
                        break;
                    case "6":
                        running = false;
                        System.out.println("Exiting system...");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (RuntimeException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        }

        scanner.close();
        System.out.println("=== End ===");
    }

    private static void printMenu() {
        System.out.println("1. Add Book");
        System.out.println("2. Register User");
        System.out.println("3. Borrow Book");
        System.out.println("4. Return Book");
        System.out.println("5. View Available Books");
        System.out.println("6. Exit");
    }
}
