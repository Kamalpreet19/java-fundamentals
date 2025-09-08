//Take three numbers as input and find the largest using logical operators(&&)
import java.util.*;
public class Largest_three_num {
    Scanner sc=new Scanner(System.in);

    void largest(){
        System.out.print("Enter first number:");
        int num1=sc.nextInt();

        System.out.print("Enter second number:");
        int num2=sc.nextInt();
        
        System.out.print("Enter third number:");
        int num3=sc.nextInt();

        if(num1>num2 && num1>num3){
            System.out.println("First number is largest:" + num1);
        }
        else if(num2>num1 && num2>num3){
            System.out.println("Second number is largest:" + num2);
        }
        else{
            System.out.println("Third number is largest:" + num3 );
        }
    }

    public static void main(String args[]){
        Largest_three_num obj=new Largest_three_num();
        obj.largest();
    }
    
}
