class Person 
{
	String name="Sam";
	void displayname()
	{
		System.out.println("Name is "+name);
	}
}
class Student extends Person
{
	String role="Student";
	void roledisplay()
	{
		System.out.println("Role is "+role);
	}
}
class fulltime extends Student
{
	String type="Fulltime";
	void displaytype()
	{
		System.out.println("Full time or half time : "+type);	
	}
}

class Main11
{
	public static void main(String args[])
	{
		Student s=new Student();
		s.displayname();
		s.roledisplay();
		fulltime f=new fulltime();
		f.displaytype();
	}
}