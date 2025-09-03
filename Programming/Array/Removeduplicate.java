import java.util.Scanner;
import java.util.Arrays;
class Removeduplicate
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
		
		System.out.println("Duplicate");
		for (int i=0;i<array.length ;i++ )
		{
			if (array[i]!=-1)
			{
				for (int j=i+1;j<array.length ;j++ )
				{
					if (array[i]==array[j])
					{
						array[j]=-1;
					}
		
				}
				
			}
			if (array[i]!=-1)
		{
			System.out.println(array[i]);
		}
		
		}
		
		
		
		
		}
	}