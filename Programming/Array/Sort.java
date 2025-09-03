import java.util.Scanner;
import java.util.Arrays;
class Sort 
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
		
		System.out.println("--Before Sorting--");
		System.out.println(Arrays.toString(array));
		System.out.println("--After Sorting--");
		//Arrays.sort(array1); // in built 
		//System.out.println(Arrays.toString(array));
		
		//bubble sort
		
		for (int i=0;i<array.length ;i++ )
		{
			boolean flag=false;
			for (int j=0;j<array.length-1-i ;j++ )
			{
				if (array[j]>array[j+1])
				{
					int temp=array[j];
					array[j]=array[j+1];
					array[j+1]=temp;
					flag=true;
				}
			}
			if(flag==false)
				break;
		}
		System.out.println(Arrays.toString(array));
		
	}
}	
		