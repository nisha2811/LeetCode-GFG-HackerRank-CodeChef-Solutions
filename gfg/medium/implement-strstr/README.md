# implement-strstr

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** 0.13 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T09:11:03.307Z  

```java
class Solution 
{
    int firstOccurence(String txt, String pat) 
    {
        // code here
        // for(int i = 0; i < txt.length(); i++)
        // {
        //     if(txt.contains(pat))
        //     {
        //         return txt.indexOf(pat);
        //     }
        // }
        // return -1;
        
        // StringBuilder sb = new StringBuilder(txt ) ;
        // return txt.indexOf(pat );
        
        for (int i = 0; i <= txt.length() - pat.length(); i++) 
        {
            int j;
            for (j = 0; j < pat.length(); j++) 
            {
                if (txt.charAt(i + j) != pat.charAt(j)) 
                {
                    break;
                }
            }
            if (j == pat.length()) 
            {
                return i;
            }
        }
        return -1;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/implement-strstr/1)