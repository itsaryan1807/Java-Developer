package Java_Programs.Chpt_12;

class Calculator1{
    public void calculate(int a , int b){
        System.out.println("Your result is : "+ (a+b));
    }
}

class ScCalculator1{
    public void calculate(int a , int b){
        System.out.println("Your result is : "+ Math.sin(a+b));
    }
}

class HyCalculator1{
    public void calculate(int a , int b){
        System.out.println("Your result is : "+ Math.sin(a+b));
        System.out.println("Your result is : "+ (a+b));
    }
}
public class PrbbmOne {
    public static void main(String[] args) {
        System.out.println("I am main method!!");
    }
}
