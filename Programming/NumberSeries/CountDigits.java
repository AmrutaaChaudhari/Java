import java.util.Scanner;
class CountDigits 
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("enter the number");
		int num=scan.nextInt();
		int count=0;
		while(num!=0)
		{
			//int rem=num%10;//optional
		count++;
			num=num/10;
			
		}
		System.out.println("The Number Of Digits Are "+count );
	}
}
                                                      