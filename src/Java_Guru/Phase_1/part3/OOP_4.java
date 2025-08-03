package Java_Guru.Phase_1.part3;
class Mobile{
    String brand;
    int price;

    public void call(){
        System.out.println("Phone is Calling...");
    }
}
public class OOP_4 {
    public static void main(String[] args) {
        Mobile mob = new Mobile();
        mob.brand = "Iphone 13 pro";
        mob.price = 12500;
        mob.call();
        System.out.println(mob.brand);
        System.out.println(mob.price);
    }
}
