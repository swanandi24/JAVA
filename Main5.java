import java.util.Scanner;
class ReplaceCharacter{
    String s;
    Scanner sc = new Scanner(System.in);
    public void replaceCharacter(){
    System.out.println("Enter a string");
    s = sc.nextLine();
    System.out.println("Enter the index of the character to be replaced");
    int index = sc.nextInt();
    System.out.println("Enter the new character");
    char newChar = sc.next().charAt(0);
    if(index < 0 || index >= s.length()){
        System.out.println("Index out of bounds");
        return;
    }
    StringBuilder sb = new StringBuilder(s);
    sb.setCharAt(index, newChar);
    s = sb.toString();
    System.out.println("The new string is: "+s);
}
}
public class Main5{
    public static void main(String[] args){
        ReplaceCharacter rc = new ReplaceCharacter();
        rc.replaceCharacter();
    }
}