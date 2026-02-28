package Week16;
import java.util.*;


/**
 * Write a description of class question3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question3
{
    public static void main(String[] args)
    {
        Scanner scan  =  new Scanner (System.in);
        
        // input the main string
        System.out.print("enter a string:");
        String str = scan.nextLine();
        
        // 1. retrive charecter at a given index
        System.out.println("enter index to get characters:");
        int index = scan.nextInt();
        scan.nextLine();
        
        if (index >= 0 && index < str.length())
        {
            char ch = str.charAt(index);
            System.out.println("Character at index " +index + " is:" +ch);
        }
        else
        {
            System.out.println("invalid index");
        }
        //2.find first occurence of a charecter
        System.out.print("enter a charecter to find:");
        char searchChar = scan.next().charAt(0);
        
        int pos = str.indexOf(searchChar);
        if(pos  != -1)
        {
            System.out.println("first occurence of " + searchChar + " is at index:" +pos);
        }
        else
        {
            System.out.println("Character not found");
        }
        scan.nextLine();
        //3. check if string contains a word to uppercase System. out.print("enter a word to search: ");
        System.out.println("enter a word to search: ");
        String word= scan. nextLine() ;
        if (str. contains (word)) 
        {
            int wordIndex = str. indexOf (word);
            System.out.println("the word is found at index" + wordIndex);
        } 
        else 
        {
            System.out.println("the word is not found in the string.");
        }
        scan.close();
    }
}