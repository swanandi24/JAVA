import java.util.Scanner;
public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();
        int sum = Integer.valueOf(a) + Integer.valueOf(b);
        System.out.println(sum);
        sc.close();
    }
}