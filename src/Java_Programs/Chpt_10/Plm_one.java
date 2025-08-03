package Java_Programs.Chpt_10;

class Circle{
    int radius;
    public Circle(int radius){
        this.radius = radius;
        System.out.println("Radius : " +radius);
    }
    public double area(){
        return Math.PI * this.radius * this.radius;
    }
}

class Cylinder extends Circle {
    int height;
    public Cylinder(int radius,int height){
        super(radius);
        this.height = height;
        System.out.println("Height : " +height);
    }
    public double voulume(){
        return Math.PI * this.radius * this.radius * this.height;
    }
    
}
public class Plm_one {
    public static void main(String[] args) {
        Cylinder obj = new Cylinder(7,10);
        System.out.println(obj.area());
        System.out.println(obj.voulume());
    }

}
