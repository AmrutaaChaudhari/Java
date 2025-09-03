import java.util.Scanner;
class AlphabetOrSpeccharOrDigit 
{
	public static void main(String[] args) 
	{
		Scanner scan= new Scanner(System.in);
		System.out.println("Enter The Character");
		 char ch=scan.next().charAt(0);
		 if(ch>='A'&& ch<='Z' || ch>='a' && ch<'z')
		{
			 System.out.println(ch+" Is A Alphabet");
		}
		else if (ch>='0' && ch<='9')
		{
			System.out.println(ch+" Is A Digit");
		}
		else
		{
			System.out.println(ch+"Is A Special Character");
		}		
		
	}
}
