class CPU{
int price;
	CPU(int price)
	{
	this.price=price;
	}
	void display()
	{
	System.out.println(price);
	}
	
    class Processor
	{
        int ncore;
        String manufacture;

        Processor(int ncore, String manufacture) 
	{
            this.ncore = ncore;
            this.manufacture = manufacture;
        }

        void display() 
	{
            System.out.println("core=" + ncore);
            System.out.println("manufacture=" + manufacture);
        }
    	}
	static class RAM
	{
	int memory;
        String manufacturer;
	RAM(int memory, String manufacturer) 
	{
            this.memory = memory;
            this.manufacturer = manufacturer;
        }
	void display() 
	{
            System.out.println("Memory=" +memory);
            System.out.println("Manufacture=" +manufacturer);
        }
	}
	}
	
public class Maincpu
{
public static void main(String [] args)
	{
	CPU c=new CPU(30000);
	CPU.Processor p = c.new Processor(8, "Intel");
	CPU.RAM r = new CPU.RAM(16, "Corsair");
	c.display();
	p.display();
	r.display();
	}
}