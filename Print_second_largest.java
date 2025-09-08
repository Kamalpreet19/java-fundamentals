//Take 10 numbers in an array and print the second largest elememt
import java.util.Scanner;
public class Print_second_largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];

        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);
        System.out.println("Second largest element: " + arr[8]);

    }
}

