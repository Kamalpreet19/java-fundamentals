//take a character as input and check whether it is vowel or consonant using switch
import java.util.*;
public class VowelConsonant {
    Scanner sc=new Scanner(System.in);

    void check(){
        System.out.print("Enter a character:");
        char ch=sc.next().charAt(0);
        ch=Character.toLowerCase(ch);


        switch(ch){
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
            System.out.println("Alphabet is a vowel:" + ch);
            break;
            default:
            if ((ch>='a' && ch<='z')){
                System.out.println("Alphabet is a consonant:" +ch);
            }
            else{
                System.out.println("Invalid input! Please enter an alphabet. ");
            }
    }
}

    public static void main(String args[]){
        VowelConsonant obj=new VowelConsonant();
        obj.check();
    }
}
