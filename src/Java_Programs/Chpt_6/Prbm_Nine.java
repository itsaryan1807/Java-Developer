package Java_Programs.Chpt_6;

public class Prbm_Nine {
    public static void main(String[] args) {
        boolean isSorted = true;
        int[] arr = {1, 3, 5, 6, 7, 9};
        for (int i = 0; i < arr.length - 1;i++){
            if (arr[i] > arr[i + 1]){
                isSorted = false;
                break;
            }
        }
        if (isSorted == true){
            System.out.println("The Array is sorted");
        } else { 
            System.out.println("The array is not sorted");
        }
    }
}
