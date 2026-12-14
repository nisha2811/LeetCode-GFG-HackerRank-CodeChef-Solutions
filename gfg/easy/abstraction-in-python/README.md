# Abstraction in OOP

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Implement classes  **Shape** and  **Square** to demonstrate abstraction.

- Shape is an abstract class with attribute color, a concrete method getColor() returning color and an abstract method getArea()
- Square inherits from Shape with attribute side (float), constructor with parameters color and side). The constructor calls super with color. The Square  class also has setter methods side, and method getArea() returning side * side.

 **Note:**  The driver code handles class instantiation and output printing.

 **Examples:** 

```
Input: color = "red", side = 5.0
Output: red 25.0
Explanation: Shape has color "red". Square inherits color "red", has side 5.0, and area 5.0 * 5.0 = 25.0.
```

```
Input: color = "blue", side = 2.5
Output: blue 6.25
Explanation: Shape has color "blue". Square inherits color "blue", has side 2.5, and area 2.5 * 2.5 = 6.25.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T06:07:47.768Z  

```java
abstract class Shape 
{
   // Code Here
    String color;
   
    Shape(String color)
    {
        this.color = color;
    }
    
    String getColor()
    {
        return color;   
    }
   
    abstract double getArea();
   
}

class Square extends Shape 
{
   // Code Here
    double side;
    
    Square(String color, double side)
    {
        super(color);
        this.side = side;
    }
    
    void setSide(double side)
    {
        this.side = side;
    }
    
    double getArea()
    {
        return side*side;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/abstraction-in-python/1)