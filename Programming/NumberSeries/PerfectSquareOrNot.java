import java.util.Scanner;
class PerfectSquareOrNot 
{
	public static void main(String[] args) 
	{
		int num=50;
		int sqrt=0;
		int res=0;
		for (int i=1;i*i<=num ; i++)		
		{
			if(i*i==num)
			{
			sqrt=i;
			res=i*i;
			break;
			}
		}
		if(num==res)
		{
			System.out.println(num+"is a perfect square of "+sqrt);
		}
		else
		{
			System.out.println(num+"not a perfetc square");
		}
	}
}
