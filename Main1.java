class Palindrome{
    String s="Racecar";
    String str = s.toLowerCase();
    public void checkPalindrome(){
        int n = str.length();
        for(int i=0; i<n;i++){
            if(str.charAt(i) != str.charAt(n-i-1)){
                System.out.println("Not a palindrome");
                return;
        }
        }
        System.out.println("Is a palindrome");
    }
}
public class Main1{
    public static void main(String[] args){
        Palindrome p = new Palindrome();
        System.out.println("Enter a string");
        p.checkPalindrome();
    }
}