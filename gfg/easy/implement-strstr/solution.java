class Solution 
{
    int firstOccurence(String txt, String pat) 
    {
        // code here
        for(int i = 0; i < txt.length(); i++)
        {
            if(txt.contains(pat))
            {
                return txt.indexOf(pat);
            }
        }
        return -1;
    }
}