import java.util.Scanner;

public class SumRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the lower bound of the range:");
        int lower = sc.nextInt();
        System.out.println("Enter the upper bound of the range:");
        int upper = sc.nextInt();
        int sum = 0;
        
        while (lower <= upper) {
            sum=sum + lower;
            lower++;
        }

        System.out.println("Sum of digits in the range: " + sum);
        sc.close();
    }
}