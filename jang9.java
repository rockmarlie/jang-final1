import java.util.Scanner;
/**
 * Write a description of class jang9 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang9
{ public static void main() {
        Scanner sc = new Scanner(System.in);
        int sum = 0, num;
 
        while (true) {
            System.out.print("Enter number (0 to stop): ");
            num = sc.nextInt();
            if (num == 0) break;
            sum += num;
        }
 
        System.out.println("ESum = " + sum);
    }
}