import java.util.Scanner;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("\n" + "=".repeat(60));
        System.out.println("       WELCOME TO LIBRARY MANAGEMENT SYSTEM");
        System.out.println("=".repeat(60) + "\n");

        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Add User");
            System.out.println("4. Display All Books");
            System.out.println("5. Display All Users");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Display Issued Books");
            System.out.println("9. Exit");
            System.out.print("\nChoose an option (1-9): ");

            int choice = 0;
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine(); // Clear invalid input
                continue;
            }

            switch (choice) {
                case 1: // Add Book
                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();
                    library.addBook(new Book(title, author, isbn));
                    break;

                case 2: // Remove Book
                    System.out.print("Enter ISBN of the book to remove: ");
                    String isbnRemove = scanner.nextLine();
                    library.removeBook(isbnRemove);
                    break;

                case 3: // Add User
                    System.out.print("Enter User Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter User ID: ");
                    String userId = scanner.next();
                    library.addUser(new User(name, userId));
                    break;

                case 4: // Display All Books
                    library.displayBooks();
                    break;

                case 5: // Display All Users
                    library.displayUsers();
                    break;

                case 6: // Issue Book
                    System.out.print("Enter ISBN of the book to issue: ");
                    String isbnIssue = scanner.nextLine();
                    System.out.print("Enter User ID: ");
                    int userIdIssue = scanner.nextInt();
                    User userIssue = library.findUserById(userIdIssue);
                    if (userIssue != null) {
                        library.issueBook(isbnIssue, userIssue);
                    } else {
                        System.out.println("User not found!");
                    }
                    break;

                case 7: // Return Book
                    System.out.print("Enter ISBN of the book to return: ");
                    String isbnReturn = scanner.nextLine();
                    library.returnBook(isbnReturn);
                    break;

                case 8: // Display Issued Books
                    library.displayIssuedBooks();
                    break;

                case 9: // Exit
                    running = false;
                    System.out.println("\nThank you for using Library Management System!");
                    System.out.println("=".repeat(60));
                    break;

                default:
                    System.out.println("Invalid option! Please choose between 1-9.");
            }
        }
        scanner.close();
    }
}