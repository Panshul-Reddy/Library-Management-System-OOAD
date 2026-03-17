import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private final List<Book> books = new ArrayList<>();
    private final Map<String, LibraryUser> users = new HashMap<>();

    public void addBook(String title, String author) {
        books.add(new Book(title, author));
    }

    public void registerUser(String id, String name) {
        if (users.containsKey(id)) {
            throw new IllegalArgumentException("User already exists with id: " + id);
        }
        users.put(id, new LibraryUser(id, name));
    }

    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book book : books) {
            if (book.isAvailable()) {
                available.add(book);
            }
        }
        return available;
    }

    public void borrowBook(String userId, String title, String author) {
        LibraryUser user = users.get(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }

        Book book = findBook(title, author);
        if (!book.isAvailable()) {
            throw new IllegalStateException("Book is not available: " + title);
        }

        book.borrow();
        user.borrowBook(book);
    }

    public void returnBook(String userId, String title, String author) {
        LibraryUser user = users.get(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }

        Book book = findBook(title, author);
        if (!user.hasBorrowed(book)) {
            throw new IllegalStateException("This user did not borrow the book: " + title);
        }

        user.returnBook(book);
        book.giveBack();
    }

    private Book findBook(String title, String author) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title) && book.getAuthor().equalsIgnoreCase(author)) {
                return book;
            }
        }
        throw new IllegalArgumentException("Book not found: " + title + " by " + author);
    }
}
