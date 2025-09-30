class Product {
    int pcode;
    String pname;
    int price;

    void read(int x, String s, int y) {
        pcode = x;
        pname = s;
        price = y;
    }

    void display() {
        System.out.println("**********************");
        System.out.println("Product Code: " + pcode + "\nProduct Name: " + pname + "\nProduct Price: " + price);
    }

    int getPrice() {
        return price;
    }
}

public class Main1 {
    public static void main(String[] args) {
        Product product1 = new Product();
        Product product2 = new Product();
        Product product3 = new Product();

        product1.read(1221, "Pen", 100);
        product2.read(1222, "Book", 200);
        product3.read(1223, "Pencil", 50);

        product1.display();
        product2.display();
        product3.display();

        
        Product cheapestProduct = product1;
        if (product2.getPrice() < cheapestProduct.getPrice()) {
            cheapestProduct = product2;
        }
        if (product3.getPrice() < cheapestProduct.getPrice()) {
            cheapestProduct = product3;
        }

        System.out.println("\nProduct with the lowest price:");
        cheapestProduct.display();
    }
}
