//Print the multiplication table of a given number using for
import java.util.*;
public class PrintTable {
    Scanner sc=new Scanner(System.in);

    void table(){
        System.out.print("Enter a number:");
        int num=sc.nextInt();

        for (int i=1;i<=10;i++){
            System.out.println("Table of " + num  + " is: " + num*i);
        }
    }
    public static void main(String args[]){
        PrintTable obj=new PrintTable();
        obj.table();
    }
}
