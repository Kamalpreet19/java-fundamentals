/*Take marks as input and print the grade using if-else(90+ A, 75-89  B, 50-74 C,
 below 50 Fail)*/
import java.util.*;
public class PrintGrade {
    Scanner sc=new Scanner(System.in);

    void grade(){
        System.out.print("Enter marks:");
        int marks=sc.nextInt();
        if(marks>=90){
            System.out.println("Grade A scored");
        }
        else if(marks>=75 && marks<=89){
            System.out.println("Grade B scored");
        }
        else if(marks>=50 && marks<=74){
            System.out.println("Grade C scored");
        }
        else{
            System.out.println("Student failed");
        }
    }

    public static void main(String args[]){
        PrintGrade obj=new PrintGrade();
        obj.grade();
    }
    
}
