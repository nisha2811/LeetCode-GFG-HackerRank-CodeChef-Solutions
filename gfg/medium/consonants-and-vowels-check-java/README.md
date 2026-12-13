# consonants-and-vowels-check-java

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T13:57:57.768Z  

```java
class Solution 
{
    static int checkString(String s) 
    {
        // code here
        int vcount = 0;
        int ccount = 0;
        for(int i : s.toCharArray())
        {
            if(i == 'a' || i == 'e' || i == 'i' || i == 'o' || i == 'u')
            {
                vcount++;
            }
            else
            {
                ccount++;
            }
        }
        if(vcount > ccount)
        {
            return 1;
        }
        else if (vcount < ccount)
        {
            return -1;
        }
        else
        {
            return 0;
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/consonants-and-vowels-check-java/1)