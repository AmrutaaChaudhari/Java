import java.util.Scanner;
class XylemOrPhloem 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=scan.nextInt();//1234//1+4=5 , 2+3=5
		int outersum=num%10;
		num=-num/10;
		int innersum=0;
		
		while(num>9)
		{
			innersum=innersum+num%10;
			num=num/10;
		}
		outersum=outersum+num;
		System.out.println(" Inner sum is"+innersum);
		System.out.println(" Outer sum is"+outersum);
		if(innersum==outersum)
		{
			System.out.println("Number is Xylem");
		}
		else
		{
			System.out.println("Number is Phloem");
		}
	}
}
