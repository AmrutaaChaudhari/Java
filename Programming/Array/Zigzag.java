import java.util.Scanner;
import java.util.Arrays;
class Zigzag
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of an array1");
		int size=s.nextInt();
		int[] array1=new int[size];
		
		System.out.println("Enter the "+array1.length+"Elements in an array");
		for (int i=0;i<array1.length ;i++ )
		{
			array1[i]=s.nextInt();
		}
		
		System.out.println("Enter the size of an array2");
		int size2=s.nextInt();
		int[] array2=new int[size2];
		
		System.out.println("Enter the "+array2.length+"Elements in an array");
		for (int i=0;i<array2.length ;i++ )
		{
			array2[i]=s.nextInt();
		}
		
		int[] array3=new int[array1.length+array2.length];
		int x=0;
		int y=0;
		int z=0;
		while (z<array3.length)
		{
			if (x<array1.length)
			{
				array3[z++]=array1[x++];
			}
			if (y<array2.length)
			{
				array3[z++]=array2[y++];
			}
		}
		
		System.out.println("Array1 Element");
		System.out.println(Arrays.toString(array1));
		System.out.println("Array2 Element");
		System.out.println(Arrays.toString(array2));
		System.out.println("Array3 Element");
		System.out.println(Arrays.toString(array3));
	}
}
