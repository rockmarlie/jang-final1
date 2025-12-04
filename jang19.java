import java.util.Scanner;
/**
 * Write a description of class jang19 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jang19
{ public static void main() {
        String[] names = {"Ana", "Ben", "Cleo"};
        int[] grades = {85, 90, 78};
 
        System.out.println("Names and Grades:");
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i] + ": " + grades[i]);
        }
    }
}