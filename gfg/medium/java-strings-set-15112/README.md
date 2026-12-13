# java-strings-set-15112

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T14:31:11.490Z  

```java
class Solution 
{
    public String concatReverse(String s1, String s2)
    {
        // code here
        String str = s1 + s2;
        String result = "";
        for(int i = str.length() - 1; i >= 0; i--)
        {
            result = result + str.charAt(i);   
        }
        return result;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/java-strings-set-15112/1)