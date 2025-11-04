import java.util.Scanner;

public class quest2 {
    public static void main(String[] args) {
         System.out.println("Even numbers up to 90:");

        for (int i = 2; i <= 90; i += 2) {
            if ( i % 2 == 0) {
            System.out.print(i + " ");
            }
        }
    }
}
