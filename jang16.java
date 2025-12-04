import java.util.Scanner;
/**
 * Write a description of class jang16 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang16
{public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int count = 0;
 
        while (num != 0) {
            num /= 10;
            count++;
        }
 
        System.out.println("Digits: " + count);
    }
}