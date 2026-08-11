class CharactersNumbers{
    String s="HelloWorld123";
    int c=0;
    public void countCharacters(){
    for(int i=0;i<s.length();i++){
        c++;
        
    }
    System.out.println("The number of characters in the string is: "+c);
}
}
public class Main4{
    public static void main(String[] args){
        CharactersNumbers cn = new CharactersNumbers();
        cn.countCharacters();
    }
}