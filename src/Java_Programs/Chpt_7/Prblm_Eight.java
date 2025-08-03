package Java_Programs.Chpt_7;

public class Prblm_Eight {
    static void pattern3(int n){
        if(n > 0){
            for(int i = 0;i < n; i++){
                System.out.print("*");
            }
            System.out.println();
            pattern3(n - 1);
        }
    }
    public static void main(String[] args) {
        pattern3(4);
    }
}
