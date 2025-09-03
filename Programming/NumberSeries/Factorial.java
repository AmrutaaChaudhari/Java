import java.util.Scanner;
class Factorial
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=scan.nextInt();
		
		int factorial=1;
		for (int i=1;i<=num ;i++ )
		{
			factorial=factorial*i;
		}
		System.out.println("Factorial of "+num + "5 is "+factorial);
	}
}
