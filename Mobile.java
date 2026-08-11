public class Mobile {
    String company_name;
    double screen_size;
    Mobile(){
        company_name = "Vivo";
        screen_size = 5.0;
    }
    Mobile(String c, double s){
        company_name = c;
        screen_size = s;
    }
    Mobile(Mobile obj){
        company_name = obj.company_name;
        screen_size = obj.screen_size;
    }
    void display(){
        System.out.println(company_name + screen_size);
    }
    public static void main(String[] args){
        Mobile m1 = new Mobile();
        Mobile m2 = new Mobile("OnePlus", 6.2);
        Mobile m3 = new Mobile(m2);
        m1.display();
        m2.display();
        m3.display();
    }
}