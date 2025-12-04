import java.util.Scanner;
/**
 * Write a description of class jang18 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang18
{ public static void main() {
        int[] arr = {3, 8, 2, 3, 5};
        boolean hasDuplicate = false;
 
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    hasDuplicate = true;
                }
            }
        }
 
        System.out.println(" Has duplicates? " + hasDuplicate);
    }
}