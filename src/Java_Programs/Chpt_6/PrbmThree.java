package Java_Programs.Chpt_6;

public class PrbmThree {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7};
        int n = 5;
        boolean isFound = false;

        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
            if (n == array[i]) {
                isFound = true;
                break; // Exit loop as we found the number
            }
        }

        if (isFound) {
            System.out.println("The number is present in the array");
        } else {
            System.out.println("The number is not present in the array");
        }
    }
}
