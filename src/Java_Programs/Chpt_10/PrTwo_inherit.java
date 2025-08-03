package Java_Programs.Chpt_10;

class Base {
    public Base(){
        System.out.println("I am base class constructor");
    }
    public Base(int a){
        System.out.println("I am overload Constructor with value a : " + a);
    }
}
class Derived extends Base{
    public Derived(){
        super(0);
        System.out.println("I am derived class constructor");
    }
}
public class PrTwo_inherit {
    public static void main(String[] args) {
        //Base myObj = new Base();
        Derived myObj = new Derived();
    }
}
