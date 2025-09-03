import java.util.Scanner;
class AverageOfDigits
{
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter The Number");
		int num=scan.nextInt();
		Double average;
		double count=0;
		double sum=0;
		double rem=0
		while(num!=0)
		{
			rem=num%10;
			count++;
			sum=sum+rem;
			num=num/10;
			
		}
		average=sum/count;
		System.out.println("The Average Of Numbers " + average);
	}
}
