package Java_Programs.Chpt_14;

public class pr_two {
    public static void main(String[] args) {
        try{
            @SuppressWarnings("unused")
            int a = 666/0;
        }
        catch (IllegalArgumentException e){
            System.out.println("HeHe");
        }
        catch (ArithmeticException e){
            System.out.println("Haha");
        }
    }
}
