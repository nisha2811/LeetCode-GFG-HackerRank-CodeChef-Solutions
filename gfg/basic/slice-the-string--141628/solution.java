class Solution 
{
    public String sliceString(String s) 
    {
        // code here
        // return s[1 : -1];
        
        String subString = "";
        if(s.length() > 1)
        {
            for(int i = 1; i < s.length() -1; i++)
            {
                subString = subString + s.charAt(i);
            }
        }
        return subString;
    }
}