import java.util.Scanner;

public class ReverseSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int reversed = 0;
        int sum = 0;
        
        while (num != 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            sum += digit;
            num /= 10;
        }
        
        System.out.println("Reversed Number: " + reversed);
        System.out.println("Sum of Digits: " + sum);
        
        sc.close();
    }
}