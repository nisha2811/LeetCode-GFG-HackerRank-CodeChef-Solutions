class Solution 
{
    static int checkString(String s) 
    {
        // code here
        int vcount = 0;
        int ccount = 0;
        for(int i : s.toCharArray())
        {
            if(i == 'a' || i == 'e' || i == 'i' || i == 'o' || i == 'u')
            {
                vcount++;
            }
            else
            {
                ccount++;
            }
        }
        if(vcount > ccount)
        {
            return 1;
        }
        else if (vcount < ccount)
        {
            return -1;
        }
        else
        {
            return 0;
        }
    }
}