import java.util.Scanner;
import java.util.Arrays;
class Removearrayele2
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size=s.nextInt();
		int[] array=new int[size];
		
		System.out.println("Enter the "+size+"Elements in an array");
		for (int i=0;i<size ;i++ )
		{
			array[i]=s.nextInt();
		}
		int[] array2=new int[array.length-1];
		
		System.out.println("Enter the position from which you want to remove the element");
		int pos=s.nextInt();
		
		if (pos<0 || pos>size-1)
		{
			System.out.println("Invalid Position");
		}
		else
		{
		int j=0;	
		for (int i=0;i<array.length;i++)
		{
			if (i==pos)
			{
				i++;
			}
			array2[j++]=array[i];
		}
	    }
		System.out.println("Array1 Element");
		System.out.println(Arrays.toString(array));
		System.out.println("Array2 Element");
		System.out.println(Arrays.toString(array2));		
	}
}
