import java.util.Scanner;
/**
 * Write a description of class jang2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang2
{
    public static void main() {
        int[] arr = {7, 3, 7, 1, 7, 2, 4, 7, 5, 6};
        int count = 0;
 
        for (int num : arr) {
            if (num == 7) count++;
        }
 
        System.out.println("Count of 7 = " + count);
    }
}