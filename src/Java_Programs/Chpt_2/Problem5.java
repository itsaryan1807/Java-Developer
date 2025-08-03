package Java_Programs.Chpt_2;

import java.util.Scanner;
public class Problem5 {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int x = obj.nextInt();
        int y = 18 ;

        if (x > y){
            System.out.println("The Given number is greater than user");
        } else{
            System.out.println("The Given number is smaller than user");
        }
    }
}
