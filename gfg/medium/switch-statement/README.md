# switch-statement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T06:31:45.798Z  

```java
import java.util.Scanner;

class GFG 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
        switch(n)
        {
            case 1 : System.out.println("Stop");
                    break;
            case 2 : System.out.println("Standby");
                    break;
            case 3 : System.out.println("Go");
                    break;
            default : System.out.println("Unknown");
                    break;
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/switch-statement/1)