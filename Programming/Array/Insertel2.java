import java.util.Scanner;
import java.util.Arrays;
class Insertel2 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size=s.nextInt();
		int[] array=new int[size];
		int[] array2=new int[size+1];
		
		System.out.println("Enter the "+size+"Elements in an array");
		for (int i=0;i<size ;i++ )
		{
			array[i]=s.nextInt();
		}
		
		System.out.println("Enter the position in which you want to insert the element");
		int pos=s.nextInt();
		System.out.println("Enter the element to be insert");
		int ele=s.nextInt();
		
		if (pos<0 || pos>size-1)
		{
			System.out.println("Invalid Position");
		}
		else
		{
		for (int i=array.length-1;i>=pos ;i-- )
		{
			array2[i+1]=array[i];
		}
	    array2[pos]=ele;
		
		for (int i=0;i<pos ;i++ )
		{
			array2[i]=array[i];
		}
		System.out.println("Array1 Element");
		System.out.println(Arrays.toString(array));
		System.out.println("Array2 Element");
		for (int i=0;i<array2.length ;i++ )
		{
			System.out.println(array2[i]);
		}
		}
		}
}
