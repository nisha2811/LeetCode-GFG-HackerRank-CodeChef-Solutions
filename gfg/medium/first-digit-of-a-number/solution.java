import java.util.*;

class Solution 
{
    public int firstDigit(int n)
    {
        // code here
        List<Integer> list = new ArrayList<>();
        while(n > 0)
        {
            list.add(n % 10);
            n /= 10;
        }
        Collections.reverse(list);
        return list.get(0);
        
        // while(n >= 10)
        // {
        //     n = n/10;
        // }
        // return n;
        
        // int last = 0;
        // while(n > 0)
        // {
        //     last = n % 10;
        //     n = n/10;
        // }
        // return last;
    }
}