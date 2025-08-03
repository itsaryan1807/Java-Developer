package Java_Programs.Chpt_15;

import java.util.ArrayList;
public class Probm_1 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Aman");
        students.add("Rohan");
        students.add("Omkar");
        students.add("Aryan");
        students.add("Atharav");
        students.add("Sanket");
        students.add("Jaid");

        for (Object names : students) {
            System.out.println(names);
        }
    }
}
