package Java_Guru.Phase_1.part3;

abstract class Shape{
    abstract double calculateArea();
}

class Circle extends Shape{
    double radius = 7.0;
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape{
    double length = 1.8;
    double breadth = 4.5;
    @Override
    public double calculateArea() {
        return length * breadth;
    }
}
public class OOP_19 {
    public static void main(String[] args) {
        Circle circle = new Circle();
        Rectangle rectangle = new Rectangle();
        System.out.println("Circle area: " + circle.calculateArea());
        System.out.println("Rectangle area: " + rectangle.calculateArea());

    }
}
