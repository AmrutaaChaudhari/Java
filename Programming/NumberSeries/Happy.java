class Happy 
{
	public static void main(String[] args) 
	{
		int num=12;//12 sad 13 happy
		while(true)
		{
		int sum=0;
		int rem=0;
		
		while(num!=0)
		{
			rem=num%10;
			int sq=rem*rem;
			sum=sum+sq;
			num=num/10;
		}
		if (sum==1)
		{
			System.out.println("Happy number");
			break;
		}
	  else if(sum==4)
		{
		  System.out.println("Sad number");
		  break;
		}
			num=sum;
		}
	}
	
}
