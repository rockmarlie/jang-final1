import java.util.Scanner;   
/**
 * Write a description of class jang15 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang15
{  public static void main() {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
 
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter number: ");
            arr[i] = sc.nextInt();
        }
 
        System.out.println("Numbers > 50:");
        for (int n : arr) {
            if (n > 50) System.out.println(n);
        }
    }
}