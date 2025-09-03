import java.util.Scanner;
class Pair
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
		
		System.out.println("Enter the number for which you want to find pair");
		int num=s.nextInt();
		int count=0;
		for (int i=0;i<array.length ;i++ )
		{
			for (int j=i+1;j<array.length ;j++ )
			{
				if (array[i]+array[j]==num)
				{
					System.out.println("The Pairs are "+array[i]+" &"+array[j]);
					count++;
				}
				
			}
		}
		
		if (count==0)
		{
			System.out.println("No Pairs found ");
		}
		
	}
}
