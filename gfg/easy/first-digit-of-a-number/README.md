# First Digit of Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number  **n,** find the first digit of the number.

 **Examples:** 

```
Input: n = 123
Output: 1

```

```
Input: n = 976
Output: 9
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T05:34:15.892Z  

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
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/first-digit-of-a-number/1)