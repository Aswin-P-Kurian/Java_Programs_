import java.util.Scanner;
import java.util.Arrays;
class Main
{
	public static void main(String args[])
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the limit:");
		int n = scanner.nextInt();
		scanner.nextLine();
		String language[] = new String[n];
		System.out.println("Enter the name of Programming Languages:");
		for(int i=0;i<n;i++)
	{
		language[i] = scanner.nextLine();
	}
	Arrays.sort(language);
	System.out.println("Programming Languages:");
	for(int i=0;i<n;i++)
	{
	System.out.println(language[i]);	
	}	
	}
}