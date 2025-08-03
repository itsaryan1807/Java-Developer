package Java_Programs.Chpt_11;

class Monkey {
    public void jump(){
        System.out.println("Jumping..");
    }
    public void bite(){
        System.out.println("Biting..");
    }
}
interface BasicAnimal {
    public void eat();
    public void sleep();
}
class Human1 extends Monkey implements BasicAnimal {
    public void speak(){
        System.out.println("Speakk");
    }
    public void eat(){
        System.out.println("Eating..");
    }
    public void sleep(){
        System.out.println("Sleeping..");
    }
}
public class Pllm_Four {
    public static void main(String[] args) {
        Monkey obj = new Human1();
        obj.jump();
        obj.bite();
        BasicAnimal myobj = new Human1();
        myobj.eat();
        myobj.sleep();
    }
}
