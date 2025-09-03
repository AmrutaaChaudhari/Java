import java.util.Scanner;
class SimpleInterest 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Principle Amount");
		double pa=scan.nextDouble();
		System.out.println("Enter the Rate Of Interest");
		double roi=scan.nextDouble();
		System.out.println("Enter the Time Taken");
		double time=scan.nextDouble();
		
		double si=(pa*roi*time)/100;
		System.out.println("The Interest Amount is " +si);
		
		
		
	}
}
