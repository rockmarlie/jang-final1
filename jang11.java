import java.util.Scanner;
/**
 * Write a description of class jang11 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang11
{public static void main() {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println("Even index values:");
 
        for (int i = 0; i < arr.length; i += 2) {
            System.out.println(arr[i]);
        }
    }
}