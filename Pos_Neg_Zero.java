//Take a number as input and check if it is positive, negative or zero
import java.util.*;
public class Pos_Neg_Zero {
    Scanner sc=new Scanner(System.in);

    void check(){
        System.out.print("Enter number:");
        int num=sc.nextInt();
        if (num>0){
            System.out.println("Number is positive:" + num);
        }
        else if(num<0){
            System.out.println("Number is negative:" + num);
        }
        else{
            System.out.println("Number is zero:" + num);
        }
    }
    public static void main(String args[]){
        Pos_Neg_Zero obj=new Pos_Neg_Zero();
        obj.check();
    }
}
