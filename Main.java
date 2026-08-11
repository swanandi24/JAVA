//java 3.1
import java.util.Scanner;
class Password{
    String password;
    String old_password = "1234";
    Scanner scanner = new Scanner(System.in);

    public void checkPassword(){
        System.out.println("Enter your password: ");
        password = scanner.nextLine();

        if(password.equals(old_password)){
            System.out.println("Password is correct.");
        } else {
            System.out.println("Password is incorrect.");
        }
    }
}
public class Main{
    public static void main(String[] args){
        Password passwordCheck = new Password();
        passwordCheck.checkPassword();
    }
}