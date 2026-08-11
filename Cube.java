public class Cube {
    double length;
    double breadth;
    double height;

    Cube(){
        length = 1;
        breadth = 1;
        height = 1;
    }
    Cube(double l, double b, double h){
        length = l;
        breadth = b;
        height = h;
    }
    Cube(Cube obj){
        length = obj.length;
        breadth = obj.breadth;
        height = obj.height;
    }
    double volume(){
        return length * breadth * height;
    }
    public static void main(String[] args){
        Cube c1 = new Cube();
        Cube c2 = new Cube(4, 4, 4);
        Cube c3 = new Cube(10, 10, 10);
        Cube c4 = new Cube(c2);
        System.out.println(c1.volume());
        System.out.println(c2.volume());
        System.out.println(c3.volume());
        System.out.println(c4.volume());
        Sysytem.out.println("loerm ipsum dolores sit ames")

    }
}
