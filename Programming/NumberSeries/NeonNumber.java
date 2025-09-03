import java.util.Scanner;
class NeonNumber 
{
	public static void main(String[] args) 
	{
		
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=scan.nextInt();
		
		int square=num*num;
		int sum=0;
		int rem=0;
		while(square!=0)
		{
			rem=square%10;
			sum=sum+rem;
			square=square/10;	
		}
		if (sum==num)
		{
			System.out.println(num+"is neon number");
		}
		else
		{
			System.out.println(num+"is not neon number");
		}
	}
}
