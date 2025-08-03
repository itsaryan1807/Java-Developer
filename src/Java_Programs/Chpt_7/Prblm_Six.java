package Java_Programs.Chpt_7;

public class Prblm_Six {
    static int avgMeth(int a, int... arr){
        int result = a;
        for(int b : arr){
            result += b;  
        }
        result = result / (arr.length + 1);
        return result;
    }
    public static void main(String[] args) {
        float avg = avgMeth(5, 7, 9, 10, 11);
        System.out.println(avg);
    }
}
