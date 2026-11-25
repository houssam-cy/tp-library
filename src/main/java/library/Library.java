package library;

import java.time.LocalDate;
import java.util.*;

public class Library {
    private final Map<String, Book> books = new HashMap<>();
    private final Map<String, Copy> copies = new HashMap<>();
    private final Map<String, Member> members = new HashMap<>();
    private final List<Loan> loans = new ArrayList<>();

    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
    }

    public void addCopy(String isbn, String inventoryNumber) {
        Book book = books.get(isbn);
        if (book == null) throw new IllegalArgumentException("Livre inconnu");
        copies.put(inventoryNumber, new Copy(inventoryNumber, book));
    }

    public void registerMember(Member member) {
        members.put(member.getNumber(), member);
    }

    public Copy findCopy(String inventoryNumber) {
        Copy copy = copies.get(inventoryNumber);
        if (copy == null) throw new IllegalArgumentException("Exemplaire inconnu");
        return copy;
    }

    public Loan lend(String memberNumber, String inventoryNumber, LocalDate today) {
        Member member = members.get(memberNumber);
        if (member == null) throw new IllegalArgumentException("Membre inconnu");
        Copy copy = findCopy(inventoryNumber);

        if (!copy.isAvailable()) throw new IllegalStateException("Exemplaire indisponible");

        long activeLoans = loans.stream()
                .filter(l -> l.getMember().getNumber().equals(memberNumber) && l.isOpen())
                .count();
        if (activeLoans >= 5) throw new IllegalStateException("Maximum 5 emprunts en cours");

        copy.setAvailable(false);
        Loan loan = new Loan(member, copy, today);
        loans.add(loan);
        return loan;
    }

    public void returnCopy(String inventoryNumber, LocalDate today) {
        Copy copy = findCopy(inventoryNumber);
        Loan activeLoan = loans.stream()
                .filter(l -> l.getCopy().getInventoryNumber().equals(inventoryNumber) && l.isOpen())
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Aucun emprunt en cours pour cet exemplaire"));

        activeLoan.close(today);
        copy.setAvailable(true);
    }
}