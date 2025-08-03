package Java_Programs.Chpt_8;

public class ViceCity {
    public void hit(){
        System.out.println("Hitting...");
    }
    public void run(){
        System.out.println("Running...");
    }
    public void walk(){
        System.out.println("Walking...");
    }
    public static void main(String[] args) {
        ViceCity player = new ViceCity();
        player.hit();
        player.run();
        player.walk();
    }
}
