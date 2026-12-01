package OOP_Project;

import java.io.Serializable;
import java.time.LocalDate;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    private String transactionId;
    private String bookId;
    private String memberId;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fine;
    private boolean returned;

    public Transaction(String transactionId, String bookId, String memberId) {
        this.transactionId = transactionId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = LocalDate.now();
        this.dueDate = issueDate.plusDays(14);
        this.returned = false;
        this.fine = 0.0;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public boolean isReturned() {
        return returned;
    }

    public void completeReturn() {
        returnDate = LocalDate.now();
        returned = true;

        long lateDays = Math.max(
                0, java.time.temporal.ChronoUnit.DAYS.between(
                        dueDate, returnDate));

        fine = lateDays * 5.0;
    }

    public void displayDetails() {
        System.out.println("--------------------------------");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Book ID: " + bookId);
        System.out.println("Member ID: " + memberId);
        System.out.println("Issue Date: " + issueDate);
        System.out.println("Due Date: " + dueDate);
        System.out.println("Return Date: " +
                (returnDate == null ? "Not returned" : returnDate));
        System.out.println("Fine: Tk. " + fine);
        System.out.println("Status: " +
                (returned ? "Returned" : "Borrowed"));
    }
}
