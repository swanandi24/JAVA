import java.util.Scanner;
public class  EvenOdd{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        if(Integer.valueOf(s)%2==0){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }
    }
}