# sum-of-first-n-terms5843

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-21T06:38:25.938Z  

```java
class Solution 
{
    int sumOfSeries(int n) 
    {
        // code here
        int sum = 0;
        for(int i=1; i<=n; i++)
        {
            sum = sum + (i*i*i);
        }
        return sum;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-first-n-terms5843/1)