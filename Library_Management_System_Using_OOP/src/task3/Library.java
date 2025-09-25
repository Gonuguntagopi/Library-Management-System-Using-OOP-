package task3;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<User> users;

    public Library() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book);
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("User added: " + user.getName());
    }

    public void showAvailableBooks() {
        System.out.println("\nAvailable Books:");
        for (Book b : books) {
            if (!b.isIssued()) {
                System.out.println(" - " + b);
            }
        }
    }

    public User findUser(String name) {
        for (User u : users) {
            if (u.getName().equalsIgnoreCase(name)) {
                return u;
            }
        }
        return null;
    }

    public Book findBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    public boolean issueBook(String title, User user) {
        Book book = findBook(title);
        if (book != null && !book.isIssued()) {
            book.issue();
            user.borrowBook(book);
            System.out.println(user.getName() + " issued " + title);
            return true;
        } else {
            System.out.println("Book not available.");
            return false;
        }
    }

    public boolean returnBook(String title, User user) {
        Book book = findBook(title);
        if (book != null && book.isIssued()) {
            book.returnBook();
            user.returnBook(book);
            System.out.println(user.getName() + " returned " + title);
            return true;
        } else {
            System.out.println("Book not found or not issued.");
            return false;
        }
    }
}
