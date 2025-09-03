import java.util.Scanner;
class Search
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
		
		System.out.println("Enter the number to be search in array");
		int num=s.nextInt();
		
		int search=0;
		for (int i=0;i<array.length ;i++ )
		{
			if (array[i]==num)
			{
				search++;
				break;
			}
		}
		
		if (search>0)
		{
			System.out.println("Number found");
		}
		else
			System.out.println("Not found");
	}
}	
	