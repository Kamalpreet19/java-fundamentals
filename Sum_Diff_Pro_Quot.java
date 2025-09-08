//Take two numbers as input and print their sum, difference, product and quotient
import java.util.*;
public class Sum_Diff_Pro_Quot {
    Scanner sc=new Scanner(System.in);

    void add(){
        System.out.print("Enter a:");
        int a=sc.nextInt();

        System.out.print("Enter b:");
        int b=sc.nextInt();

        int sum=a+b;
        System.out.println("sum=" + sum);
    }

        void subtract(){
        System.out.print("Enter a:");
        int a=sc.nextInt();

        System.out.print("Enter b:");
        int b=sc.nextInt();

        int diff=a-b;
        System.out.println("Difference =" + diff);
    }

        void quotient(){
        System.out.print("Enter a:");
        int a=sc.nextInt();

        System.out.print("Enter b:");
        int b=sc.nextInt();

        int div=a/b;
        System.out.println("division=" + div);
    }

        void multiply(){
        System.out.print("Enter a:");
        int a=sc.nextInt();

        System.out.print("Enter b:");
        int b=sc.nextInt();

        int mul=a*b;
        System.out.println("Multiply=" + mul);
    }

    public static void main(String args[]){
        Sum_Diff_Pro_Quot obj=new Sum_Diff_Pro_Quot();
        obj.add();
        obj.subtract();
        obj.quotient();
        obj.multiply();
    }
}


    

