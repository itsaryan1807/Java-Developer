package Java_Programs.Chpt_9;

public class Sphere {
    private double radius;

    public void setRadius(double rs) {
        this.radius = rs;
    }

    public double getRadius() {
        return radius;
    }

    public double getArea() {
        return 4 * Math.PI * radius * radius;
    }

    public double getVolume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }

    public static void main(String[] args) {
        Sphere cr = new Sphere();
        cr.setRadius(7.0);
        System.out.println("Radius : " + cr.getRadius());
        System.out.println("Area : " + cr.getArea());
        System.out.println("Volume : " + cr.getVolume());
    }
}
