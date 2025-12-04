
/**
 * Write a description of class jang7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang7
{ public static void main7() {
        int[] arr = {-5, 3, -2, 8, -1};
 
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) arr[i] = -arr[i];
        }
 
        System.out.println("Converted negatives to positives.");
    }
}