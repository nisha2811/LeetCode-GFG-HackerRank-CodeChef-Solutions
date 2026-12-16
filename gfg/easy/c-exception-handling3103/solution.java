import java.util.*;

class Solution 
{
    public int findMin(int a, int b) 
    {
        //code here
        ArrayList<Integer> list = new ArrayList<>();

        int addition = a + b;
        list.add(addition);

        int subtraction = a - b;
        list.add(subtraction);

        int multiplication = a * b;
        list.add(multiplication);

        try 
        {
            int division = Math.floorDiv(a, b);
            list.add(division);
        } 
        catch (ArithmeticException ex)
        {
            // Ignore division when b is 0
        }

        int min = list.stream().min(Integer::compare).orElseThrow();
        return min;
    }
}