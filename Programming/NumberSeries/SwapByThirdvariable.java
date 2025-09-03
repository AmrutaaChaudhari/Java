import java.util.Scanner;
class SwapByThirdvariable 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter value for a");
		Double a=scan.nextDouble();
		System.out.println("Enter value for b");
		Double b=scan.nextDouble();
		
		Double temp=a;
	a=b;
	b=temp;
	
	System.out.println("After Swap");
	System.out.println("Value of a "+a);
	System.out.println("Value of b "+b);
		
		
	}
}
