import java.util.Scanner;
import java.util.Arrays;
class Swaphalfhalfarray 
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
		
		int mid=0;
		if(array1.length%2==0)
			mid=array1.length/2;
		else
			mid=array1.length/2+1;
		
		System.out.println("Before "+Arrays.toString(array1));
		for (int i=0;i<array1.length/2 ;i++ )
		{
			int temp=array1[i];
			array1[i]=array1[mid];
			array1[mid]=temp;
			mid++;
		}
		System.out.println("After  "+Arrays.toString(array1));
	}
}
