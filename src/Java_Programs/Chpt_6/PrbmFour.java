package Java_Programs.Chpt_6;

public class PrbmFour {
    public static void main(String[] args) {
        int[] phyMarks = {80, 70, 75, 95, 90, 86, 82};
        int sum = 0;
        for(int element : phyMarks){
            System.out.println(element);
            sum = sum + element;
        }
        System.out.println("The average marks is : " + sum/phyMarks.length);
    }
}
