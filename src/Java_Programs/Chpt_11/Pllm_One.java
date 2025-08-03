package Java_Programs.Chpt_11;

abstract class Pen{
    public abstract void write();
    public abstract void refill();
} 
class Trimax extends Pen {
    public void write(){
        System.out.println("Write by pen...");
    }
    public void refill(){
        System.out.println("Refill your pen");
    }
    public void changeNib(){
        System.out.println("Change the Nib");
    }
}
public class Pllm_One {
    public static void main(String[] args) {
        Trimax obj = new Trimax();
        obj.write();
        obj.refill();
        obj.changeNib();
    }
}