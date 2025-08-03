public class Prblm_Seven {
    static void pattern3(int n){
        if(n > 0){
            pattern3(n - 1);
            for(int i = 0;i < n; i++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        pattern3(4);
    }
}
