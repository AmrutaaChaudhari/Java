class Ex39                                               
{
	public static void main(String[] args) 
	{
		
		char ch='A';
		int a=1;
		for (int i=1;i<=4 ;i++ )
		{
			ch='A';
			a=1;
			for (int j=1;j<=4 ;j++ )
			{
				if (j%2!=0)
				{
					System.out.print(ch+" ");
					ch++;
				}
				else
				{
					System.out.print(a+" ");
					a++;
				}	
			}
			System.out.println();	
	    }
	}
}
