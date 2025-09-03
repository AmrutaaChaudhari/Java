import java.util.Scanner;
import java.util.Arrays;
class ReverseEach
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size=s.nextInt();
		int[] array=new int[size];
		
		System.out.println("Enter the "+array.length+"Elements in an array");
		for (int i=0;i<array.length ;i++ )
		{
			array[i]=s.nextInt();
		}
		
		
		int[] array2=new int[array.length];
		for (int i=0;i<array.length ;i++ )
		{
			int rev=0;
			int num=array[i];
			while (num!=0)
			{
				int rem=num%10;
				rev=rev*10+rem;
				num=num/10;	
			}
			array2[i]=rev;
		}
		
			System.out.println(Arrays.toString(array));
			System.out.println(Arrays.toString(array2));
	}
}		