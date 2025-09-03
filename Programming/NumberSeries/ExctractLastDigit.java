import java.util.Scanner;
class ExctractLastDigit
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=scan.nextInt();
		int res=num%10;
		System.out.println("Last Digit is "+res);
		int res2=num%100;
		System.out.println("Last two Digits " +res2	);
	}
}
