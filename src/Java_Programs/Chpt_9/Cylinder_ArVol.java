package Java_Programs.Chpt_9;

public class Cylinder_ArVol {
        double radius;
        double height;
    
        public void setRadius(double rad){
            this.radius = rad;
        }
        public double getRadius(){
            return radius;
        }
    
        public void setHeight(double hgt){
            this.height = hgt;
        }
        public double getHeight(){
            return height;
        }
        public double getSurfaceArea(){
            return (2 * Math.PI * radius * height) + (2 * Math.PI * radius * radius);
        }
        public double getVolume(){
            return Math.PI * radius * radius *height;
        }
    
        public static void main(String[] args) {
            Cylinder_ArVol obj = new Cylinder_ArVol();
            obj.setRadius(15);
            obj.setHeight(25);
            System.out.println("Radius : " + obj.getRadius());
            System.out.println("Height : " + obj.getHeight());
            System.out.println("Surface Area : " + obj.getSurfaceArea());
            System.out.println("Volume : " + obj.getVolume());
    }
}
