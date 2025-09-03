import java.util.Arrays;
class Annagram2 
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
		
		s1=Arrays.toString(ch1);
		s2=Arrays.toString(ch2);
		
		if (s1.equals(s2))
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
