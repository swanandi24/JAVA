class VowelCount{
    String s = "Swanandi";
    public void countVowels(){
        int c=0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U'){
                c++;
            }
        }
        System.out.println("Number of vowels: " + c);
    }
}
public class Main3{
    public static void main(String[] args){
        VowelCount v = new VowelCount();
        v.countVowels();
    }
}