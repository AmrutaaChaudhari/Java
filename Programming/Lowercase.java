class Lowercase 
{
	public static void main(String[] args) 
	{
		String s="ARJUN';
		String s1="";
		for (int i=0;i<s.length()-1 ;i++ )
		{
			char ch=s.charAt(i);
			if (ch>='A && ch<='Z')
			{
				s1=s1+(char)(s.charAt(i)+32);
			}
			else
				s1=s1+ch;
			
		}
		System.out.println(s1);
	}
}
