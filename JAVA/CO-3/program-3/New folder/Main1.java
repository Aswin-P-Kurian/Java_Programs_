import java.util.Scanner;

interface Shape 
{
    void area();
    void perimeter();
}

class Circle implements Shape 
{
    double r;

    Circle(double r) 
    {
        this.r = r;
    }

    public void area() 
    {
        System.out.println("Area of circle : " + (Math.PI * r * r));
    }

    public void perimeter() 
    {
        System.out.println("Perimeter of circle : " + (2 * Math.PI * r));
    }
}

class Rectangle implements Shape 
{
    double l, b;

    Rectangle(double l, double b)
   {
        this.l = l;
        this.b = b;
    }

    public void area() 
    {
        System.out.println("Areaof rectangle : " + (l * b));
    }

    public void perimeter() 
   {
        System.out.println("Perimeter of rectangle : " + (2 * (l + b)));
    }
}

public class Main1
{
    public static void main(String[] args) 
	{
        Scanner scanner = new Scanner(System.in);
        
        while (true) 
	   {
            System.out.println("\nChoose one shape :");
            System.out.println("1. Circle");
            System.out.println("2. Rectangle");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            if (choice == 3) {
                System.out.println("Exiting from here...");
                break;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter radius: ");
                    double r = scanner.nextDouble();
                    Circle c = new Circle(r);
                    c.area();
                    c.perimeter();
                    break;
                case 2:
                    System.out.print("Enter length: ");
                    double l = scanner.nextDouble();
                    System.out.print("Enter breadth: ");
                    double b = scanner.nextDouble();
                    Rectangle re = new Rectangle(l, b);
                    re.area();
                    re.perimeter();
                    break;
                default:
                    System.out.println("Invalid choice. Please select again.");
            }
        }

        scanner.close();
    }
}
