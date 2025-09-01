//Write a program to find ASCII value of a character
import java.util.Scanner;

public class fifth{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch=sc.next().charAt(0);
        int ascii=ch;
        System.out.println("The ASCII value of '" + ch + "' is: " + ascii);
        sc.close();



    }
}


