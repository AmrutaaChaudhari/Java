import java.util.Scanner;
import java.util.Arrays;
class Mergearray 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of array1");
		int size=s.nextInt();
		int[] array1=new int[size];
		
		System.out.println("Enter the "+array1.length+"Elements in array1");
		for (int i=0;i<array1.length ;i++ )
		{
			array1[i]=s.nextInt();
		}
		
		System.out.println("Enter the size of array2");
		int size2=s.nextInt();
		int[] array2=new int[size2];
		
		System.out.println("Enter the "+array2.length+"Elements in array2");
		for (int i=0;i<array2.length ;i++ )
		{
			array2[i]=s.nextInt();
		}
		
		int[] array3=new int[array1.length+array2.length];
		
		int j=0;
		for (int i=0;i<array3.length ;i++ )
		{
			if (i<array1.length)
			{
				array3[i]=array1[i];
			}
			else
			{
				array3[i]=array2[j];
				j++;
			}
		}
		System.out.println(Arrays.toString(array3));
	}
}	