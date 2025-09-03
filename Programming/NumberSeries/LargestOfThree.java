import java.util.Scanner;
class LargestOfThree 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter 1st number");
		int a=scan.nextInt();
		System.out.println("Enter 2nd number");
		int b=scan.nextInt();
		System.out.println("Enter 3rd number");
		int c=scan.nextInt();
		
		int res= a>b?(a>c?a:c):(b>c?b:c);
		
		
		System.out.println("Largest number among three " +res); 
		 
		/*if (a>b && a>c)
		{
			System.out.println("Largest number among three " +a);
		}
		else if (b>c)
		{
			System.out.println("Largest number among three " +b);
		}
		
		else
		{
			System.out.println("Largest number among three " +c);
		}*/
		
		
		
	}
}
