//Take a number as input and print whether it is even or odd
import java.util.*;
public class EvenOdd {
    Scanner sc=new Scanner(System.in);

    void even_odd(){
        System.out.print("Enter a number:");
        int num=sc.nextInt();
        if(num%2==0){
            System.out.println("Number is even:" + num );
        }
        else{
            System.out.println("Number is odd:" + num);
        }
    }
        public static void main(String args[]){
            EvenOdd obj=new EvenOdd();
            obj.even_odd();
        }
}
