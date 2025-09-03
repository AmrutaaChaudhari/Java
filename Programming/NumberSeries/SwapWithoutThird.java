import java.util.Scanner;
class SwapWithoutThird 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the value for a");
		int a=scan.nextInt();
		System.out.println("Enter the value for b");
		int b=scan.nextInt();
		
		System.out.println("Before Swapping");
		System.out.println("a is " +a);
		System.out.println("b is " +b);
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("After Swapping");
		System.out.println("a is " +a);
		System.out.println("b is " +b);
		
	}
}
