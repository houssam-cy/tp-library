package library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private final Map<String, Book> books = new HashMap<>();
    private final Map<String, Copy> copies = new HashMap<>();
    private final Map<String, Member> members = new HashMap<>();
    private final List<Loan> loans = new ArrayList<>();

    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book must not be null");
        }
        books.put(book.getIsbn(), book);
    }

    public void addCopy(String isbn, String inventoryNumber) {
        Book book = books.get(isbn);
        if (book == null) {
            throw new IllegalArgumentException("Unknown ISBN: " + isbn);
        }
        if (inventoryNumber == null || inventoryNumber.isBlank()) {
            throw new IllegalArgumentException("Invalid inventory number");
        }
        copies.put(inventoryNumber, new Copy(inventoryNumber, book));
    }

    public Copy findCopy(String inventoryNumber) {
        Copy copy = copies.get(inventoryNumber);
        if (copy == null) {
            throw new IllegalArgumentException("Unknown copy: " + inventoryNumber);
        }
        return copy;
    }

    public void registerMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Member must not be null");
        }
        members.put(member.getNumber(), member);
    }

    public Loan lend(String memberNumber, String inventoryNumber, LocalDate today) {
        Member member = members.get(memberNumber);
        if (member == null) {
            throw new IllegalArgumentException("Unknown member: " + memberNumber);
        }
        Copy copy = findCopy(inventoryNumber);
        if (!copy.isAvailable()) {
            throw new IllegalStateException("Copy is not available: " + inventoryNumber);
        }
        long activeLoans = loans.stream()
                .filter(l -> l.getMember().getNumber().equals(memberNumber) && l.isOpen())
                .count();
        if (activeLoans >= 5) {
            throw new IllegalStateException("Member reached maximum active loans (5)");
        }
        copy.setAvailable(false);
        Loan loan = new Loan(member, copy, today);
        loans.add(loan);
        return loan;
    }

    public void returnCopy(String inventoryNumber, LocalDate today) {
        Copy copy = findCopy(inventoryNumber);
        if (copy.isAvailable()) {
            throw new IllegalStateException("Copy is already available: " + inventoryNumber);
        }
        for (Loan loan : loans) {
            if (loan.getCopy().getInventoryNumber().equals(inventoryNumber) && loan.isOpen()) {
                loan.close(today);
                break;
            }
        }
        copy.setAvailable(true);
    }

    public List<Book> searchByTitle(String keyword) {
        if (keyword == null) {
            throw new IllegalArgumentException("Keyword must not be null");
        }
        String lowerKeyword = keyword.toLowerCase();
        List<Book> results = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(lowerKeyword)) {
                results.add(book);
            }
        }
        return results;
    }
}