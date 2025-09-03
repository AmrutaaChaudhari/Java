import java.util.Arrays;
class Annagram 
{
	public static void main(String[] args) 
	{
		String s1="cat";
		String s2="act";
		
		if (s1.length()==s2.length())
		{
			
		s1.toLowerCase();
		s2.toLowerCase();
		
		char[] ch1=s1.toCharArray();
		char[] ch2=s2.toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		int count=0;
		for (int i=0;i<ch1.length ;i++ )
		{
			if (ch1[i]==ch2[i])
			{
				count++;
				
			}
			else
				break;
		}
		System.out.println(count);
		if (count==ch1.length)
		{
			System.out.println("Annagram");
		}
		else
			System.out.println("Not an Annagram");
		}
		
		else
			System.out.println("Not an Annagram");
	}
}
