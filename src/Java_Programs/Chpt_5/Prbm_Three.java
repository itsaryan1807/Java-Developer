package Java_Programs.Chpt_5;

public class Prbm_Three {
     public static void main(String[] args) {
       int n = 5;
       int factorial = 1;
       for (int i = 1; i <= n; i++){
        factorial *= i;
       } 
       System.out.println(factorial);
     }
}
