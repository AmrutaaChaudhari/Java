import java.util.Scanner;
class PerfectNumber
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=scan.nextInt();
		
		int sum=0;
		
		for (int i=1;i<num ;i++ )
		{
			if (num%i==0)
			{
				sum=sum+i;
			}
		}
		if (sum==num)
		{
		System.out.println(num+" is perfect number ");	
		}
		else
		{
			System.out.println(num+" is not perfect number");
		}	
	}
}
