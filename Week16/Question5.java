package Week16;
import java.util.*;


/**
 * Write a description of class Question5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question5
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        // Take initial string from user
        System.out.print("Enter the initial string: ");
        String initialString = sc.nextLine();

        // Create a StringBuilder object with initial string
        StringBuilder sb = new StringBuilder(initialString);

        // Take second string from user
        System.out.print("Enter the second string to append: ");
        String secondString = sc.nextLine();

        // Append the second string
        sb.append(secondString);

        // Take integer input from user
        System.out.print("Enter an integer to append: ");
        int number = sc.nextInt();

        // Append the integer
        sb.append(number);

        // Append a special character
        sb.append("@"); 

        // Print the final modified string
        System.out.println("Final modified string: " + sb.toString());

        sc.close();
    }
}