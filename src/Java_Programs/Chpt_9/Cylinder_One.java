package Java_Programs.Chpt_9;

public class Cylinder_One {
    int radius;
    int height;

    public void setRadius(int rad){
        this.radius = rad;
    }
    public int getRadius(){
        return radius;
    }

    public void setHeight(int hgt){
        this.height = hgt;
    }
    public int getHeight(){
        return height;
    }

    public static void main(String[] args) {
        Cylinder_One obj = new Cylinder_One();
        obj.setRadius(15);
        obj.setHeight(25);
        System.out.println("Radius : " + obj.getRadius());
        System.out.println("Height : " + obj.getHeight());
    }
}
