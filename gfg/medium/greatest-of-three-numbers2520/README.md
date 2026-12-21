# greatest-of-three-numbers2520

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T06:43:23.547Z  

```java
import java.util.Scanner;

class GFG 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // code here
        // if(a>b && a>c)
        // {
        //     System.out.print(a);
        // }
        // else if(b>a && b>c)
        // {
        //     System.out.print(b);
        // }
        // else
        // {
        //     System.out.print(c);
        // }
        
        System.out.print(Math.max(Math.max(a,b),c));
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/greatest-of-three-numbers2520/1)