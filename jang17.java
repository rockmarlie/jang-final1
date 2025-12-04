import java.util.Scanner;
/**
 * Write a description of class jang17 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang17
{ public static void main() {
        int[] arr = {5, 9, 1, 7, 6};
        int highest = arr[0];
        int second = Integer.MIN_VALUE;
 
        for (int n : arr) {
            if (n > highest) {
                second = highest;
                highest = n;
            } else if (n > second && n != highest) {
                second = n;
            }
        }
 
        System.out.println("Second highest: " + second);
    }
 
}