import java.util.Scanner;
/**
 * Write a description of class jang13 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang13
{  public static void main() {
        int[] grades = {80, 60, 90, 70, 75};
        int pass = 0, fail = 0;
 
        for (int g : grades) {
            if (g >= 75) pass++;
            else fail++;
        }
 
        System.out.println("Passed: " + pass + ", Failed: " + fail);
    }
}