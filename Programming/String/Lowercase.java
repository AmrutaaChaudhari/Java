import java.util.Scanner;
class Lowercase 
{
	public static void main(String[] args) 
	{
		String s="ARJUN";
		String s1="";
		for (int i=0;i<s.length() ;i++ )
		{
			char ch=s.charAt(i);
			if (ch>='A' && ch<='Z')
			{
				s1=s1+(char)(s.charAt(i)+32);
			}
			else
				s1=s1+ch;
			
		}
		System.out.println(s1);
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String");
		String s2=sc.next();
		String s3="";
		for (int i=0;i<s2.length() ;i++ )
		{
			char ch=s2.charAt(i);
			if (ch>='a' && ch<='z')
			{
				s3=s3+(char)(s2.charAt(i)-32);
			}
			else
				s3=s3+ch;
		}
		System.out.println(s3);
	}
}
