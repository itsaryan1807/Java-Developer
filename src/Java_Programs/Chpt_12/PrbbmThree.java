package Java_Programs.Chpt_12;

class Calculator{
    public void calculate(int a , int b){
        System.out.println("Your result is : "+ (a+b));
    }
}

class ScCalculator{
    public void calculate(int a , int b){
        System.out.println("Your result is : "+ Math.sin(a+b));
    }
}

class HyCalculator{
    public void calculate(int a , int b){
        System.out.println("Your result is : "+ Math.sin(a+b));
        System.out.println("Your result is : "+ (a+b));
    }
}
public class PrbbmThree {
    public static void main(String[] args) {
        System.out.println("I am main method!!");
    }
}
