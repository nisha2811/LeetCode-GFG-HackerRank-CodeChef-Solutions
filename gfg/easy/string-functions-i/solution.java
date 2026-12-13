class Solution 
{
    public String trim(String s1)
    {
        // code here
        return s1.trim();    
    }

    public int exists(String s1, String s2) 
    {
        // code here
       return s1.indexOf(s2);
    }

        
    public String titleIt(String s1)
    {
        // code here
        StringBuilder result = new StringBuilder();
        boolean capitalizeNext = true;
        for (char c : s1.toCharArray()) 
        {
            if (Character.isWhitespace(c))
            {
                capitalizeNext = true;
                result.append(c);
            } else if (capitalizeNext) 
            {
                result.append(Character.toUpperCase(c));
                capitalizeNext = false;
            } 
            else 
            {
                result.append(c);
            }
        }
        return result.toString();
    }
        

    public String casesSwap(String s1) 
    {
        // code here
        StringBuilder result = new StringBuilder();
        for (char c : s1.toCharArray()) 
        {
            if (Character.isUpperCase(c)) 
            {
                result.append(Character.toLowerCase(c));
            } 
            else if (Character.isLowerCase(c)) 
            {
                result.append(Character.toUpperCase(c));
            } 
            else 
            {
                result.append(c);
            }
        }
        return result.toString();
    }
}