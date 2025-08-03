package Java_Guru.Phase_1.part3;

interface Vehicle_3{
    public void start();
}

class Car_3 implements Vehicle_3{
    @Override
    public void start(){
        System.out.println("The car is starting...");
    }
}

class Bike_2 implements Vehicle_3{
    @Override
    public void start() {
        System.out.println("The Bike is starting...");
    }
}

public class OOP_20 {
    public static void main(String[] args) {
        Car_3 car = new Car_3();
        Bike_2 bike = new Bike_2();
        car.start();
        bike.start();
    }
}
