import java.util.Scanner;
class ASecSmall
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
		int small2=Integer.MAX_VALUE;
		
		for(int i=0 ; i<array.length;i++)
		{
			
			if (array[i]<small)
			{
				small2=small;
				small=array[i];	
			}
			else if (array[i]<small2 && array[i]!=small)
			{
				small2=array[i];
			}
			
		}
		System.out.println("The 1st smallest digit" +small);
		System.out.println("The 2nd smallest digit" +small2);		
	}
}
