import java.util.*;

public class Library {
    private List<Book> books;
    private List<User> users;
    private Map<String, User> issuedBooks; // ISBN to User mapping

    public Library() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
        this.issuedBooks = new HashMap<>();
    }

    // Add a book to the library
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Remove a book from the library
    public void removeBook(String isbn) {
        Book bookToRemove = null;
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                bookToRemove = book;
                break;
            }
        }
        if (bookToRemove != null) {
            books.remove(bookToRemove);
            System.out.println("Book removed successfully!");
        } else {
            System.out.println("Book not found!");
        }
    }

    // Add a user to the library
    public void addUser(User user) {
        users.add(user);
        System.out.println("User added successfully!");
    }

    // Display all books
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }
        System.out.println(" " + "=".repeat(90));
        System.out.printf("%-30s | %-20s | %-15s | %s ", "Title", "Author", "ISBN", "Status");
        System.out.println("=".repeat(90));
        for (Book book : books) {
            System.out.println(book);
        }
        System.out.println("=".repeat(90) + " ");
    }

    // Display all users
    public void displayUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered in the library.");
            return;
        }
        System.out.println(" " + "=".repeat(50));
        System.out.println("Registered Users:");
        System.out.println("=".repeat(50));
        for (User user : users) {
            System.out.println(user);
        }
        System.out.println("=".repeat(50) + " ");
    }

    // Issue a book to a user
    public void issueBook(String isbn, User user) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    issuedBooks.put(isbn, user);
                    System.out.println("Book '" + book.getTitle() + "' issued to " + user.getName());
                    return;
                } else {
                    System.out.println("Book is already issued to another user.");
                    return;
                }
            }
        }
        System.out.println("Book not found in the library.");
    }

    // Return a book
    public void returnBook(String isbn) {
        User user = issuedBooks.get(isbn);
        if (user != null) {
            for (Book book : books) {
                if (book.getIsbn().equals(isbn)) {
                    book.setAvailable(true);
                    issuedBooks.remove(isbn);
                    System.out.println("Book '" + book.getTitle() + "' returned by " + user.getName());
                    return;
                }
            }
        }
        System.out.println("No record found for this book or book was not issued.");
    }

    // Find user by ID
    public User findUserById(int userId) {
        for (User user : users) {
            if (user.getUserId().equals(userId)) {
                return user;
            }
        }
        return null;
    }

    // Display issued books
    public void displayIssuedBooks() {
        if (issuedBooks.isEmpty()) {
            System.out.println("No books are currently issued.");
            return;
        }
        System.out.println(" " + "=".repeat(70));
        System.out.println("Currently Issued Books:");
        System.out.println("=".repeat(70));
        for (Map.Entry<String, User> entry : issuedBooks.entrySet()) {
            String isbn = entry.getKey();
            User user = entry.getValue();
            for (Book book : books) {
                if (book.getIsbn().equals(isbn)) {
                    System.out.printf("%-30s | %-15s | Issued to: %s\n",book.getTitle(),isbn,user.getName());
                    break;
                }
            }
        }
        System.out.println("=".repeat(70) + " ");
    }
}