import java.util.ArrayList;

public class Member {

    private String memberId;
    private String name;
    private String contact;
    private ArrayList<Book> borrowedBooks;

    public Member(String memberId, String name, String contact) {
        this.memberId = memberId;
        this.name = name;
        this.contact = contact;
        borrowedBooks = new ArrayList<>();
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public boolean borrowBook(Book book) {

        if (book.isAvailable()) {

            borrowedBooks.add(book);
            book.setAvailable(false);

            return true;
        }

        return false;
    }

    public boolean returnBook(Book book) {

        if (borrowedBooks.contains(book)) {

            borrowedBooks.remove(book);
            book.setAvailable(true);

            return true;
        }

        return false;
    }

    public void displayMember() {

        System.out.println("Member ID : " + memberId);
        System.out.println("Name      : " + name);
        System.out.println("Contact   : " + contact);

        System.out.println("Borrowed Books : "
                + borrowedBooks.size());

        for (Book b : borrowedBooks) {
            System.out.println(" - " + b.getTitle());
        }

        System.out.println("--------------------------------");
    }
}