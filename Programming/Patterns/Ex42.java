class Ex42                                          
{
	public static void main(String[] args) 
	{
		for (int i=1;i<=4 ;i++ )
		{
			char ch='D';
		    int a=1;
			for (int j=1;j<=4 ;j++ )
			{
				if (i%2!=0)
				{
					System.out.print(ch+" ");
					ch--;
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
