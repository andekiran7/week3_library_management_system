package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nLibrary Management System - Main.java:11");
            System.out.println("1. Add Book - Main.java:12");
            System.out.println("2. Display All Books - Main.java:13");
            System.out.println("3. Register Member - Main.java:14");
            System.out.println("4. Borrow Book - Main.java:15");
            System.out.println("5. Show Statistics - Main.java:16");
            System.out.println("6. Exit - Main.java:17");
            System.out.print("Choose an option: - Main.java:18");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ISBN: - Main.java:25");
                    String isbn = scanner.nextLine();
                    System.out.print("Enter Title: - Main.java:27");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author: - Main.java:29");
                    String author = scanner.nextLine();
                    library.addBook(new Book(isbn, title, author));
                    break;
                case 2:
                    library.displayAllBooks();
                    break;
                case 3:
                    System.out.print("Enter Member ID: - Main.java:37");
                    String id = scanner.nextLine();
                    System.out.print("Enter Name: - Main.java:39");
                    String name = scanner.nextLine();
                    System.out.print("Enter Email: - Main.java:41");
                    String email = scanner.nextLine();
                    library.registerMember(new Member(id, name, email));
                    break;
                case 4:
                    System.out.print("Enter ISBN: - Main.java:46");
                    String borrowIsbn = scanner.nextLine();
                    System.out.print("Enter Member ID: - Main.java:48");
                    String memberId = scanner.nextLine();
                    library.borrowBook(borrowIsbn, memberId);
                    break;
                case 5:
                    library.showStatistics();
                    break;
                case 6:
                    System.out.println("Exiting... - Main.java:56");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again. - Main.java:60");
            }
        }
    }
}
