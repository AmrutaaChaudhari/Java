class Panagram 
{
	public static void main(String[] args) 
	{
		String s="abcdefghijklmnopqrstuvwxyy";
		//String s="The Quick brown fox jumps over the lazy dog";
		
		if (s.length()>=26)
		{
			s=s.toLowerCase();
			char[] ch=s.toCharArray();
			
			for (int i=0;i<ch.length ;i++ )
			{
				for (int j=i+1;j<ch.length ;j++ )
				{
					if (ch[i]==ch[j])
					{
						ch[j]=' ';
					}
				}
			}
			
			int count=0;
			for (int i=0;i<ch.length ;i++ )
			{
				if (ch[i]>='a' && ch[i]<='z' && ch[i]!=' ')
				{
					count++;
				}
			}
			System.out.println(count);
			if (count==26)
			{
				System.out.println("Panagram");
			}
			else
				System.out.println("Not a Panagram");	
		}
		else
				System.out.println("Not a Panagram");
	}
}