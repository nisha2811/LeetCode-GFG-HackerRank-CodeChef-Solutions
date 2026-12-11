class Solution 
{
    public int arraySum(int arr[]) 
    {
        // code here
        int sum = 0;
        for(int i : arr)
        {
            sum = sum + i;
        }
        return sum;
    }
}
