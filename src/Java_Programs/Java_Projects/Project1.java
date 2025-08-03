package Java_Programs.Java_Projects;

import java.util.*;
public class Project1 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the student name : ");
        String studentName = sc.nextLine();

        System.out.println("Enter the Roll No: ");
        int rollNo = sc.nextInt();

        System.out.println("Enter the number of subjects : ");
        int noSubjects = sc.nextInt();
        sc.nextLine();

        String[] subjects = new String[noSubjects];
        int[] marks = new int[noSubjects];

        for (int i = 0; i < noSubjects; i++) {
            System.out.print("Enter the name of subject: " + (i + 1) + ": ");
            subjects[i] = sc.nextLine();
        }
        for (int i = 0; i < noSubjects; i++) {
            System.out.print("Enter the marks for " + subjects[i] + ": ");
            marks[i] = sc.nextInt();
        }

        int totalmarks = 0;
        for (int num : marks) {
            totalmarks += num;
        }

        double percentage = (double) totalmarks / noSubjects;
        
        System.out.println("\n");
        
        System.out.println("------STUDENT REPORT CARD------");
        
        System.out.println("Name : " + studentName);
        System.out.println("Roll No: " +rollNo);
        System.out.println("\n");
        System.out.println("Number of Subjects : " + noSubjects);
        System.out.println("Subject-wise Marks:");

        for (int i = 0; i < noSubjects; i++) {
            System.out.println(subjects[i] + ": " + marks[i]);
        }
        System.out.println("\n");

        System.out.println("Total Marks of student :" + totalmarks);
        System.out.printf("Percentage: %.2f%%\n", percentage);

            if (percentage > 90) {
                System.out.println("Grade A");
            }
            else if (percentage <= 90 && percentage > 80) {
                System.out.println("Grade B");
            }
            else if (percentage <= 80 && percentage > 70) {
                System.out.println("Grade C");
            }
            else if (percentage <= 70 && percentage > 40){
                System.out.println("Grade D");
            }
            else {
                System.out.println("Fail");
            }
            System.out.println("\n");

            System.out.println("-----------------------------");
            sc.close();

    }
}