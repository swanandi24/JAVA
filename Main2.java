import java.util.Scanner;

class Reverse{
    String s;
    public void reverseString(){
        String reversed = "";
        for(int i=s.length()-1; i>=0; i--){
            reversed += s.charAt(i);    
        }
        System.out.println(reversed);
    }
}
public class Main2{
    public static void main(String[] args){
        Reverse r = new Reverse();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string");
        r.s = sc.nextLine();
        r.reverseString();
    }
}
