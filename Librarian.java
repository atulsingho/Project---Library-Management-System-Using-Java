package OOP_Project;

public class Librarian extends Person {
    private static final long serialVersionUID = 1L;

    private String employeeId;

    public Librarian(String id, String name, String phone,
                     String email, String employeeId) {
        super(id, name, phone, email);
        this.employeeId = employeeId;
    }

    @Override
    public void displayDetails() {
        System.out.println("Librarian ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Employee ID: " + employeeId);
    }
}
