package Java_Programs.Chpt_6;

public class PrbmEight {
    public static void main(String[] args) {
            int[] arr = {11, 54, 65, 23, 38};
            int min = Integer.MAX_VALUE;
            for (int element : arr){
                if (element < min){
                    min = element;
                }
            } 
            System.out.println("The minimun element in the array : " +min);
        }
    
}
