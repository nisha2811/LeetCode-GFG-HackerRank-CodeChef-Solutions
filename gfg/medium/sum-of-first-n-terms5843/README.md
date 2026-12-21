# sum-of-first-n-terms5843

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** 0.06 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T06:39:06.641Z  

```java
class Solution 
{
    int sumOfSeries(int n) 
    {
        // code here
        // int sum = 0;
        // for(int i=1; i<=n; i++)
        // {
        //     sum = sum + (i*i*i);
        // }
        // return sum;
        
        if(n == 0)
        {
            return 0;
        }
        return n*n*n + sumOfSeries(n - 1);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-first-n-terms5843/1)