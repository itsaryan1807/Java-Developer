package Java_Programs.Chpt_7;

public class Prblm_Nine {
    static float tempMeth(float n){
        float m = (n * 9/5) + 32;
        return m;
    }
    public static void main(String[] args) {
        float result = tempMeth(24);
        System.out.println(result);
    }
}
