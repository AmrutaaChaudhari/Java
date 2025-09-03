import java.util.Scanner;
class Even 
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
		
		System.out.println("The result is ");
		for (int i=0;i<array.length ;i++ )
		{
			if (array[i]%2==0)
			{
				System.out.println(array[i]);
			}
			
		}
		
	}
}
