import java.util.*;

class Solution 
{
    public String sliceString(String s) 
    {
        // code here
        String str = s.substring(1, s.length() - 1);
        return str;
        
        // String subString = "";
        // if(s.length() > 1)
        // {
        //     for(int i = 1; i < s.length() -1; i++)
        //     {
        //         subString = subString + s.charAt(i);
        //     }
        // }
        // return subString;
    }
}