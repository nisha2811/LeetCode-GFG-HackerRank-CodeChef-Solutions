class Solution 
{
    public int strStr(String haystack, String needle)
    {
        return haystack.indexOf(needle);
        

        // for(int i=0; j = needle.length(); j <= haystack.length(); i++, j++)
        // {
        //     if(haystack.substring(i,j).equals(needle))
        //     {
        //         return i;
        //     }
        // }
        // return -1;


        // if(haystack.length() < needle.length())
        // {
        //     return -1;
        // }
        // for(int i = 0; i <= haystack.length() - needle.length(); i++)
        // {
        //     if(haystack.sustring(i, i + needle.length()).equals(needle))
        //     {
        //         return i;
        //     }
        // }
        // return -1;
    }
}