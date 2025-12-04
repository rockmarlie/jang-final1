import java.util.Scanner;
/**
 * Write a description of class jang here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang
{ public static void main() {
        Scanner sc = new Scanner(System.in);
        int num;
 
        while (true) {
            System.out.print("Enter a number (1-100): ");
            num = sc.nextInt();
            if (num >= 1 && num <= 100) break;
            System.out.println("Invalid! Try again.");
        }
    }
}