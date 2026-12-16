# Exception Handling

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integers  **a**  and  **b**, perform each of the following arithmetic operations: addition (+), subtraction (-), multiplication (*), and floor division (/). Return the minimum value obtained from these operations as a.

- Do not consider division while finding minimum if b is 0.
- You must use exception handling to avoid division by 0.

 **Examples:** 

```
Input: a = 5, b = -5
Output: -25
Explanation:
5+(-5) = 0,
5-(-5) = 10,
5*(-5) = -25,
5/(-5) = -1.
Minimum of all is 5*(-5) = -25.
```

```
Input: a = 5, b = 0
Output: 0
Explanation:
5+0 = 5,
5-0 = 5,
5*0 = 0,
5/0 = Undefined (Creates Arithmetic Exception so we ignore this).
Minimum of all is 5*0 = 0.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-16T07:10:27.019Z  

```java
import java.util.*;

class Solution 
{
    public int findMin(int a, int b) 
    {
        //code here
        // ArrayList<Integer> list = new ArrayList<>();

        // int addition = a + b;
        // list.add(addition);

        // int subtraction = a - b;
        // list.add(subtraction);

        // int multiplication = a * b;
        // list.add(multiplication);

        // try 
        // {
        //     int division = Math.floorDiv(a, b);
        //     list.add(division);
        // } 
        // catch (ArithmeticException ex)
        // {
        //     // Ignore division when b is 0
        // }

        // int min = list.stream().min(Integer::compare).orElseThrow();
        // return min;
        
        
        int min = Math.min(a + b, a - b);
        min = Math.min(min, a * b);
        try
        {
            min = Math.min(min, Math.floorDiv(a,b));
        }
        catch(ArithmeticException ex)
        {
                
        }
        return min;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/c-exception-handling3103/1)