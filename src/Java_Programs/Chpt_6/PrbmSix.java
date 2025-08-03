package Java_Programs.Chpt_6;

public class PrbmSix {
    public static void main(String[] args) {
        int[] arr = {11, 54, 65, 23, 38};
        int n = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
            n = Math.max(n,arr[i]);
        }
        System.out.println("The largest element in the array : " +n);
    }
}
