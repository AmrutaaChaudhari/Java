import java.util.Scanner;
class PosiNega
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size=s.nextInt();
		int[] array=new int[size];
		int sum=0;
		int count=0;
		int pos=0;
		int neg=0;
		System.out.println("Enter the "+array.length+"Elements in an array");
		for (int i=0;i<array.length ;i++ )
		{
			array[i]=s.nextInt();
		}
		
		for (int i=0;i<array.length ;i++ )
		{
			if (array[i]<=0)
			{
				neg++;
			}
			else
				pos++;
			
		}
		System.out.println("Positive numbers count "+pos);
		System.out.println("Positive numbers count "+neg);
		
		//System.out.println(" The average of array is "+sum/count);
		
	}}