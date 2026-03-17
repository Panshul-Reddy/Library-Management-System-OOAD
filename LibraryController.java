import java.util.List;

public class LibraryController {
    private final Library library;

    public LibraryController(Library library) {
        this.library = library;
    }

    public void addBook(String title, String author) {
        library.addBook(title, author);
        System.out.println("Added book: " + title + " by " + author);
    }

    public void registerUser(String id, String name) {
        library.registerUser(id, name);
        System.out.println("Registered user: " + name + " (" + id + ")");
    }

    public void borrowBook(String userId, String title, String author) {
        library.borrowBook(userId, title, author);
        System.out.println("Borrowed successfully: " + title + " by user " + userId);
    }

    public void returnBook(String userId, String title, String author) {
        library.returnBook(userId, title, author);
        System.out.println("Returned successfully: " + title + " by user " + userId);
    }

    public void printAvailableBooks() {
        List<Book> availableBooks = library.getAvailableBooks();
        System.out.println("Available books:");
        if (availableBooks.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : availableBooks) {
            System.out.println("- " + book.getTitle() + " by " + book.getAuthor());
        }
    }
}
