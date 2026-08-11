import java.util.Scanner;
public class  GreatestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();
        String c = sc.nextLine();
        if(Integer.valueOf(a) >= Integer.valueOf(b) && Integer.valueOf(a) >= Integer.valueOf(c)){
            System.out.println(a);
        }
        else if(Integer.valueOf(b) >= Integer.valueOf(a) && Integer.valueOf(b) >= Integer.valueOf(c)){
            System.out.println(b);
        }
        else if(Integer.valueOf(c) >= Integer.valueOf(a) && Integer.valueOf(c) >= Integer.valueOf(b)){
            System.out.println(c);
        }
    }
}