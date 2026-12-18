class Solution 
{
    public static ArrayList<Integer> fillArrayList(int arr[]) 
    {
        // Your code here
        ArrayList<Integer> list = new ArrayList<>();
        for(int n : arr)
        {
            list.add(n);
        }
        return list;
    }
}