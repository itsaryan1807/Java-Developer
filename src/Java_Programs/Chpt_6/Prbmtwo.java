package Java_Programs.Chpt_6;

public class Prbmtwo {
    public static void main(String[] args) {
        float [] array = {2.1f ,4.2f ,5.3f ,7.4f ,8.9f};
        float sum = 0;
        for (int i = 0; i < array.length; i++){
            System.out.println(array[i]);
            sum += array[i];
        }
        System.out.println("Sum: " +sum);

    }
}
