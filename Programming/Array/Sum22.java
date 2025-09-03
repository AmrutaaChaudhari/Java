import java.util.Scanner;
class Sum22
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
		
		int sum=0;
		for (int i=0;i<array.length ;i++ )
		{
			for (int j=i+1;j<array.length ;j++ )
			{
				if (sum<array[i]+array[j])
				{
					sum=array[i]+array[j];
				}
			}
		}
		System.out.println("The highest sum of 2 numbers "+sum);
	}
}
