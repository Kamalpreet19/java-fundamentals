//WAP that takes two numbers as input from the user and prints their sum
import java.util.*;
public class Sum {
    Scanner sc=new Scanner(System.in);
    void sum_of_two(){
        System.out.print("Enter first number:");
        int num1=sc.nextInt();
        System.out.print("Enter second number:");
        int num2=sc.nextInt();

        int add=num1+num2;
        System.out.println("Sum of two integers=" + add);

    }
    
    public static void main(String args[]){
        Sum obj=new Sum();
        obj.sum_of_two();
    }
}
