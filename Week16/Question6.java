package Week16;
import java.util.Scanner;


/**
 * Write a description of class Question6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question6
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // 1. Take input from the user
        System.out.print("Enter a string: ");
        String original = sc.nextLine();

        // 2. Initialize an empty string to store reversed string
        String reversed = "";

        // 3. Loop from the end of the string to the beginning
        for (int i = original.length() - 1; i >= 0; i--) 
        {
        // 4. Use charAt() to get each character
        reversed += original.charAt(i);
        }

        // 5. Display the reversed string
        System.out.println("Reversed string: " + reversed);

        // 6. Check if the original string and reversed string are the same
        if (original.equals(reversed)) 
        {
        // 7. It's a palindrome
        System.out.println("The string is a palindrome");
        } else 
        {
        // 7. Not a palindrome
        System.out.println("The string is not a palindrome");
        }

        sc.close();
    }
}