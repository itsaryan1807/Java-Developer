package Java_Guru.Phase_2.Lesson_9;

class Laptop_2 {
    static String brandName;
    String model;
    int price;
    static {
        brandName = "Lenovo";
    }
    static void showBrand(){
        System.out.println("Brand Name : " + brandName);
    }
    void showDetails(){
        System.out.println("Model: " + this.model);
        System.out.println("Price: " + this.price);
    }
}
public class Ls9_task4 {
    public static void main(String[] args) {
        Laptop_2 laptop = new Laptop_2();
        laptop.model = "Legion 5";
        laptop.price = 12500;

        Laptop_2.showBrand();
        laptop.showDetails();

    }
}
