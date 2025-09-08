//Take an integer and check whether it is divisible by both 3 and 5 using ternary operator
import java.util.Scanner;
public class TernoryOperator {
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
        System.out.print("Enter an integer:");
        int num=sc.nextInt();
        String result=( num%3==0 && num%5==0 )?"The number is divisible by both 3 and 5":"The number is NOT divisible by both 3 and 5";
        System.out.println((result));
    }
    
}
