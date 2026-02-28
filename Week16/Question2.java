package Week16;
import java.util.*;


/**
 * Write a description of class Question2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question2
{
    public static void main(String[] args)
    {
        Scanner scan  =  new Scanner (System.in);
        // Take input string 
        System.out.println("enter first string");
        String input = scan.nextLine();
        //remove any leading and trailing whitespaces
        String trimmed = input.trim();
        System.out.println("after trim:"+ trimmed);
        
        // abstract the substring containing only the first 10 characters
        if(trimmed.length() >=10)
        {
            String sub = trimmed.substring(0,10);
            System.out.println("first 10 characters:" + sub);
        }
        else
        {
            System.out.println("String has less than 10 characters");
            System.out.println("Substring:" + trimmed);
        }
        // list the string into a list of characters and print them individually
        String [] words = trimmed.split("");
        System.out.println("Words in the string");
        for(String word:words)
        {
            System.out.println(word);
        }
        scan.close();
        }
}