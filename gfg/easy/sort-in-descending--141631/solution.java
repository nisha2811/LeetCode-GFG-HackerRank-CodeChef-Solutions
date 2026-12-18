import java.util.*;

class Solution
{
    public void sortInDesc(int[] arr) 
    {
        // code here
        Arrays.sort(arr);
        for(int i = 0, j = arr.length - 1; i < j; i++, j--)
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
}