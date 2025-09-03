import java.util.Scanner;
class Fact
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size=s.nextInt();
		int[] array=new int[size];
		int sum=0;
		int count=0;
		
		System.out.println("Enter the "+array.length+"Elements in an array");
		for (int i=0;i<array.length ;i++ )
		{
			array[i]=s.nextInt();
		}
		
		for (int i=0;i<array.length ;i++ )
		{
			int fact=1;
			for (int j=1;j<=array[i] ;j++ )
			{
				fact=fact*j;
			}
	     sum=sum+fact;
			
		}
		System.out.println("Factorial is "+sum);
		
		
		//System.out.println(" The average of array is "+sum/count);
		
    }
}