package Week16;
import java.util.Scanner;


/**
 * Write a description of class Question1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question1
{
    public static void main(String[] args)
    {
        Scanner scan  =  new Scanner (System.in);
        // Take first string 
        System.out.println("enter first string");
        String str1 = scan.nextLine();
        // Take second string 
        System.out.println("enter Second string");
        String str2 = scan.nextLine();
        // concatenate the strings
        String combined = str1.concat(str2);
        System.out.println("Combined string:"+ combined);
        // Take third string for the comparision 
        System.out.println("enter third string");
        String str3 = scan.nextLine();
        //compare using equals 
        if(combined.equals(str3))
        {
            System.out.println("The combined string is equal to the third string.");
        }
        else
        {
            System.out.println("The combined string  is not equal to the third string.");
        }
        scan.close();
    }
}