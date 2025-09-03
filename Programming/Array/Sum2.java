import java.util.Scanner;
class Sum2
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
				large2=large;
				large=array[i];	
			}
			else if (array[i]>large2 && array[i]!=large)
			{
				large2=array[i];
			}
			
		}
		//System.out.println("The 1st largest digit" +large);
		//System.out.println("The 2nd largest digit" +large2);
		
		int sum=large+large2;
		System.out.println("The highest sum of 2 numbers "+sum);
	}
}
