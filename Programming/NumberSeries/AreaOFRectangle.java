import java.util.Scanner;
class AreaOFRectangle 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter The Length Of Rectangle");
		double length=scan.nextDouble();
		System.out.println("Enter The Width Of Rectangle");
		double width=scan.nextDouble();
		double res=areaOfRectangle(length,width);
		System.out.println("The Area Of Rectangle is ="+res);
	}
	public static double areaOfRectangle(double length, double width)
	{
		return length*width;
	}
}
