import java.util.ArrayList;
import java.util.Scanner;

class DigitalLibraryManagement {

    static Scanner sc = new Scanner(System.in);

    // ArrayList to store books
    static ArrayList<String> books = new ArrayList<>();

    // Login credentials
    static String adminUsername = "admin";
    static String adminPassword = "1234";

    public static void main(String[] args) {

        int choice;

        // Default books
        books.add("Java Programming");
        books.add("Python Basics");
        books.add("Data Structures");

        System.out.println("===== DIGITAL LIBRARY MANAGEMENT SYSTEM =====");

        // Login
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        // Validate Login
        if(username.equals(adminUsername) && password.equals(adminPassword)) {

            System.out.println("\nLogin Successful");

            do {

                System.out.println("\n===== MENU =====");
                System.out.println("1. View Books");
                System.out.println("2. Add Book");
                System.out.println("3. Search Book");
                System.out.println("4. Issue Book");
                System.out.println("5. Return Book");
                System.out.println("6. Generate Fine");
                System.out.println("7. Logout");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch(choice) {

                    case 1:
                        viewBooks();
                        break;

                    case 2:
                        addBook();
                        break;

                    case 3:
                        searchBook();
                        break;

                    case 4:
                        issueBook();
                        break;

                    case 5:
                        returnBook();
                        break;

                    case 6:
                        generateFine();
                        break;

                    case 7:
                        System.out.println("Logged Out Successfully");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while(choice != 7);

        } else {

            System.out.println("Invalid Username or Password");
        }

        sc.close();
    }

    // View Books
    static void viewBooks() {

        System.out.println("\n===== BOOK LIST =====");

        if(books.isEmpty()) {
            System.out.println("No books available.");
        } else {

            for(int i = 0; i < books.size(); i++) {
                System.out.println((i + 1) + ". " + books.get(i));
            }
        }
    }

    // Add Book
    static void addBook() {

        System.out.print("Enter Book Name: ");
        String book = sc.nextLine();

        books.add(book);

        System.out.println(book + " added successfully.");
    }

    // Search Book
    static void searchBook() {

        System.out.print("Enter Book Name to Search: ");
        String search = sc.nextLine();

        if(books.contains(search)) {
            System.out.println(search + " is available.");
        } else {
            System.out.println(search + " is not available.");
        }
    }

    // Issue Book
    static void issueBook() {

        System.out.print("Enter Book Name to Issue: ");
        String issue = sc.nextLine();

        if(books.contains(issue)) {

            books.remove(issue);

            System.out.println(issue + " issued successfully.");
        } else {

            System.out.println("Book not available.");
        }
    }

    // Return Book
    static void returnBook() {

        System.out.print("Enter Book Name to Return: ");
        String book = sc.nextLine();

        books.add(book);

        System.out.println(book + " returned successfully.");
    }

    // Generate Fine
    static void generateFine() {

        System.out.print("Enter Number of Late Days: ");
        int days = sc.nextInt();

        int fine = days * 5;

        System.out.println("Fine Amount = Rs." + fine);
    }
}