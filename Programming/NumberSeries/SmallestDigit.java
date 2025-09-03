import java.util.Scanner;
class SmallestDigit
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number ");
		int num=scan.nextInt();
		int temp=num%10;
		int rem;
		while(num!=0)
		{
			rem=num%10;
			if (rem<temp)
			{
				temp=rem;
			}
			num=num/10;
			
		}
		System.out.println("The Smallest digit is" +temp);
		
	}
}
