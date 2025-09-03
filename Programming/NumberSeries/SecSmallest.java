import java.util.Scanner;
class SecSmallest
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter The Number");
		int num=scan.nextInt();//435637
		int small=num%10;
		int small2=0;// need to confrim if take int small2=Integer.MAX_VALUE;
		num=num/10;
		int rem=0;
		while(num!=0)
		{
			rem=num%10;
			if (rem<small)
			{
				small2=small;
				small=rem;
			}
			else if(rem<small2 && small!=rem)
			{
				small2=rem;
			}
			num=num/10;
			
		}
		System.out.println("The 1st largest digit " +small);
		System.out.println("The 2nd largest digit " +small2);
		
		
	}
}
