class pp 
{
	public static void main(String[] args) 
	{
		/* int n1=0;
		int n2=1;
		int sum=0;
		System.out.print(n1+" "+n2);
		for (int i=2;i<=10 ;i++ )
		{
			sum=n1+n2;
			System.out.print(" "+sum);
			n1=n2;
			n2=sum;
		}*/
		
		int n1=0;
		int n2=1;
		int start=5;
		int end=70;
		for (int i=start;i<=end ;i++ )
		{
			if (n1>=start && n1<=end)
			{
				System.out.print(n1+" ");
				
			}
			int sum=n1+n2;
			n1=n2;
			n2=sum;
		}
	}
}
