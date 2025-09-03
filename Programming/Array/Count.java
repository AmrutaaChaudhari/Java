import java.util.Scanner;
class Count 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size=s.nextInt();
		int[] array=new int[size];
		int count=0;
		System.out.println("Enter the "+array.length+"Elements in an array");
		for (int i=0;i<array.length ;i++ )
		{
			array[i]=s.nextInt();
		}
		
		for (int i=0;i<array.length ;i++ )
		{
			count++;
		}
		System.out.println(" The count of array is "+count);
	}
}