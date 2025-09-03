class Disarium  
{
	public static void main(String[] args) 
	{
		int num=135;//153/15/1/0
		int num1=num;//153/15/1/0
		int num2=num;
		int count=0;
		int sum=0;//27//152//153
		//step count digits
		while(num!=0)
		{
			count++;
			num=num/10;
		}
		//step2 exctract each digit and power it with count
		while(num1!=0)
		{
			int rem=num1%10;//3//5//1
			int pow=1;//1
			for (int i=1;i<=count ;i++ )
			{
				pow=pow*rem;
			}
			count--;
			sum=sum+pow;
			num1=num1/10;
		}
		if(num2==sum)
		{
			System.out.println(num2+" is a Disarium Number");
		}
		else
		{
		System.out.println(num2+" is not a Disarium Number");
		}
	}
}
