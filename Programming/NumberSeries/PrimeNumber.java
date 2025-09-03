/*28. WAJP to check the given number is prime number or not
Number which is divisible only by 1 and itself is known as prime number
1 is not prime
*/
import java.util.Scanner;
class PrimeNumber
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=scan.nextInt();
		int count=0;
		if(num<=0 || num==1)
		{
			System.out.println(num+"is not Prime Number");
		}
		else
		{
		for (int i=2;i<=num/2 ;i++ )
		{
			if(num%i==0)
			{
				count++;
				break;
			}
		}
		if(count==0)
		{
			System.out.println(num+" is Prime Number");
		}
		else
		{
			System.out.println(num+ " is Not Prime Number");
		}
		}
	}
}
