class Solution 
{
    int sumOfSeries(int n) 
    {
        // code here
        // int sum = 0;
        // for(int i=1; i<=n; i++)
        // {
        //     sum = sum + (i*i*i);
        // }
        // return sum;
        
        if(n == 0)
        {
            return 0;
        }
        return n*n*n + sumOfSeries(n - 1);
    }
}