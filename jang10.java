import java.util.Scanner;
/**
 * Write a description of class jang10 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang10
{ public static void main() {
        int[] arr = {5, 7, 9, 8, 11};
 
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                System.out.println("Example 10 - First even at index " + i);
                break;
            }
        }
    }
 
}