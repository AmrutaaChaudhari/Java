class FibonacciSeries2 
{
	public static void main(String[] args) 
	{
		int n1=0;
		int n2=1;
		int st=5;
		int en=50;
		for(int i=st;i<=en;i++)
		{
			if(n1>=st && n1<=en)
			{
		      System.out.print(n1+" ");
			}
			int sum=n1+n2;
			n1=n2;
			n2=sum;
		}
	}
}
