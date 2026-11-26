package library;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LibraryTest {
    private static final String ISBN = "978-0-00-000001-1";
    private static final LocalDate DAY = LocalDate.of(2026, 10, 1);
    private Library library;

    @BeforeEach
    void setup() {
        library = new Library();
        library.addBook(new Book(ISBN, "Software Engineering", 2016));
        library.addCopy(ISBN, "C-001");
        library.registerMember(new Member("M-01", "First member"));
    }

    @Test
    void lendingMakesTheCopyUnavailable() {
        Loan loan = library.lend("M-01", "C-001", DAY);
        assertFalse(library.findCopy("C-001").isAvailable());
        assertEquals(DAY.plusDays(14), loan.getDueDate());
    }

    @Test
    void searchByTitleFindsMatchingBooksIgnoringCase() {
        library.addBook(new Book("978-0-00-000002-8", "Clean Code", 2008));
        library.addBook(new Book("978-0-00-000003-5", "DOMAIN-DRIVEN DESIGN", 2003));

        List<Book> engineeringMatches = library.searchByTitle("engineering");
        assertEquals(1, engineeringMatches.size());
        assertEquals(ISBN, engineeringMatches.get(0).getIsbn());

        List<Book> domainMatches = library.searchByTitle("domain");
        assertEquals(1, domainMatches.size());
        assertEquals("978-0-00-000003-5", domainMatches.get(0).getIsbn());

        List<Book> noMatches = library.searchByTitle("nonexistent");
        assertTrue(noMatches.isEmpty());
    }
}