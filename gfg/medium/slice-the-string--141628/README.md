# slice-the-string--141628

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T14:25:35.015Z  

```java
import java.util.*;

class Solution 
{
    public String sliceString(String s) 
    {
        // code here
        String str = s.substring(1, s.length() - 1);
        return str;
        
        // String subString = "";
        // if(s.length() > 1)
        // {
        //     for(int i = 1; i < s.length() -1; i++)
        //     {
        //         subString = subString + s.charAt(i);
        //     }
        // }
        // return subString;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/slice-the-string--141628/1)