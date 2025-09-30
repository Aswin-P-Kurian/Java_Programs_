class Person
{
String name;
int age;
String city;
String gender;
	void read(String s,int x)
	{ 
	name=s;
	age=x;
	city="Mala";
	gender="Male";
	}
	void display()
	{
	System.out.println("Name:"+name+"\nAge:"+age+"\nCity:"+city+"\nGender:"+gender);
	}
	
}
public class Main
{
	public static void main(String[] args)
	{
	Person person1=new Person();
		person1.read("Achu",22);
		person1.display();
	}
}