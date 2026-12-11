package OOP_Project;

public class Member extends Person {
    private static final long serialVersionUID = 1L;

    private String membershipDate;

    public Member(String id, String name, String phone,
                  String email, String membershipDate) {
        super(id, name, phone, email);
        this.membershipDate = membershipDate;
    }

    @Override
    public void displayDetails() {
        System.out.println("Member ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Membership Date: " + membershipDate);
    }
}
