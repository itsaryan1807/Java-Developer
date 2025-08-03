package Java_Guru.Phase_1.part3;

public class OOP_12 {
    public static void main(String[] args) {
        System.out.println("Java does not support multiple inheritance with classes because it can lead to the \"diamond problem.\" Here's a simplified explanation: ");
        System.out.println("The Diamond Problem\n" +
                "Imagine you have four classes: A, B, C, and D. Classes B and C inherit from class A, and class D inherits from both classes B and C.\n" +
                "\n" + "Now, suppose class A has a method m(), which is overridden by classes B and C with different implementations. Class D inherits from both B and C, so which implementation of m() should it use?\n" +
                "\n" +
                "This ambiguity is known as the diamond problem, and it's a significant issue in multiple inheritance.\n");
        System.out.println("Java's Solution\n" +
                "To avoid the diamond problem, Java does not allow multiple inheritance with classes. Instead, Java supports multiple inheritance with interfaces, which cannot have method implementations.\n" +
                "\n" +
                "Interfaces provide a way to define a contract or a set of methods that must be implemented by any class that implements the interface. Since interfaces cannot have method implementations, the diamond problem does not apply.\n");
    }
}
