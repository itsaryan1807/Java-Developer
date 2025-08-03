package Java_Guru.Phase_1.part3;

class Vehicle{
    int speed = 200;
    String fuel = "Diesel";
}
class Car extends Vehicle{
    String brand = "Mustang";
}
public class OOP_10{
    public static void main(String[] args) {
        Car vh = new Car();

        System.out.println(vh.speed);
        System.out.println(vh.fuel);
        System.out.println(vh.brand);
    }
}
