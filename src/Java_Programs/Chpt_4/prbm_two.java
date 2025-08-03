package Java_Programs.Chpt_4;

import java.util.Scanner;
public class prbm_two {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.println("Enter you Physics marks :");
        int physics = obj.nextInt();
        System.out.println("Enter you Chemistry marks :");
        int chemistry = obj.nextInt();
        System.out.println("Enter you Maths marks :");
        int maths = obj.nextInt();

        float percent = (physics + chemistry + maths) / 300.0f * 100.0f ;
        System.err.println(percent);
        if (percent >= 40 && physics >= 33 && chemistry >= 33 && maths >= 33 ) {
            System.out.println("You are passed");
        } else {
            System.out.println("You are failed");
        }
    }
}
