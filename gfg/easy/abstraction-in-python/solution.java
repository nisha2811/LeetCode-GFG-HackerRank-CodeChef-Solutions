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