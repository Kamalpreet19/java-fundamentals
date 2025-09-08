//Take two numbers as input and check which one is greater using the > operator
import java.util.*;
public class Greater_two_num {
    Scanner sc=new Scanner(System.in);

    void check(){
        System.out.print("Enter first number:");
        int num1=sc.nextInt();

        System.out.print("Enter second number:");
        int num2=sc.nextInt();

        if(num1>num2){
            System.out.println("First number is greater:" + num1 );
        }
        else{
            System.out.println("Second number is greater:" + num2);
        }
    }
    public static void main(String args[]){
        Greater_two_num obj=new Greater_two_num();
        obj.check();
    }
}
