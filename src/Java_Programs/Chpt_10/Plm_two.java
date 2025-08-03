package Java_Programs.Chpt_10;

class Rectangle{
    int length;
    int breadth;

    public Rectangle(int length, int breadth){
        this.length = length;
        this.breadth = breadth;
        System.out.println("Length : " +length);
        System.out.println("Breadth : " + breadth);
    }

    public double area(){
        return this.length * this.breadth;
    }
}

class Cuboid extends Rectangle {
    int height;
    public Cuboid(int radius, int breadth, int height){
        super(radius, breadth);
        this.height = height;
        System.out.println("Height : " +height);
    }
    public double volume(){
        return this.length * this.breadth * this.height;
    }
}
public class Plm_two {
    public static void main(String[] args) {
        Cuboid mycb = new Cuboid(15, 20 , 25);
        System.out.println("Area : " + mycb.area());
        System.out.println("Volume : " + mycb.volume());
    }
}
