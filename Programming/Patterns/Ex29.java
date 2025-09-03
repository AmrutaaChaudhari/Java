class Ex29 // Rombhus
{
	public static void main(String[] args) 
	{
		int n=3;//for 5 take 3
		for (int i=1;i<=n*2-1 ;i++ )
		{
			for (int j=1;j<=n*2-1 ;j++ )
			{
				if (i+j>n && j-i<n && i-j<n && i+j<n*3)
				System.out.print("* ");
				else
				System.out.print("  ");
			}
			System.out.println();
		}
	}
}
