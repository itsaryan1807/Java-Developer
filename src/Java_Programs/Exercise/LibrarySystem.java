package Java_Programs.Exercise;

public class LibrarySystem {
    String[] books;
    int noofbooks;

    public LibrarySystem() {
        this.books = new String[50];
        this.noofbooks = 0;
    }

    public void addBook(String book) {
        this.books[noofbooks] = book;
        noofbooks++;
        System.out.println(book + " has been added!");
    }

    public void showAvailableBooks() {
        for (int i = 0; i < this.books.length; i++) {
            if (books[i] == null) {
                continue;
            }
            System.out.println("Available Books are : " + books[i]);
        }
    }

    public void issueBook(String book) {
        for (int i = 0; i < this.books.length; i++) {
            if (this.books[i] == (book)) {
                System.out.println("The book has been issued!");
                this.books[i] = null;
                return;
            }
        }
        System.out.println("This book does not exist");
    }

    void returnBook(String book) {
        addBook(book);
    }

    public static void main(String[] args) {
        LibrarySystem obj = new LibrarySystem();
        obj.addBook("DevOps");
        obj.addBook("Data Science");
        obj.showAvailableBooks();

        obj.issueBook("DevOps");
        obj.showAvailableBooks();

        obj.returnBook("DevOps");
        obj.showAvailableBooks();
    }

}
