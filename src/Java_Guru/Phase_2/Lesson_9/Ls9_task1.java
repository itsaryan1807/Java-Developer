package Java_Guru.Phase_2.Lesson_9;

class Book {
    String Title;
    String Author;
    int price;

    public Book(String Title, String Author, int price){
        this.Author = Author;
        this.Title = Title;
        this.price = price;
    }

    public void displayDetails(){
        System.out.println("Title : " + Title);
        System.out.println("Author : " + Author);
        System.out.println("Price : " + price);
    }
}
class ls9_task1 {
    public static void main(String[] args) {
        Book bk = new Book("Alchemist", "Paulo Coehlo", 300);
        bk.displayDetails();
    }
}
