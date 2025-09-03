import java.util.Scanner;
class LargestDigit 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Number");
		int num=scan.nextInt();
		int largest=num%10;
		int rem;
		while(num!=0)
		{
			rem=num%10;
			if (rem>largest)
			{
				largest=rem;
			}
			num=num/10;
		}
		System.out.println("Largest digit " + largest);
	}
}
