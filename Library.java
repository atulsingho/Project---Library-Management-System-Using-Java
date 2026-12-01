package OOP_Project;

import java.io.*;
import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<Transaction> transactions;

    private static final String DATA_DIR = "data";

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
        transactions = new ArrayList<>();

        loadData();
    }

    // Book Management

    public void addBook(Book book) {
        if (findBook(book.getId()) != null) {
            System.out.println("Book ID already exists!");
            return;
        }

        books.add(book);
        saveData();
        System.out.println("Book added successfully!");
    }

    public void removeBook(String id) {
        Book book = findBook(id);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Cannot remove a borrowed book!");
            return;
        }

        books.remove(book);
        saveData();
        System.out.println("Book removed successfully!");
    }

    public void updateBook(String id, String title,
                           String author, String category) {
        Book book = findBook(id);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        book.setTitle(title);
        book.setAuthor(author);
        book.setCategory(category);

        saveData();
        System.out.println("Book updated successfully!");
    }

    public Book findBook(String id) {
        for (Book book : books) {
            if (book.getId().equalsIgnoreCase(id)) {
                return book;
            }
        }

        return null;
    }

    public void searchBook(String keyword) {
        boolean found = false;

        for (Book book : books) {
            if (book.getId().equalsIgnoreCase(keyword)
                    || book.getTitle().toLowerCase().contains(keyword.toLowerCase())
                    || book.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {

                book.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching books found!");
        }
    }

public void displayAllBooks() {

    System.out.println("\n");
    System.out.println("==========================================================================");
    System.out.println("                         LIBRARY BOOK COLLECTION");
    System.out.println("==========================================================================");

    if (books == null || books.isEmpty()) {
        System.out.println("                     No books available in the library.");
        System.out.println("==========================================================================");
        return;
    }

    System.out.printf("%-5s %-12s %-30s %-20s %-15s%n",
            "No.", "Book ID", "Title", "Author", "Status");

    System.out.println("--------------------------------------------------------------------------");

    int count = 1;

    for (Book book : books) {

        System.out.printf("%-5d %-12s %-30.30s %-20.20s %-15s%n",
                count++,
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.isAvailable() ? "Available" : "Borrowed");
    }

    System.out.println("--------------------------------------------------------------------------");

    System.out.printf("Total Books: %d%n", books.size());

    System.out.println("==========================================================================");
}

    // Member Management

    public void addMember(Member member) {
        if (findMember(member.getId()) != null) {
            System.out.println("Member ID already exists!");
            return;
        }

        members.add(member);
        saveData();
        System.out.println("Member registered successfully!");
    }

    public void removeMember(String id) {
        Member member = findMember(id);

        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        for (Transaction transaction : transactions) {
            if (transaction.getMemberId().equalsIgnoreCase(id)
                    && !transaction.isReturned()) {
                System.out.println("Member has unreturned books!");
                return;
            }
        }

        members.remove(member);
        saveData();
        System.out.println("Member removed successfully!");
    }

    public Member findMember(String id) {
        for (Member member : members) {
            if (member.getId().equalsIgnoreCase(id)) {
                return member;
            }
        }

        return null;
    }

    public void displayAllMembers() {
        if (members.isEmpty()) {
            System.out.println("No members registered!");
            return;
        }

        for (Member member : members) {
            System.out.println("--------------------------------");
            member.displayDetails();
        }
    }

    // Borrowing Management

    public void issueBook(String bookId, String memberId) {

        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is already borrowed!");
            return;
        }

        book.setAvailable(false);

        String transactionId = "TXN" + System.currentTimeMillis();

        Transaction transaction =
                new Transaction(transactionId, bookId, memberId);

        transactions.add(transaction);

        saveData();

        System.out.println("Book issued successfully!");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Due Date: 14 days from today");
    }

    // Return Management

    public void returnBook(String bookId, String memberId) {

        for (Transaction transaction : transactions) {

            if (transaction.getBookId().equalsIgnoreCase(bookId)
                    && transaction.getMemberId().equalsIgnoreCase(memberId)
                    && !transaction.isReturned()) {

                Book book = findBook(bookId);

                transaction.completeReturn();

                if (book != null) {
                    book.setAvailable(true);
                }

                saveData();

                System.out.println("Book returned successfully!");
                transaction.displayDetails();

                return;
            }
        }

        System.out.println("No active borrowing record found!");
    }

    // Transaction Management

    public void displayAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available!");
            return;
        }

        for (Transaction transaction : transactions) {
            transaction.displayDetails();
        }
    }

    // Statistics

    public void displayStatistics() {

        int totalBooks = books.size();
        int availableBooks = 0;
        int borrowedBooks = 0;

        for (Book book : books) {
            if (book.isAvailable()) {
                availableBooks++;
            } else {
                borrowedBooks++;
            }
        }

        System.out.println("\n========== LIBRARY STATISTICS ==========");
        System.out.println("Total Books: " + totalBooks);
        System.out.println("Available Books: " + availableBooks);
        System.out.println("Borrowed Books: " + borrowedBooks);
        System.out.println("Total Members: " + members.size());
        System.out.println("Total Transactions: " + transactions.size());
        System.out.println("========================================");
    }

    // File Handling

    private void saveData() {

        File directory = new File(DATA_DIR);

        if (!directory.exists()) {
            directory.mkdirs();
        }

        saveObject("books.dat", books);
        saveObject("members.dat", members);
        saveObject("transactions.dat", transactions);
    }

    private void saveObject(String filename, Object object) {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(DATA_DIR + "/" + filename))) {

            output.writeObject(object);

        } catch (IOException e) {
            System.out.println("Error saving " + filename + ": " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadData() {

        books = loadObject("books.dat");
        members = loadObject("members.dat");
        transactions = loadObject("transactions.dat");
    }

    @SuppressWarnings("unchecked")
    private <T> ArrayList<T> loadObject(String filename) {

        File file = new File(DATA_DIR + "/" + filename);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(new FileInputStream(file))) {

            return (ArrayList<T>) input.readObject();

        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            System.out.println("Error loading " + filename + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
