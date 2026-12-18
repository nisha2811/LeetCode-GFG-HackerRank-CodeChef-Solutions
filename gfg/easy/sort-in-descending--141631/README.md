# Sort in Descending

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array  **arr[]**  of integers, sort the array in  **descending**  order, driver code will print arr to verify the solution.

 **Examples :** 

```
Input: arr = [324, 5, 2, 2]
Output: 324 5 2 2
```

```
Input: arr = [54, 43, 2, 1, 5]
Output: 54 43 5 2 1
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-18T06:32:56.234Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sort-in-descending--141631/1)