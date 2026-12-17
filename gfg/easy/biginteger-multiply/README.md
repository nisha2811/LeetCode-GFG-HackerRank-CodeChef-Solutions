# BigInteger Multiply

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two BigIntegers  **a**  and  **b**. You have to multiply a and b.

 **Examples:** 

```
Input: a = 3, b = 4
Output: 12
Explanation: Multiplication of a and b is 12
```

```
Input: a = 8, b = 2 
Output: 16
Explanation: Multiplication of a and b is 16.
```

 **Constraints:** 
1 <=  a, b  <= 1030

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-17T05:55:32.579Z  

```java
import java.math.BigInteger;

class Solution 
{
    static BigInteger mul(BigInteger a, BigInteger b)
    {
        // code here
        return a.multiply(b);    
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/biginteger-multiply/1)