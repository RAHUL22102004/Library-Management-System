import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public Book findBook(String isbn) {

        for (Book book : books) {

            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }

        return null;
    }

    public Member findMember(String memberId) {

        for (Member member : members) {

            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }

        return null;
    }

    public void displayAllBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            book.displayBook();
        }
    }

    public void displayAvailableBooks() {

        boolean found = false;

        for (Book book : books) {

            if (book.isAvailable()) {
                book.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available books.");
        }
    }

    public void searchBooks(String keyword) {

        keyword = keyword.toLowerCase();

        boolean found = false;

        for (Book book : books) {

            if (book.getTitle().toLowerCase().contains(keyword)
                    || book.getAuthor().toLowerCase().contains(keyword)
                    || book.getGenre().toLowerCase().contains(keyword)) {

                book.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching books found.");
        }
    }

    public void borrowBook(String memberId,
                           String isbn) {

        Member member = findMember(memberId);
        Book book = findBook(isbn);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (member.borrowBook(book)) {

            System.out.println("Book borrowed successfully.");
            System.out.println("Member : "
                    + member.getName());

            System.out.println("Book   : "
                    + book.getTitle());

        } else {
            System.out.println("Book already borrowed.");
        }
    }

    public void returnBook(String memberId,
                           String isbn) {

        Member member = findMember(memberId);
        Book book = findBook(isbn);

        if (member == null || book == null) {
            System.out.println("Invalid details.");
            return;
        }

        if (member.returnBook(book)) {
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Book not borrowed by member.");
        }
    }
}