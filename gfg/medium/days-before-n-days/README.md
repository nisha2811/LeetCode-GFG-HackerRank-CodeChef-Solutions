# days-before-n-days

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T05:27:48.883Z  

```java
class Solution
{
    public int nthDay(int d, int n)
    {
        // code here
        int back = n % 7;
        int result = (d - back + 7) % 7;
        return result;
        
        // n = n % 7;
        // int result = d - n;
        // if(result >= 0)
        // {
        //     return result;
        // }
        // else
        // {
        //     return (result + 7) % 7;
        // }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/days-before-n-days/1)