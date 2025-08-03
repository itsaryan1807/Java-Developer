package Java_Programs.Chpt_6;

public class PrbmFive {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        System.out.println("The Elements in the array : ");
        for (int i = 0; i < array.length; i++){
            System.out.println(array[i] + " ");
        }
        System.out.println("The elements reverse in the array : ");
        for (int i = array.length - 1; i >= 0; i--){
            System.out.println(array[i]);
        }
    }
}
