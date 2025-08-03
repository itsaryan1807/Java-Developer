package Java_Guru.Phase_1.part3;

class Vehicle_1{
    void run(){
        System.out.println("The vehicles run in speed");
    }
}

class Car_1 extends Vehicle_1{
    @Override
    void run() {
        super.run();
        System.out.println("Car_1 is Toyota");
    }
}
public class OOP_13 {
    public static void main(String[] args) {
        Car_1 car = new Car_1();
        car.run();
    }
}
