import java.util.Scanner;
class Person
{
    String name;
    String gender;
    String address;
    String age;
    Person(String n, String g, String a, String ag)
{
this.name=n;
this.gender=g;
this.address=a;
this.age=ag;
}
  
void display()
  {
        System.out.println("Name is "+name);
	System.out.println("Gender is "+gender);
	System.out.println("Address is "+address);
	System.out.println("Age is "age;
    }
}