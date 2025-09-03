import java.util.Scanner;
class Prime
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
		
		System.out.println("Prime Numbers in array are:");
		for (int i=0;i<array.length ;i++ )
		{
			if (array[i]==0 || array[i]==1)
			{
			System.out.println(array[i]);	
			}
			else
			{
				for (int j=2;j<=array[i]/2 ;j++ )
				{
					if (array[i]%j==0)
					{
						count++;
					}
				}
			}
			if (count==0)
			{
				System.out.println(array[i]);
			}
		}
	}
}	