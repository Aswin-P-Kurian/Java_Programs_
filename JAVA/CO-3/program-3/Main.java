interface Shape
{
void area();
void perimeter();
}
class Circle implements Shape
{
public void area()
{
System .out.println("Circle Area..");
}
public void perimeter()
{
System .out.println("Circle Perimeter..");
}
}
class Rectangle implements Shape
{
public void area()
{
System .out.println("Rectangle Area...");
}
public void perimeter()
{
System .out.println("Rectangle Perimeter...");
}
}
class Main
{
public static void main(String[] args)
{
Circle c= new Circle();
c.area();
c.perimeter();
Rectangle r= new Rectangle();
r.area();
r.perimeter();
}
}