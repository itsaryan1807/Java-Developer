package Java_Programs.Chpt_7;

public class Prblm_Two {
    static void pattern1 (int n){
        for(int i = 0;i < n;i++){
            for(int j=0;j < i+1;j++){
                System.out.print("*");
            }
            System.out.print("\n");
        }
    }
    public static void main(String[] args) {
        pattern1(5);
    }
}
