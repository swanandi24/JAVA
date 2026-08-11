import java.util.Scanner;
class Concatenate{
    public void concatenateStrings(){
       Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first string");
        String s1 = sc.nextLine();
        System.out.println("Enter the second string");  
        String s2 = sc.nextLine();
        String s3 = s1 + " " + s2;
        System.out.println("The concatenated string is: "+s3);
    }
}
public class Main6{
    public static void main(String[] args){
        Concatenate c = new Concatenate();
        c.concatenateStrings();
    }
}