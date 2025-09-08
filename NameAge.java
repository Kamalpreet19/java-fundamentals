/*Write a program to take a user's name and age as input and print:"Hello ,you are
 years old."*/
import java.util.*;
 public class NameAge{
    Scanner sc=new Scanner(System.in);

    void display(){
        System.out.print("Enter name:");
        String name=sc.next();

        System.out.print("Enter age:");
        int age=sc.nextInt();

        System.out.println("Hello, "  + name +  " you are "  + age +  " years old." );
    }
    public static void main(String args[]){
        NameAge obj=new NameAge();
        obj.display();
    }
 }