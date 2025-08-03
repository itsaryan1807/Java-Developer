package Java_Programs.Chpt_7;

public class Prblm_one {
    static void MultiplicationTable (int n){
        for(int i = 1;i <= 10;i++){
            System.out.println(n + " * " + i + " = " + (n * i));
        }
    }
    public static void main(String[] args) {
        MultiplicationTable( 9);
        
    }
}
