import java.util.Scanner;
public class StringInt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Integer i = Integer.valueOf(s);
        int p = i.intValue();
        System.out.println(s);
        System.out.println(i);
        System.out.println(p);
        sc.close();
    }
}


