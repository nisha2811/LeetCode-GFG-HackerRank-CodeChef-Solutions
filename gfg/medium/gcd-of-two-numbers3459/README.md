# gcd-of-two-numbers3459

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** 0.07 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T06:33:38.246Z  

```java
class Solution
{
    public static int gcd(int a, int b)
    {
        // code here
        // if (a == 0 || b == 0)
        // {
        //     return Math.max(a,b);
        // }
        // int result = Math.min(a, b);
        // while(result > 0)
        // {
        //     if(a % result == 0 && b % result == 0)
        //     {
        //         break;
        //     }
        //     result--;
        // }
        // return result;
        while (b != 0)
        {
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/gcd-of-two-numbers3459/1)