import java.util.*;

class Solution 
{
    public static String reverseString(String s) 
    {
        // code here
        StringBuilder sb = new StringBuilder(s);
        return sb.reverse().toString();
        
        
        // char[] c = s.toCharArray();
        // int left = 0;
        // int right = c.length - 1;
        // while(left < right)
        // {
        //     char temp = c[left];
        //     c[left] = c[right];
        //     c[right] = temp;
        //     left++;
        //     right--;
        // }
        // String reversed = new String(c);
        // return reversed;
        
        
        //  StringBuilder sb = new StringBuilder();
        //  for(int i=s.length()-1; i>=0; i--)
        //  {
        //      sb.append(s.charAt(i));
        //  }
        //  return sb.toString();
    }
}