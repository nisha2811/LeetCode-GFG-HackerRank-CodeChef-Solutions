# first-digit-of-a-number

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T05:40:40.008Z  

```java
import java.util.*;

class Solution 
{
    public int firstDigit(int n)
    {
        // code here
        List<Integer> list = new ArrayList<>();
        while(n > 0)
        {
            list.add(n % 10);
            n /= 10;
        }
        Collections.reverse(list);
        return list.get(0);
        
        // while(n >= 10)
        // {
        //     n = n/10;
        // }
        // return n;
        
        // int last = 0;
        // while(n > 0)
        // {
        //     last = n % 10;
        //     n = n/10;
        // }
        // return last;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/first-digit-of-a-number/1)