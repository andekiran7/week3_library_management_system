package library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books;
    private List<Member> members;
    private FileHandler fileHandler;

    public Library() {
        fileHandler = new FileHandler();
        books = fileHandler.loadBooks();
        members = fileHandler.loadMembers();
    }

    public void addBook(Book book) {
        books.add(book);
        fileHandler.saveBooks(books);
        System.out.println("Book added successfully. - Library.java:22");
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available. - Library.java:27");
            return;
        }
        books.forEach(System.out::println);
    }

    public void registerMember(Member member) {
        members.add(member);
        fileHandler.saveMembers(members);
        System.out.println("Member registered successfully. - Library.java:36");
    }

    public Book findBookByIsbn(String isbn) {
        return books.stream()
                .filter(b -> b.getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
    }

    public Member findMemberById(String id) {
        return members.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void borrowBook(String isbn, String memberId) {
        Book book = findBookByIsbn(isbn);
        Member member = findMemberById(memberId);

        if (book == null || member == null || !book.isAvailable()) {
            System.out.println("Borrow operation failed. - Library.java:58");
            return;
        }

        book.setAvailable(false);
        book.setBorrowedBy(memberId);
        book.setDueDate(LocalDate.now().plusWeeks(2));
        member.borrowBook(isbn);

        fileHandler.saveBooks(books);
        fileHandler.saveMembers(members);

        System.out.println("Book borrowed successfully. - Library.java:70");
        System.out.println("Due date: - Library.java:71" + book.getDueDate());
    }

    public void showStatistics() {
        long available = books.stream().filter(Book::isAvailable).count();
        System.out.println("Total Books: - Library.java:76" + books.size());
        System.out.println("Available Books: - Library.java:77" + available);
        System.out.println("Borrowed Books: - Library.java:78" + (books.size() - available));
        System.out.println("Registered Members: - Library.java:79" + members.size());
    }
}
