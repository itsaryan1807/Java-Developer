package Java_Programs.Chpt_11;

class Monkey1 {
    public void jump(){
        System.out.println("Jumping..");
    }
    public void bite(){
        System.out.println("Biting..");
    }
}
interface BasicAnimal1 {
    public void eat();
    public void sleep();
}
class Human extends Monkey1 implements BasicAnimal1 {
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
public class Pllm_Two {
    public static void main(String[] args) {
        Human myobj = new Human();
        myobj.jump();
        myobj.bite();
        myobj.eat();
        myobj.sleep();
        myobj.speak();
    }
}
