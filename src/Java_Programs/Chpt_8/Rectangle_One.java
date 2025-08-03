package Java_Programs.Chpt_8;

public class Rectangle_One {
    int length;
    int breadth;
    public int area(int length, int breadth){
        return length * breadth;
    }
    public int perimeter(int length, int breadth){
        return 2 * (length + breadth);
    }
    public static void main(String[] args) {
        Rectangle_One rect = new Rectangle_One();
        System.out.println("Area : " + rect.area(5,8));
        System.out.println("Perimeter : " + rect.perimeter(5, 8));
    }
}
