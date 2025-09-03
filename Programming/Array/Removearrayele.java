import java.util.Scanner;
import java.util.Arrays;
class Removearrayele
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
		
		System.out.println("Enter the position from which you want to remove the element");
		int pos=s.nextInt();
		
		if (pos<0 || pos>size-1)
		{
			System.out.println("Invalid Position");
		}
		else
		{
		for (int i=pos;i<array.length-1;i++)
		{
			array[i]=array[i+1];
		}
	    }
		System.out.println("Array Element");
		for (int i=0;i<array.length-1 ;i++ )
		{
			System.out.println(array[i]);
		}
	}
}
