package Java_Programs.Exercise;

import java.util.Scanner;
public class ProblemSetOne {
    public static void main(String[] args) {
    Scanner obj = new Scanner(System.in);

    System.out.println("Enter your Maths Marks : ");
    int Maths = obj.nextInt();
    System.out.println("Enter your Physics Marks : ");
    int Physics = obj.nextInt();
    System.out.println("Enter your Chemistry Marks : ");
    int Chemistry = obj.nextInt();
    System.out.println("Enter your English Marks : ");
    int English = obj.nextInt();
    System.out.println("Enter your Hindi Marks : ");
    int Hindi = obj.nextInt();

    float Percent = ((Maths + Physics + Chemistry + English + Hindi) / 500f) * 100 ;
    System.out.println("The Percentage of a student is : " + Percent);
    
    }
}
