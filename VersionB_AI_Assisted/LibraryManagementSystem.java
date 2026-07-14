import java.util.ArrayList;

/**
 * Custom exception for unavailable books.
 */
class BookUnavailableException extends Exception {

    public BookUnavailableException(String message) {
        super(message);
    }
}

/**
 * Represents a book in the library.
 */
class Book {

    private String title;
    private String author;
    private int copies;

    public Book(String title, String author, int copies) {
        this.title = title;
        this.author = author;
        this.copies = copies;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getCopies() {
        return copies;
    }

    public void borrowBook() throws BookUnavailableException {

        if (copies <= 0) {
            throw new BookUnavailableException("Book is not available.");
        }

        copies--;
    }

    public void returnBook() {
        copies++;
    }
}

/**
 * Represents a library member.
 */
class Member {

    private String name;

    public Member(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

/**
 * Library Management System.
 */
public class LibraryManagementSystem {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    public void addBook(Book book) {

        books.add(book);

        System.out.println(book.getTitle() + " added successfully.");
    }

    public void registerMember(Member member) {

        members.add(member);

        System.out.println(member.getName() + " registered successfully.");
    }

    public void displayBooks() {

        System.out.println("\n===== Library Books =====");

        for (Book book : books) {

            System.out.println(
                    "Title : " + book.getTitle() +
                    " | Author : " + book.getAuthor() +
                    " | Copies : " + book.getCopies());

        }
    }

    public Book searchBook(String title) {

        for (Book book : books) {

            if (book.getTitle().equalsIgnoreCase(title)) {

                return book;
            }
        }

        return null;
    }

    public void borrowBook(String title) {

        Book book = searchBook(title);

        if (book == null) {

            System.out.println("\nBook not found.");

            return;
        }

        try {

            book.borrowBook();

            System.out.println("\nBook borrowed successfully.");

        } catch (BookUnavailableException e) {

            System.out.println("\n" + e.getMessage());
        }
    }

    public void returnBook(String title) {

        Book book = searchBook(title);

        if (book != null) {

            book.returnBook();

            System.out.println("\nBook returned successfully.");

        } else {

            System.out.println("\nBook not found.");
        }
    }

    public static void main(String[] args) {

        LibraryManagementSystem library = new LibraryManagementSystem();

        Book b1 = new Book("The Alchemist", "Paulo Coelho", 3);
        Book b2 = new Book("The Hobbit", "J.R.R. Tolkien", 2);

        Member m1 = new Member("Nosali");

        library.addBook(b1);
        library.addBook(b2);

        library.registerMember(m1);

        library.displayBooks();

        library.borrowBook("The Alchemist");

        library.returnBook("The Alchemist");

        library.searchBook("The Hobbit");

        System.out.println("\nSearch Result:");

        Book book = library.searchBook("The Hobbit");

        if (book != null) {

            System.out.println("Title : " + book.getTitle());
            System.out.println("Author : " + book.getAuthor());
            System.out.println("Copies : " + book.getCopies());

        } else {

            System.out.println("Book not found.");
        }

        library.displayBooks();
    }
}