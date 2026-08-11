class StringLengthEvenOdd{
    public void checkStringLength(){
        String s = "Swanandi";
        if(s.length() % 2 == 0){
            System.out.println("The length of the string is even");
        }
        else{
            System.out.println("The length of the string is odd");
        }
    }
}
public class Main7{
    public static void main(String[] args){
        StringLengthEvenOdd sleo = new StringLengthEvenOdd();
        sleo.checkStringLength();
    }
}