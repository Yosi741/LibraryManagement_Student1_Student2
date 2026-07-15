public class member {
    private String name;
    private String email;
    private String phoneNumber;
    private int borrowedBooks;


    public void printMemberDetails() {
        System.out.println("Member Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Borrowed Books: " + borrowedBooks);
    }

    public void borrowBook() {
        borrowedBooks++;
    }
    public void returnBook() {
        if (borrowedBooks > 0) {
            borrowedBooks--;
        } else {
            System.out.println("No borrowed books to return.");
        }
    }
}
