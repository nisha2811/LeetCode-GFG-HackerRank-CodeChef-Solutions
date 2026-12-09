# java-loops-set-11726

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T05:32:57.875Z  

```java
import java.util.Scanner;

class GFG 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
        for(int i = 2; n > i/2; i+=2)
        {
            System.out.print(i + " ");
        }
        System.out.print(n*2);

        sc.close();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/java-loops-set-11726/1)