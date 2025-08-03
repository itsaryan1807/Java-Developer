package Java_Programs.Chpt_7;

public class Prblm_Ten {
    static int sumNum(int n){
        int sum = 0;
        for (int i = 1; i <= n; i++){
            sum += i;
        }
        return sum;
    }
    public static void main(String[] args) {
        int sum = sumNum(5);
        System.out.println(sum);
    }
}
