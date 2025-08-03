package Java_Programs.Chpt_9;

public class GetSetCircle {
    private double radius;

    public void setRadius(double rs){
        this.radius = rs;
    }
    public double getRadius(){
        return radius;
    }
    public double getArea(){
        return Math.PI * radius * radius;
    }
    public double getPerimeter(){
        return 2 * Math.PI * radius;
    }

    public static void main(String[] args) {
        GetSetCircle cr = new GetSetCircle();
        cr.setRadius(7.0);
        System.out.println("Radius : " + cr.getRadius());
        System.out.println("Area : " + cr.getArea());
        System.out.println("Perimeter : " + cr.getPerimeter());
    }
}
