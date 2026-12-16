# Lambda Expression

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You need to use lambda expression to calculate square of a given number  **n**.

 **Examples :** 

```
Input: n = 5 
Output: 25
```

```
Input: n = 6
Output: 36

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-16T06:50:50.770Z  

```java
import java.util.function.*;

class Solution 
{
    public static int square(int n) 
    {
        // code here
        Function<Integer, Integer> result = x -> x * x;
        return result.apply(n);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/lambda-expression-in-c/1)