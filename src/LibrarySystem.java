import java.util.Scanner;

public class LibrarySystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        library.addBook(
                new Book(
                        "101",
                        "Effective Java",
                        "Joshua Bloch",
                        "Programming"));

        library.addBook(
                new Book(
                        "102",
                        "Clean Code",
                        "Robert Martin",
                        "Programming"));

        library.addBook(
                new Book(
                        "103",
                        "Algorithms",
                        "Thomas Cormen",
                        "Computer Science"));

        int choice;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Book");
            System.out.println("2. Register Member");
            System.out.println("3. Display All Books");
            System.out.println("4. Display Available Books");
            System.out.println("5. Search Books");
            System.out.println("6. Borrow Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Genre: ");
                    String genre = sc.nextLine();

                    library.addBook(
                            new Book(
                                    isbn,
                                    title,
                                    author,
                                    genre));

                    System.out.println("Book Added Successfully.");
                    break;

                case 2:

                    System.out.print("Member ID: ");
                    String memberId = sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Contact: ");
                    String contact = sc.nextLine();

                    library.addMember(
                            new Member(
                                    memberId,
                                    name,
                                    contact));

                    System.out.println("Member Registered.");
                    break;

                case 3:

                    library.displayAllBooks();
                    break;

                case 4:

                    library.displayAvailableBooks();
                    break;

                case 5:

                    System.out.print("Enter Keyword: ");
                    String keyword = sc.nextLine();

                    library.searchBooks(keyword);
                    break;

                case 6:

                    System.out.print("Member ID: ");
                    memberId = sc.nextLine();

                    System.out.print("Book ISBN: ");
                    isbn = sc.nextLine();

                    library.borrowBook(memberId, isbn);
                    break;

                case 7:

                    System.out.print("Member ID: ");
                    memberId = sc.nextLine();

                    System.out.print("Book ISBN: ");
                    isbn = sc.nextLine();

                    library.returnBook(memberId, isbn);
                    break;

                case 8:

                    System.out.println("Thank You.");
                    break;

                default:

                    System.out.println("Invalid Choice.");
            }

        } while (choice != 8);

        sc.close();
    }
}