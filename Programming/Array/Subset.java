import java.util.Scanner;
import java.util.Arrays;
class Subset 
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
		
		System.out.println("Enter the size of subset array");
		int size2=s.nextInt();
		int[] subset=new int[size2];
		
		System.out.println("Enter the "+subset.length+"Elements in an array");
		for (int i=0;i<subset.length ;i++ )
		{
			subset[i]=s.nextInt();
		}
		
		int count=0;
		for (int i=0;i<subset.length ;i++ )
		{
			for (int j=0;j<array1.length ;j++ )
			{
			if (subset[i]==array1[j])
			{
			  count++;
			  array1[j]=-1;
			  break;
			}
			}
		}
		if (count==subset.length)
			System.out.println("One array is subset of another array");
		else
			System.out.println("One array is not subset of another array");
		
		
	}
}
