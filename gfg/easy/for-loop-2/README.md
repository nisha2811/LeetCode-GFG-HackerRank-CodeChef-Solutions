# Even Positioned Characters in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s**, return a string containing all characters present at even indices (0, 2, 4,...). The characters must appear in the same order as in the original string.

 **Examples:** 

```
Input: s = "Geeks"
Output: Ges
Explanation: The characters at even indices 0, 2 and 4 are G, e and s, respectively.
``` ```
Input: s = "DoctorPhenomenal"
Output: DcoPeoea
Explanation: The characters at even indices are collected in their original order.
```

## Solution

**Language:** Java  
**Runtime:** 0.12 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T09:17:15.529Z  

```java
class Solution
{
    public String getEvenCharacters(String s) 
    {
        // code here
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++)
        {
            if(i % 2 == 0)
            {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/for-loop-2/1)