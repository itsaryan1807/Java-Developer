package Java_Guru.Phase_2.Lesson_9;

class Mobile {
    String brand;
    double price;

    public Mobile(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    public void show() {
        System.out.println("Brand: " + this.brand);
        System.out.println("Price: " + this.price);
    }
}

public class Ls9_task3 {
    public static void main(String[] args) {
        Mobile mobile1 = new Mobile("Apple", 999.99);
        mobile1.show();

        Mobile mobile2 = new Mobile("Samsung", 799.99);
        mobile2.show();
    }
}
