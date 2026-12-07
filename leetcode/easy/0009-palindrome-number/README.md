# Palindrome Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer `x`, return `true` if `x` is a  **palindrome**, and `false` otherwise.

 

Original
Java
 **Example 1:** 

```
Input: x = 121
Output: true
Explanation: 121 reads as 121 from left to right and from right to left.

```

 **Example 2:** 

```
Input: x = -121
Output: false
Explanation: From left to right, it reads -121. From right to left, it becomes 121-. Therefore it is not a palindrome.

```

 **Example 3:** 

```
Input: x = 10
Output: false
Explanation: Reads 01 from right to left. Therefore it is not a palindrome.

```

 

 **Constraints:** 

- -231 <= x <= 231 - 1

 

 **Follow up:**  Could you solve it without converting the integer to a string?

## Solution

**Language:** Java  
**Runtime:** 15 ms (beats 31.30%)  
**Memory:** 44.9 MB (beats 97.74%)  
**Submitted:** 2026-12-07T09:18:37.102Z  

```java
class Solution 
{
    public boolean isPalindrome(int x)
    {
        /* ------ Convert to String ------*/
        String s = String.valueOf(x);
        int left = 0; 
        int right = s.length() - 1;
        while(left < right)
        {
            if(s.charAt(left++) != s.charAt(right--))
            {
                return false;
            }
        }
        return true;


        // if (x < 0 || (x % 10 == 0 && x != 0))
        // {
        //     return false;
        // }
        // int reverse = 0;
        // while(x > reverse)
        // {
        //     reverse = reverse * 10 + x % 10;
        //     x /= 10;
        // }
        // return (x == reverse || x == reverse / 10);


        /* ------ USING STRING BUILDER ------ */
        // String s = String.valueOf(x);
        // String reverse = new StringBuilder(s).reverse().toString();
        // return s.equals(reverse);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/palindrome-number/)