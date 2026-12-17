import java.math.BigInteger;

class Solution 
{
    public static BigInteger fib(int n)
    {
        // code here
        if(n <= 1)
        {
            return  BigInteger.valueOf(n);
        }
        
        BigInteger a = BigInteger.ZERO;
        BigInteger b = BigInteger.ONE;
        for(int i = 2; i <= n; i++)
        {
            BigInteger c = a.add(b);
            a = b;
            b = c;
        }
        return b;
    }
}