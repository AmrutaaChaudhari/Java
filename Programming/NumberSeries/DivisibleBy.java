import java.util.Scanner;
class DivisibleBy 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Number");
		int a=scan.nextInt();
		
		if (a%3==0 && a%5==0)
		{
			System.out.println("RAJA WEDS RANI");
		}
		else if (a%3==0)
		{
			
			System.out.println("RAJA");
		}
		else if (a%5==0)
		{
			System.out.println("RANI");
		}
	}
}
