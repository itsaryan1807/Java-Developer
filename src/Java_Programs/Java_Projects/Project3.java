package Java_Programs.Java_Projects;

import java.util.*;

class LibrarySystem {
    private Scanner obj = new Scanner(System.in);
    private ArrayList<String> books = new ArrayList<>();
    private String book;

    public void infoBook(String book) {
        this.book = book;
    }

    public void displayBookDetails() {
        if (book != null) {
            System.out.println("Book: " + book);
        } else {
            System.out.println("No book details available.");
        }
    }

    public void addBook() {
        System.out.println("Enter the book to add : ");
        String newBook = obj.nextLine();
        books.add(newBook);
        System.out.println("Book added successfully."); 
    }

    public void searchBook() {
        System.out.println("Enter the Book to Search: ");
        String searchBook = obj.nextLine();
        boolean found = false;
        for (String book : books) {
            if (book.equalsIgnoreCase(searchBook)) {
                System.out.println("The book found! Book Name: " + book);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Book not found.");
        }
    }

    public void issueBook() {
        System.out.println("Enter the book to issue: ");
        String issueBook = obj.nextLine();
        System.out.println("Enter the name of the person: ");
        String issuedTo = obj.nextLine();
        if (books.contains(issueBook)) {
            books.remove(issueBook);
            System.out.println("The book has been issued to " + issuedTo);
        } else {
            System.out.println("Book not available in the library.");
        }
    }

    public void returnBook() {
        System.out.println("Enter the Book to Return : ");
        String returnBook = obj.nextLine();
        books.add(returnBook);
        System.out.println("The Book has been returned Succesfully!!!");
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No available books in the library.");
        } else {
            System.out.println("Books available in the library:");
            for (String book : books) {
                System.out.println(book);
            }
        }
    }
}

public class Project3 {
    public static void main(String[] args) {
        LibrarySystem library = new LibrarySystem();
        Scanner obj = new Scanner(System.in);

        while (true) {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add a Book");
            System.out.println("2. Search for a Book");
            System.out.println("3. Issue a Book");
            System.out.println("4. Return a Book");
            System.out.println("5. Display Book Details");
            System.out.println("6. Display All Books");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(obj.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 7.");
                continue;
            }

            switch (choice) {
                case 1:
                    library.addBook();
                    break;
                case 2:
                    library.searchBook();
                    break;
                case 3:
                    library.issueBook();
                    break;
                case 4:
                    library.returnBook();
                    break;
                case 5:
                    library.displayBookDetails();
                    break;
                case 6:
                    library.displayAllBooks();
                    break;
                case 7:
                    System.out.println("Exiting the Library Management System. Goodbye!");
                    obj.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please choose a valid option.");
            }
        }
    }
}