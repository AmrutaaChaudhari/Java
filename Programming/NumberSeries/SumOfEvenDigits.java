import java.util.Scanner;
class SumOfEvenDigits 
{
	public static void main(String[] args) 
	{
		
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Number");
		int num=scan.nextInt();
		int sum=0;
		int rem=0;
		while(num!=0)
		{
		 rem=num%10;
		if(rem%2==0)
			{
			sum=sum+rem;
			}
		num=num/10;	
		}
		System.out.println("Sum Of Even Digits " + sum);
	}
}
