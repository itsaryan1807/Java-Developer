package Java_Programs.Chpt_11;

interface Bicycle {
    public void applybrake(int decrement);
    public void speedUp(int increment);
}
class Ranger implements Bicycle {
    int speed = 10;
    @Override
    public void applybrake(int decrement) {
        speed = speed - decrement;
    }
    @Override
    public void speedUp(int increment) {
        speed = speed + increment;
    }
    public int getSpeed() {
        return speed;
    }
}
public class Pr_interfaces {
    public static void main(String[] args) {
        Ranger rg = new Ranger();
        rg.applybrake(8);
        System.out.println("Speed after applying brake: " + rg.getSpeed());
        rg.speedUp(5);
        System.out.println("Speed after speeding up: " + rg.getSpeed());
    }
}
