class Area
{
	double fa;
 	void findarea(int a)
	{
		fa=a*a;
		System.out.println("Area of Square : "+fa+"sq.cm");
	}
	void findarea(int f, int b)
	{
		fa=f*b;
		System.out.println("Area of Rectangle : "+fa+"sq.cm");
	}
	void findarea(double r)
	{
		fa=Math.PI*r*r;
		System.out.println("Area of Circle : "+fa+"sq.cm");
	}
	void findarea(double b, double h)
	{
		fa=(1/2)*b*h;
		System.out.println("Area of Triangle : "+fa+"sq.cm");
	}
}
class Main
{
	public static void main(String args[])
	{
		Area a1=new Area();
		a1.findarea(3);
		a1.findarea(4,5);
		a1.findarea(5.5);
		a1.findarea(6.5,7.5);
	}
}