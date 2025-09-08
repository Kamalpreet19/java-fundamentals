//Print the sum of digits of a given number using while
import java.util.*;
public class Print_Sum_using_while {
    Scanner sc=new Scanner(System.in);

    void digit(){
        System.out.print("Enter a number:");
        int num=sc.nextInt();
        int sum=0;
        while(num>0){
            sum=sum+num%10;
            num=num/10;
        }
        System.out.println("Sum of digits:" + sum );
    }
public static void main(String args[]){
        Print_Sum_using_while obj=new Print_Sum_using_while();
        obj.digit();
    }
}
