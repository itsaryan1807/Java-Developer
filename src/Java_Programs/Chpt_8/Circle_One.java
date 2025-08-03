package Java_Programs.Chpt_8;

public class Circle_One {
    int radius;
    public float area(int radius){
        return 3.14f * radius * radius;
    }
    public float perimeter(int radius){
        return 2 * 3.14f * radius;
    }
    public static void main(String[] args) {
        Circle_One cr = new Circle_One();
        System.out.println("Area : " + cr.area(7));
        System.out.println("Perimeter : " + cr.perimeter(7));
    }
}
