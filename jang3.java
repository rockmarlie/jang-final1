import java.util.Scanner;
/**
 * Write a description of class jang3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang3
{ public static void main() {
        System.out.println("Triangle:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}