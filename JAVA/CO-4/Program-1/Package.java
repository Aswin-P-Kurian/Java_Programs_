import java.util.Scanner;

interface Areaof {
    int area();
}

class Rectangle implements Areaof {
    private int length, width;

    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    public int area() {
        return length * width;
    }
}

class Triangle implements Areaof {
    private int base, height;

    public Triangle(int base, int height) {
        this.base = base;
        this.height = height;
    }

    public int area() {
        return (int) (0.5 * base * height);
    }
}

class Square implements Areaof {
    private int side;

    public Square(int side) {
        this.side = side;
    }
    public int area() {
        return side * side;
    }
}

class Circle implements Areaof {
    private int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

   
    public int area() {
        return (int) (Math.PI * radius * radius);
    }
}

public class Package {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the length and width of the rectangle:");
        int length = scanner.nextInt();
        int width = scanner.nextInt();
        Rectangle rectangle = new Rectangle(length, width);
        System.out.println("Area of Rectangle :- " + rectangle.area());

        System.out.println("Enter the base and height of the triangle:");
        int base = scanner.nextInt();
        int height = scanner.nextInt();
        Triangle triangle = new Triangle(base, height);
        System.out.println("Area of Triangle :- " + triangle.area());

        System.out.println("Enter the side of the square:");
        int side = scanner.nextInt();
        Square square = new Square(side);
        System.out.println("Area of Square :- " + square.area());

        System.out.println("Enter the radius of the circle:");
        int radius = scanner.nextInt();
        Circle circle = new Circle(radius);
        System.out.println("Area of Circle :- " + circle.area());
    }
}
