import java.util.Scanner;
class Person
{
    String name;
    Person(String n)
{
this.name=n;
}
  
void displayname()
  {
        System.out.println("Name is "+name);
    }
}

class Student extends Person
{
    String role;
    Student(String n,String x)
    {
	super(n);
        this.role=x;
    }
void displayrole()
	{
		System.out.println("Role is "+role);
	}
}
class Fulltime extends Student //multi-level inheritence
{
    String type;
    Fulltime(String n, String x, String y)
    {
        super(n,x);
        this.type=y;
    }
    void displaytype()
    {
        System.out.println("Fulltime or Halftime: "+type);
    }
}
class Main
{
    public static void main(String args[])
    {
        Scanner ob=new Scanner(System.in);
        System.out.println("\n Enter the name:");
        String n=ob.nextLine();
        System.out.println("\n Enter the role:");
        String x=ob.nextLine();
        System.out.println("\n Fulltime or Halftime:");
        String y=ob.nextLine();
        Fulltime s=new Fulltime(n,x,y);
	s.displayname();
	s.displayrole();
	s.displaytype();
    }
}

