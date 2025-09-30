import java.util.Scanner;

public class Main {
    static class Complex {
        int real;
        int img;

        
        Complex(int x, int y) {
            real = x;
            img = y;
            System.out.println("Constructor invoked...");
        }

       
        void read() {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter real part:");
            real = scanner.nextInt();
            System.out.println("Enter imaginary part:");
            img = scanner.nextInt();
            scanner.close();
        }

        
        void display() {
            System.out.println(real + " + " + img + "i");
        }
    }

    public static void main(String[] args) {
        Complex c1 = new Complex(2, 3); 
        c1.read(); 
        c1.display(); 
    }
}
