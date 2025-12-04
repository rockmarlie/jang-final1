import java.util.Scanner;
/**
 * Write a description of class jang12 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang12
{  public static void main() {
        int[] arr = {2, 3, 2, 5, 2, 7};
        int value = 2, count = 0;
 
        for (int n : arr) {
            if (n == value) count++;
        }
 
        System.out.println(" Appears 3 times? " + (count >= 3));
    }
}