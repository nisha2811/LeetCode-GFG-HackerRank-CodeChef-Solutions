# Reverse String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s**, reverse the string.

 **Examples:** 

```
Input: s = "Geeks"
Output: "skeeG"

``` ```
Input: s = "for"
Output: "rof"
``` ```
Input: s = "a"
Output: "a"
```

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T07:21:21.588Z  

```java
import java.util.*;

class Solution 
{
    public static String reverseString(String s) 
    {
        // code here
        StringBuilder sb = new StringBuilder(s);
        return sb.reverse().toString();
        
        
        // char[] c = s.toCharArray();
        // int left = 0;
        // int right = c.length - 1;
        // while(left < right)
        // {
        //     char temp = c[left];
        //     c[left] = c[right];
        //     c[right] = temp;
        //     left++;
        //     right--;
        // }
        // String reversed = new String(c);
        // return reversed;
        
        
        //  StringBuilder sb = new StringBuilder();
        //  for(int i=s.length()-1; i>=0; i--)
        //  {
        //      sb.append(s.charAt(i));
        //  }
        //  return sb.toString();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/reverse-a-string/1)