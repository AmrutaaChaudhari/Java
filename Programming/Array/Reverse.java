import java.util.Scanner;
class Reverse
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
		
		int start=0;
	    int end=array.length-1;
		
		while(start<end)
		{
			int temp=array[start];
			array[start]=array[end];
			array[end]=temp;
			start++;
			end--;
		}
		System.out.println("Reverse Array");
		for (int i=0;i<array.length ;i++ )
		{
			System.out.println(array[i]);
		}
		
		
    }
}