package Java_Guru.Phase_1.part3;

class Vehicle_2{
    void run(){
        System.out.println("The vehicles run in speed");
    }
}

class Car_2 extends Vehicle_2{
    @Override
    void run() {
        System.out.println("Car_1 is Toyota");
    }
}
public class OOP_14 {
    public static void main(String[] args) {
        Vehicle_2 veh = new Vehicle_2();
        veh.run();

        Car_2 car = new Car_2();
        car.run();
    }
}
