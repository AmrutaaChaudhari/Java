/*27.WAJP to check the given number is strong number or not.
Strong number means the summation of each digit factorial should be equals to the given number.
 
*/
import java.util.Scanner;
class Strong 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=scan.nextInt();
		int temp=num;
		int rem=0;
		int sum =0;
		while(num!=0)
		{
			rem=num%10;
			int fact=1;
			for (int i=1;i<=rem ;i++ )
			{
				fact=fact*i;
			}
			sum=sum+fact;
			num=num/10;
		}
		
		if (sum==temp)
		{
			System.out.println(temp+" is Strong number");
		}
		else
		{
			System.out.println(temp+ " is not strong Number");
		}
	}
}
