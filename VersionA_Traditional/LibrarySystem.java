import java.util.ArrayList;

class Book {

    String title;
    String author;
    int copies;

    Book(String title, String author, int copies) {
        this.title = title;
        this.author = author;
        this.copies = copies;
    }
}

class Member {

    String name;

    Member(String name) {
        this.name = name;
    }
}

public class LibrarySystem {

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Member> members = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
        System.out.println(book.title + " added to the library.");
    }

    void registerMember(Member member) {
        members.add(member);
        System.out.println(member.name + " registered successfully.");
    }

    void displayBooks() {

        System.out.println("\n----- Library Books -----");

        for (Book book : books) {
            System.out.println(book.title + " | " + book.author + " | Copies: " + book.copies);
        }
    }

    void searchBook(String title) {

        boolean found = false;

        for (Book book : books) {

            if (book.title.equalsIgnoreCase(title)) {

                System.out.println("\nBook Found");
                System.out.println("Title  : " + book.title);
                System.out.println("Author : " + book.author);
                System.out.println("Copies : " + book.copies);

                found = true;
            }
        }

        if (!found) {
            System.out.println("\nBook Not Found");
        }
    }

    void borrowBook(String title) {

        for (Book book : books) {

            if (book.title.equalsIgnoreCase(title)) {

                if (book.copies > 0) {

                    book.copies--;

                    System.out.println("\nBook Borrowed Successfully");
                    System.out.println("Remaining Copies: " + book.copies);

                } else {

                    System.out.println("\nSorry! Book is not available.");

                }

                return;
            }
        }

        System.out.println("\nBook Not Found");
    }

    void returnBook(String title) {

        for (Book book : books) {

            if (book.title.equalsIgnoreCase(title)) {

                book.copies++;

                System.out.println("\nBook Returned Successfully");
                System.out.println("Available Copies: " + book.copies);

                return;
            }
        }

        System.out.println("\nBook Not Found");
    }

    public static void main(String[] args) {

        LibrarySystem library = new LibrarySystem();

        Book b1 = new Book("Sherlock Holmes", "Arthur Conan Doyle", 2);
        Book b2 = new Book("Harry Potter", "J.K. Rowling", 1);

        library.addBook(b1);
        library.addBook(b2);

        Member m1 = new Member("Nosali");
        library.registerMember(m1);

        library.displayBooks();

        library.searchBook("Sherlock Holmes");

        library.borrowBook("Sherlock Holmes");

        library.returnBook("Sherlock Holmes");

        library.displayBooks();
    }
}