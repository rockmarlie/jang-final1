import java.util.Scanner;
/**
 * Write a description of class jang5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang5
{  public static void main() {
        int[] arr = {3, 8, 2, 9, 5};
        int find = 9;
 
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == find) {
                System.out.println("Found at index " + i);
                break;
            }
        }
    }
}