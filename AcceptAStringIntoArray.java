/*   Q5. Problem: Accept n strings into an array.  
For each string: Reverse manually. Shift each character by 2 in the ASCII table (e.g., a → c, y 
→ {) without using built-in functions. Store encrypted strings in a second array. Then 
decrypt by reversing the process to recover original strings. Key Challenges: Manual ASCII 
manipulation. Maintaining two arrays (original vs encrypted). Verifying correctness by 
comparing decrypted with original.  */
import java.util.*;
public class AcceptAStringIntoArray
{
         public static void main(String args[])
         {
             Scanner sc=new Scanner(System.in);
             String s="abcd";//sc.nextLine();
        
             char ch[]=new char[s.length()];
             char inch[]=new char[s.length()];

            for(int i=0;i<s.length();i++)
            {
                ch[i]=s.charAt(i);
                inch[i]=((char)(ch[i]+2));
            }
             
            for(int i=0;i<s.length();i++)
            {
                System.out.println(ch[i]  +"   "+inch[i] );
            }
        }
}
          