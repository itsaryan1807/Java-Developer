package Java_Guru.Phase_1.part3;

public class OOP_18{
    public static void main(String[] args) {
        System.out.println("In object-oriented programming (OOP), method overloading and method overriding are two concepts that allow for more flexibility and reuse of code. While they may seem similar, they serve different purposes and have distinct characteristics.\n");
        System.out.println("Method Overloading:\n" +
                "\n" +
                "Method overloading, also known as compile-time polymorphism, is a technique where multiple methods with the same name can be defined, but with different parameter lists. This means that the methods have the same name, but the number and/or types of parameters are different.\n");
        System.out.println("In method overloading:\n" +
                "\n" +
                "- Multiple methods with the same name are defined.\n" +
                "- Each method has a unique parameter list.\n" +
                "- The method to be invoked is determined by the number and types of arguments passed.\n" +
                "- It occurs at compile-time.\n");
        System.out.println("\n" +
                "Method Overriding:\n" +
                "\n" +
                "Method overriding, also known as runtime polymorphism, is a technique where a subclass provides a different implementation of a method that is already defined in its superclass. The method name, return type, and parameter list must be exactly the same as the method in the superclass.\n");
        System.out.println("\n" +
                "In method overriding:\n" +
                "\n" +
                "- A subclass provides a different implementation of a method.\n" +
                "- The method name, return type, and parameter list must match the method in the superclass.\n" +
                "- The method to be invoked is determined by the type of object being referred to.\n" +
                "- It occurs at runtime.\n");
    }
}
