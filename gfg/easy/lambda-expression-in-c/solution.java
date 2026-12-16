import java.util.function.*;

class Solution 
{
    public static int square(int n) 
    {
        // code here
        Function<Integer, Integer> result = x -> x * x;
        return result.apply(n);
    }
}