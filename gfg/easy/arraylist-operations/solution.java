import java.util.*;

class Solution 
{
    public void add(ArrayList<Integer> a, int x) 
    {
        // code here
        a.add(x);    
    }

    public int remove(ArrayList<Integer> a) 
    {
        // code here
        if(a.isEmpty() || a == null)
        {
            return -1;
        }
        return a.remove(a.size()-1);
        // a.removeLast();
    }

        
    public int get(ArrayList<Integer> a, int index)
    {
        // code here
        if (a == null || a.isEmpty() || index < 0 || index >= a.size())
        {
            return -1;
        }
        return a.get(index);
    }
        

    public void reverse(ArrayList<Integer> a) 
    {
        // code here
        Collections.reverse(a);
        
    }

    public void sort(ArrayList<Integer> a) 
    {
        // code here
        Collections.sort(a);
    }
    
    // public void sortDesc(ArrayList<Integer> a) 
    // {
    //     // code here
    //     Collections.sort(a);
    //     Collections.reverse(a);
    // }

    public int size(ArrayList<Integer> a) 
    {
        // code here
        return a.size();
    }
    
    // public static void print(ArrayList<Integer> a)
    // {
    //     for (int i : a)
    //     {
    //         System.out.print(i + " ");
    //     } 
    // }
}