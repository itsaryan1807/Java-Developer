package Java_Programs.Chpt_7;

public class Prbmfour {
    static int SumRec(int n) {
        if (n == 1) { // Base case
            return 1;
        }
        return n + SumRec(n - 1); // Recursive call
    }

    public static void main(String[] args) {
        int c = SumRec(4); // Calls SumRec with n = 4
        System.out.println(c); // Expected output: 10
    }
}
