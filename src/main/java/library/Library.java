package library;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Library {
    private final Map<String, Book> booksByIsbn = new HashMap<>();

    public void addBook(String isbn, String title, String author) {
        if (booksByIsbn.containsKey(isbn)) {
            throw new IllegalArgumentException("Book with ISBN already exists: " + isbn);
        }
        booksByIsbn.put(isbn, new Book(isbn, title, author, true));
    }

    public Optional<Book> findBook(String isbn) {
        return Optional.ofNullable(booksByIsbn.get(isbn));
    }

    public boolean borrowBook(String isbn) {
        Book book = booksByIsbn.get(isbn);
        if (book == null || !book.isAvailable()) {
            return false;
        }
        book.setAvailable(false);
        return true;
    }

    public boolean returnBook(String isbn) {
        Book book = booksByIsbn.get(isbn);
        if (book == null || book.isAvailable()) {
            return false;
        }
        book.setAvailable(true);
        return true;
    }

    public List<Book> getAllBooks() {
        return Collections.unmodifiableList(new ArrayList<>(booksByIsbn.values()));
    }
}