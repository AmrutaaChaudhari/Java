class Ex28 //left roate triangle
{
	public static void main(String[] args) 
	{
		int n=4;//i>=j
		for (int i=1;i<=n*2-1 ;i++ )
		{
			for (int j=1;j<=n ;j++ )
			{
				if(j-i<=0 && i+j<=n*2)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}
	}
}
