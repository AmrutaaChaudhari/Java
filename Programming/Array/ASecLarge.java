import java.util.Scanner;
class ASecLarge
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
		
		int large=array[0];
		int large2=Integer.MIN_VALUE;
		
		for(int i=0 ; i<array.length;i++)
		{
			
			if (array[i]>large)
			{
				large2=small;
				large=array[i];	
			}
			else if (array[i]>large2 && array[i]!=large)
			{
				large2=array[i];
			}
			
		}
		System.out.println("The 1st smallest digit" +small);
		System.out.println("The 2nd smallest digit" +small2);		
	}
}
