import java.util.Scanner;
class SunnyNumber
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=scan.nextInt();
		int temp=num;
		num= num+1;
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
			System.out.println(temp+"is a sunny number");
		}
		else
		{
			System.out.println(temp+"not a sunny number");
		}
	}
}


