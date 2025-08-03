package Java_Guru.Phase_1.part3;

public class OOP_21 {
    public static void main(String[] args) {
        System.out.println("Abstract Classes:\n" +
                "\n" +
                "An abstract class is a class that cannot be instantiated on its own and is designed to be inherited by other classes. It can contain:\n" +
                "\n" +
                "- Abstract methods (declared without an implementation)\n" +
                "- Concrete methods (with an implementation)\n" +
                "- Properties (data members)\n" +
                "- Constructors\n" +
                "\n" +
                "Abstract classes are useful when:\n" +
                "\n" +
                "- You want to provide a partial implementation that can be shared by subclasses.\n" +
                "- You need to define a common base class for a group of related classes.\n" +
                "\n");
        System.out.println("Interfaces:\n" +
                "\n" +
                "An interface is a contract that specifies a set of methods that must be implemented by any class that implements it. Interfaces can contain:\n" +
                "\n" +
                "- Abstract methods (declared without an implementation)\n" +
                "- Constant variables (public, static, and final)\n" +
                "\n" +
                "Interfaces are useful when:\n" +
                "\n" +
                "- You want to define a contract that must be implemented by multiple classes.\n" +
                "- You need to provide a way for classes to communicate with each other without inheriting from a common base class.\n");
        System.out.println("\n" +
                "Key differences:\n" +
                "\n" +
                "1. Multiple inheritance: Interfaces support multiple inheritance, while abstract classes do not.\n" +
                "2. Implementation: Abstract classes can provide a partial implementation, while interfaces cannot.\n" +
                "3. State: Abstract classes can have state (properties), while interfaces cannot.\n" +
                "4. Constructors: Abstract classes can have constructors, while interfaces cannot.\n");
    }
}
