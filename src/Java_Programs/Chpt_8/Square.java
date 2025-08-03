package Java_Programs.Chpt_8;

public class Square {
    int getArea(int side) {
        return side * side;
    }

    int getPerimeter(int side) {
        return 4 * side;
    }

    public static void main(String[] args) {
        Square obj = new Square();
        System.out.println("Area : " + obj.getArea(3));
        System.out.println("Perimeter : " + obj.getPerimeter(3));
    }
}
