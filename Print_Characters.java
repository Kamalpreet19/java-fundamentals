//Take a string input and print characters one by one, but stop when a space is found
import java.util.Scanner;
public class Print_Characters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.next();

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                break; 
            }
            System.out.println(str.charAt(i));
        }
    }
}
