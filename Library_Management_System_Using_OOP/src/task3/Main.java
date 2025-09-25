package task3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Library Management Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add User");
            System.out.println("3. Show Available Books");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Show User's Borrowed Books");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(title, author));
                    break;

                case 2:
                    System.out.print("Enter user name: ");
                    String userName = sc.nextLine();
                    library.addUser(new User(userName));
                    break;

                case 3:
                    library.showAvailableBooks();
                    break;

                case 4:
                    System.out.print("Enter user name: ");
                    String uname = sc.nextLine();
                    User u = library.findUser(uname);
                    if (u == null) {
                        System.out.println("User not found!");
                        break;
                    }
                    System.out.print("Enter book title to issue: ");
                    String issueTitle = sc.nextLine();
                    library.issueBook(issueTitle, u);
                    break;

                case 5:
                    System.out.print("Enter user name: ");
                    String uname2 = sc.nextLine();
                    User u2 = library.findUser(uname2);
                    if (u2 == null) {
                        System.out.println("User not found!");
                        break;
                    }
                    System.out.print("Enter book title to return: ");
                    String returnTitle = sc.nextLine();
                    library.returnBook(returnTitle, u2);
                    break;

                case 6:
                    System.out.print("Enter user name: ");
                    String uname3 = sc.nextLine();
                    User u3 = library.findUser(uname3);
                    if (u3 != null) {
                        u3.showBorrowedBooks();
                    } else {
                        System.out.println("User not found!");
                    }
                    break;

                case 7:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
