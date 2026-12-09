# print-numbers-with-specific-conditions

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T05:41:35.865Z  

```java
import java.util.*;

class Solution 
{
    public ArrayList<Integer> printNumbers(int n) 
    {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=1; i<=n; i++)
        {
            if(i % 7 == 0)
            {
                break;
            }
            if(i % 3 == 0)
            {
                continue;
            }
            list.add(i);
        }
        return list;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/print-numbers-with-specific-conditions/1)