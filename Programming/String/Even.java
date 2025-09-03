class Even
{
	public static void main(String[] args) 
	{
		String s="anfvAAAAeee";
		String s1="";
		for (int i=0;i<s.length() ;i++ )
		{
			char ch=s.charAt(i);
			if (i%2==0)
			{
				if (ch>='a' && ch<='z')
				{
				s1=s1+(char)(ch-32);
				}
				else
					s1=s1+ch;
			}
		}
		System.out.println(s);
		System.out.println(s1);
		
	}
}
