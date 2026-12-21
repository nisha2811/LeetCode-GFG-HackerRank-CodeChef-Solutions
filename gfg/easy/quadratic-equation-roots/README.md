# Quadratic Equation Roots

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a quadratic equation **ax2 + bx + c = 0**, find its roots. If the equation has real roots, then return floor value of each root in decreasing order, If the roots are imaginary return **-1**, the driver code will print **Imaginary**.

 **Examples:** 

```
Input: a = 1, b = -2, c = 1
Output: [1, 1]
Explanation: Roots of equation x2-2x+1 are 1 and 1.
``` ```
Input: a = 1, b = -7, c = 12
Output: [4, 3]
Explanation: Roots of equation x2 - 7x + 12 are 4 and 3.
```

## Solution

**Language:** Java  
**Runtime:** 0.12 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T06:20:48.863Z  

```java
class Solution 
{
    public ArrayList<Integer> quadraticRoots(int a, int b, int c) 
    {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        int d = b * b - 4 * a * c;
        if(d < 0)
        {
            list.add(-1);
            return list;
        }
        double x1 = (-b + Math.sqrt(d)) / (2 * a);
        double x2 = (-b - Math.sqrt(d)) / (2 * a);
        
        int f1 = (int) Math.floor(x1);
        int f2 = (int) Math.floor(x2);
        
        if(f1 >= f2)
        {
            list.add(f1);
            list.add(f2);
        }
        else
        {
            list.add(f2);
            list.add(f1);
        }
        return list;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/quadratic-equation-roots/1)