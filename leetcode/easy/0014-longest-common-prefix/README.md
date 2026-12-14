# Longest Common Prefix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string `""`.

 

Original
Java
 **Example 1:** 

```
Input:String[] strs = new String[]{"flower", "flow", "flight"};Output: "fl"

```

 **Example 2:** 

```
Input:String[] strs = new String[]{"dog", "racecar", "car"};Output: ""
Explanation: There is no common prefix among the input strings.

```

 

 **Constraints:** 

- 1 <= strs.length <= 200
- 0 <= strs[i].length <= 200
- strs[i] consists of only lowercase English letters if it is non-empty.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 61.27%)  
**Memory:** 42.5 MB (beats 76.61%)  
**Submitted:** 2026-12-14T09:53:22.473Z  

```java
class Solution
{
    public String longestCommonPrefix(String[] strs) 
    {
        for(int i = 0; i < strs[0].length(); i++)
        {
            char currentChar = strs[0].charAt(i);
            for(int j = 1; j < strs.length; j++)
            {
                if(i == strs[j].length() || strs[j].charAt(i) != currentChar)
                {
                    return strs[0].substring(0, i);
                }
            }
        }  
        return strs[0];  

        // StringBuilder sb = new StringBuilder();
        // Arrays.sort(strs);
        // String first = strs[0];
        // String last = strs[strs.length - 1];
        // for(int i = 0; i < Math.min(first.length(), last.length()); i++)
        // {
        //     if(first.charAt(i) != last.charAt(i))
        //     {
        //         return sb.toString();
        //     }
        //     sb.append(first.charAt(i));
        // }
        // return sb.toString();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-common-prefix/)