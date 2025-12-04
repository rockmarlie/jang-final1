import java.util.Scanner;
/**
 * Write a description of class jang6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang6
{ public static void main() {
        int[] arr = {1, 4, 5, 7, 8};
        int sum = 0, count = 0;
 
        for (int n : arr) {
            if (n % 2 != 0) {
                sum += n;
                count++;
            }
        }
 
        System.out.println("Average odd = " + ((double) sum / count));
    }
}