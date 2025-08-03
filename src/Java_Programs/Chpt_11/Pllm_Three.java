package Java_Programs.Chpt_11;

abstract class Telephone {
    public abstract void ring();
    public abstract void lift();
    public abstract void disconnect();
}
class SmartPhone extends Telephone{
    public void camera(){
        System.out.println("Taking Snap");
    }
    public void ring() {
        System.out.println("Ringing..");
    }
    public void lift() {
        System.out.println("Lifting the phone..");
    }
    public void disconnect() {
        System.out.println("Disconnect the phone");
    }
}
public class Pllm_Three {
    public static void main(String[] args) {
        Telephone tp = new SmartPhone();
        tp.ring();
    }
}
