package Java_Guru.Phase_1.part2;

public class Tsk_6 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
            if(arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println(min);
        System.out.println(max);
    }
}
