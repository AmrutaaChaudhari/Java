import java.util.Scanner;
class AreaOfCircle 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Radius of Circle");
		double r=scan.nextDouble();
		double area=3.142*r*r;
		System.out.println("Radius Of Circle= " +r);
		System.out.println("Area Of Circle is= " +area);
	}
}
