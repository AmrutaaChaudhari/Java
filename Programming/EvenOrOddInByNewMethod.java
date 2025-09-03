import java.util.Scanner;
class EvenOrOddInByNewMethod 
{
	public static void main(String[] args) 
	{
		Scanner scan= new Scanner(System.in);
		System.out.println("Enter The Integer Number");
		int num=scan.nextInt();
		String res=evenOrOdd(num);
		System.out.println(num+res);
	}
		public static String evenOrOdd(int num)
		{
		if (num%2==0)
		{
			return " is Even";
			
		}	
		else
		{
			return " is Odd";
		}
		}
		
}
