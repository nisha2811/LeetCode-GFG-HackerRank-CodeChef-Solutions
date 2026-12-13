class Solution 
{
    public String concatReverse(String s1, String s2)
    {
        // code here
        String str = s1 + s2;
        String result = "";
        for(int i = str.length() - 1; i >= 0; i--)
        {
            result = result + str.charAt(i);   
        }
        return result;
    }
}