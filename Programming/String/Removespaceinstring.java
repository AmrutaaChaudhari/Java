class Removespaceinstring 
{
	public static void main(String[] args) 
	{
		String s="java is  a  ";
		String s1="";
		for (int i=0;i<s.length() ;i++ )
		{
			char ch=s.charAt(i);
			if (ch!=' ')
			{
				s1=s1+ch;
			}
		}
		System.out.println(s);
		
		
		
		//String s1=s.replace(" ","");
		System.out.println(s1);
	}
}
