# taking-input

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T06:33:33.168Z  

```java
import java.util.Scanner;

class GFG {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s;
        int n;
        float f;
        int ff; // To Store floor of float variable f

        // code here
        s = sc.nextLine();
        n = sc.nextInt();
        f = sc.nextFloat();
        ff = (int) f;

        System.out.println(s);
        System.out.println(n);
        System.out.println(ff);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/taking-input/1)