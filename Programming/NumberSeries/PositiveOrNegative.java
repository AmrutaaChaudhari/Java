import java.util.Scanner;
class PositiveOrNegative 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter The Number");
		int num=scan.nextInt();
		if (num>=0)
		{
			System.out.println("The Number is Positive");
		}
		else
			System.out.println("The Number Is Negative");
	}
}
