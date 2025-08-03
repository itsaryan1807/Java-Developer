package Java_Programs.Chpt_7;

public class Prblm_3 {
    static void pattern2 (int n){
        for(int i = n;i > 0;i--){
            for(int j=0;j < i;j++){
                System.out.print("*");
            }
            System.out.print("\n");
        }
    }
    public static void main(String[] args) {
        pattern2(5);
    }
}