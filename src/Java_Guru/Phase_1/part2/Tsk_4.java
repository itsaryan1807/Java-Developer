package Java_Guru.Phase_1.part2;

public class Tsk_4 {
    // Static method
    public static void staticMethod() {
        System.out.println("This is a static method.");
    }

    // Non-static method
    public void nonStaticMethod() {
        System.out.println("This is a non-static method.");
    }

    public static void main(String[] args) {
        // Calling the static method directly
        Tsk_4.staticMethod();

        // Creating an instance of the class to call the non-static method
        Tsk_4 obj = new Tsk_4();
        obj.nonStaticMethod();
    }

}
