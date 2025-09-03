import java.util.Scanner;
class AvgOfFactors 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=scan.nextInt();
		
		int sum=0;
		int count=0;
		
		for (int i=1;i<=num ;i++ )
		{
			if (num%i==0)
			{
				sum=sum+i;
				count++;
			}
		}
		
		System.out.println("Average Of Factors of " +num+ "is " +sum/count);
		
	}
}
