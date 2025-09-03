import java.util.Scanner;
class SecLargest 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter The Number");
		int num=scan.nextInt();//435637
		int large=num%10;
		int large2=0;
		num=num/10;
		int rem=0;
		while(num!=0)
		{
			rem=num%10;
			if (rem>large)
			{
				large2=large;
				large=rem;
			}
			else if(rem>large2 && large!=rem)
			{
				large2=rem;
			}
			num=num/10;
			
		}
		System.out.println("The 1st largest digit " +large);
		System.out.println("The 2nd largest digit " +large2);
		
	}
}
