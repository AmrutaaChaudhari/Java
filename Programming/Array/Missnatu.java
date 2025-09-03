import java.util.Scanner;
import java.util.Arrays;
class Missnatu 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size=s.nextInt();
		int[] array1=new int[size];
		
		System.out.println("Enter the "+array1.length+"Elements in an array");
		for (int i=0;i<array1.length ;i++ )
		{
			array1[i]=s.nextInt();
		}
		int num=1;
		System.out.println("Missing Elements Are");
		for (int i=0;i<array1.length ;i++ )
		{
			if (array1[i]==num)
			{
				num++;
			}
			else
			{
			System.out.println(num);
			num++;
			i--;
			}
		}
		
		
	}
}
