import java.util.Scanner;
class Smallest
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
		
		int small=array[0];
		for (int i=0;i<=array.length-1 ;i++ )
		{
			if (array[i]<small)
			{
				small=array[i];
			}
		}
			System.out.println("smallest "+small);

    }
}