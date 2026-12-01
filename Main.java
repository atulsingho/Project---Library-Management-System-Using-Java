package OOP_Project;

import java.util.Scanner;
import java.util.NoSuchElementException;
import java.time.LocalDate;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {

        try {
            int choice;

            do {
                displayMenu();

                choice = readInt("Enter your choice: ");

                switch (choice) {

                    case 1:
                        addBook();
                        break;

                    case 2:
                        library.displayAllBooks();
                        break;

                    case 3:
                        searchBook();
                        break;

                    case 4:
                        updateBook();
                        break;

                    case 5:
                        removeBook();
                        break;

                    case 6:
                        addMember();
                        break;

                    case 7:
                        library.displayAllMembers();
                        break;

                    case 8:
                        removeMember();
                        break;

                    case 9:
                        issueBook();
                        break;

                    case 10:
                        returnBook();
                        break;

                    case 11:
                        library.displayAllTransactions();
                        break;

                    case 12:
                        library.displayStatistics();
                        break;

                    case 0:
                        System.out.println("Thank you for using the Library Management System!");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } while (choice != 0);

        } catch (NoSuchElementException e) {
            System.out.println("\nInput ended. Exiting.");
        } finally {
            scanner.close();
        }
    }

    private static void displayMenu() {

        System.out.println("\n==========================================");
        System.out.println("       LIBRARY MANAGEMENT SYSTEM");
        System.out.println("==========================================");

        System.out.println("1.  Add Book");
        System.out.println("2.  Display All Books");
        System.out.println("3.  Search Book");
        System.out.println("4.  Update Book");
        System.out.println("5.  Remove Book");
        System.out.println("6.  Register Member");
        System.out.println("7.  Display All Members");
        System.out.println("8.  Remove Member");
        System.out.println("9.  Issue Book");
        System.out.println("10. Return Book");
        System.out.println("11. Transaction History");
        System.out.println("12. Library Statistics");
        System.out.println("0.  Exit");

        System.out.println("==========================================");
    }

    private static int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    private static String readString(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static void addBook() {

        System.out.println("\n--- ADD BOOK ---");

        String id = readString("Book ID: ");
        String title = readString("Book Title: ");
        String author = readString("Author: ");
        String category = readString("Category: ");

        if (id.isEmpty() || title.isEmpty()
                || author.isEmpty() || category.isEmpty()) {
            System.out.println("All fields are required!");
            return;
        }

        library.addBook(new Book(id, title, author, category));
    }

    private static void searchBook() {

        String keyword = readString("Enter Book ID, Title or Author: ");
        library.searchBook(keyword);
    }

    private static void updateBook() {

        System.out.println("\n--- UPDATE BOOK ---");

        String id = readString("Enter Book ID: ");
        String title = readString("New Title: ");
        String author = readString("New Author: ");
        String category = readString("New Category: ");

        if (title.isEmpty() || author.isEmpty() || category.isEmpty()) {
            System.out.println("All fields are required!");
            return;
        }

        library.updateBook(id, title, author, category);
    }

    private static void removeBook() {

        String id = readString("Enter Book ID to remove: ");
        library.removeBook(id);
    }

    private static void addMember() {

        System.out.println("\n--- REGISTER MEMBER ---");

        String id = readString("Member ID: ");
        String name = readString("Member Name: ");
        String phone = readString("Phone Number: ");
        String email = readString("Email: ");

        if (id.isEmpty() || name.isEmpty()
                || phone.isEmpty() || email.isEmpty()) {
            System.out.println("All fields are required!");
            return;
        }

        Member member = new Member(
                id, name, phone, email, LocalDate.now().toString()
        );

        library.addMember(member);
    }

    private static void removeMember() {

        String id = readString("Enter Member ID to remove: ");
        library.removeMember(id);
    }

    private static void issueBook() {

        System.out.println("\n--- ISSUE BOOK ---");

        String bookId = readString("Enter Book ID: ");
        String memberId = readString("Enter Member ID: ");

        library.issueBook(bookId, memberId);
    }

    private static void returnBook() {

        System.out.println("\n--- RETURN BOOK ---");

        String bookId = readString("Enter Book ID: ");
        String memberId = readString("Enter Member ID: ");

        library.returnBook(bookId, memberId);
    }
}
