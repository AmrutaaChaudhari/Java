class TechNumber 
{
	public static void main(String[] args) 
	{
		int num=2025;
		int num1=num;
		int count=0;
		while(num!=0)
		{
			count++;
			num=num/10;
		}
		if (count%2==0)
		{
			int j=1;//10//100
			for (int i=1;i<=count/2 ;i++ )
			{
				j=j*10;
			}
			int fh=num1/j;
			int sh=num1%j;
			int sum=fh+sh;
			int sq=sum*sum;
			if (sq==num1)
			{
				System.out.println(num1+" is a tech number");
			}
			else
			{
				System.out.println(num1+" is not a tech number");
			}
		}
		else
		{
		System.out.println(num1+"is not a tech number");
		}
	}
}
