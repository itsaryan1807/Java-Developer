package Java_Guru.Phase_2.Lesson_9;

class Laptop {
    String brand;
    int price;

    public Laptop(){
        System.out.println("Default Constructor");
    }
    public Laptop(String Brand, int Price){
        this.brand = Brand;
        this.price = Price;
    }
}

public class Ls9_task2 {
    public static void main(String[] args) {
        Laptop lp = new Laptop("Lenovo Legion", 125000);

        System.out.println("Laptop Brand: " + lp.brand);
        System.out.println("Laptop Price: " + lp.price);
    }
}
