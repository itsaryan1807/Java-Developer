package Java_Programs.Chpt_9;

public class Cylinder_Two {
    int radius;
    int height;
    public Cylinder_Two(int radius , int height){
        this.radius = radius;
        this.height = height;
    }
    public static void main(String[] args) {
        Cylinder_Two myCylinder = new Cylinder_Two(15, 21);
        System.out.println(myCylinder.radius);
        System.out.println(myCylinder.height);
    }
}
