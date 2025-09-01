//Write a program to check whether a number is positive, negative or zero
import java.util.Scanner;

public class sixth {
        Scanner sc=new Scanner(System.in);
        void fun(){
            System.out.print("Enter a number: ");
            int num=sc.nextInt();
            if (num<0){
                System.out.println("The number is negative=" + num);
            }
            else if (num>0){
                System.out.println("The number is positive=" + num);
            }
            else {
                System.out.println("The number is zero " );
            }
        }
public static void main(String args[]){
    sixth obj=new sixth();
    obj.fun();

            }
        
        }

    

