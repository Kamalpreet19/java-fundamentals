//Store an array of 5 integers and print them using a for each loop
import java.util.*;
public class Array_Integers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        System.out.println("Enter 5 integers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("The array elements are:");
        for (int num : arr) {
            System.out.println(num);
        }
    }
}

