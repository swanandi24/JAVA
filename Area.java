public class Area {
    double length, breadth, radius;
    Area(double l, double b){
        length = l;
        breadth = b;
        System.out.println("Area of Rectangle: " + (length*breadth));
    }
    Area(double r){
        radius = r;
        System.out.println("Area of Circle: " + (3.14 * radius * radius));
    }
    Area(Area obj){
        radius = obj.radius;
        System.out.println("Area of Square: " + (radius * radius));

    }
    public static void main(String[] args){
        Area r = new Area(4, 8);
        Area c = new Area(7);
        Area s = new Area(c);
    }
}
