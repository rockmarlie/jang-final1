import java.util.Scanner;
/**
 * Write a description of class jang4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang4
{ public static void main() {
        int[] arr = {5, 9, 1, 4, 7};
        int smallest = arr[0];
        int largest = arr[0];
 
        for (int n : arr) {
            if (n < smallest) smallest = n;
            if (n > largest) largest = n;
        }
        System.out.println("Smallest: " + smallest + ", Largest: " + largest);
    }
 
}