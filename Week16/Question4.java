package Week16;


/**
 * Write a description of class Question4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question4
{
    public static void main(String[] args) 
    {
        String text = " heLLO woRLD java proGRAMMING ";
        
        // Remove extra spaces from beginning and end
        String trimmedString = text.trim();
        
        // string in uppercase
        System.out.println("String in Uppercase:" +trimmedString.toUpperCase());
        //string in lowercase
        System.out.println("String in Lowercase:"+trimmedString.toLowerCase());
        // Split words (handles multiple spaces)
        String[] words = trimmedString.split("\\s+");

        // StringBuilder to store result
        StringBuilder sb = new StringBuilder();

        // Convert each word to Title Case
        for (int i = 0; i < words.length; i++) 
        {
            String first = words[i].substring(0, 1).toUpperCase(); // First letter capital
            String rest = words[i].substring(1).toLowerCase(); // Remaining letters small
            sb.append(first).append(rest).append(" ");
        }

        // Print final result
        System.out.println("Original String: " + text);
        System.out.println("Title Case: " + sb.toString().trim());
    }
}