import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s1 = scanner.next();
        char operator = scanner.next().charAt(0);
        String s2 = scanner.next();

        switch (operator) {
            case '+':
                System.out.println((Integer.valueOf(s1) + Integer.valueOf(s2)));
                break;
            case '-':
                System.out.println((Integer.valueOf(s1) - Integer.valueOf(s2)));
                break;
            case '*':
                System.out.println((Integer.valueOf(s1) * Integer.valueOf(s2)));
                break;
            case '/':
                    System.out.println((Integer.valueOf(s1) / Integer.valueOf(s2)));
                break;
            default:
                System.out.println("Error: Invalid operator.");
                break;
        }
        scanner.close();
    }
}
