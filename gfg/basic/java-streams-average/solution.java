import java.util.*;
import java.util.stream.*;

class Solution 
{
    public double streamAverage(int[] arr) 
    {
        // code here
        double average = Arrays.stream(arr).average().orElse(0.0);  
        return average;
    }

    public int streamMin(int[] arr) 
    {
        // code here
        int minimum = Arrays.stream(arr).min().orElse(-1);
        return minimum;
    }

        
    public int streamMax(int[] arr)
    {
        // code here
        int maximum = Arrays.stream(arr).max().orElse(-1);
        return maximum;
    }
        

    public int streamSum(int[] arr) 
    {
        // code here
        int sum = Arrays.stream(arr).sum();
        return sum;
    }

    public int streamFilter(int[] arr) 
    {
        // code here
        int filter = Arrays.stream(arr).filter(i -> i % 2 != 0).max().orElse(-1);
        return filter;
    }
}