class Sumofdigitsinstring 
{
	public static void main(String[] args) 
	{
		String s="anf322";
		int sum=0;
		for (int i=0;i<s.length() ;i++ )
		{
			if(s.charAt(i)>='0' && s.charAt(i)<='9')
			sum=sum+(s.charAt(i)-'0');
			// check sum=sum+((int)s.charAt(i));
		}
		
		System.out.println(sum);
	}
}
