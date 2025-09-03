import java.util.Scanner;
class ArrayPalindrome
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
		
		int[] array2=new int[array.length];
		int j=0;
		for (int i=array.length-1;i>=0 ;i-- )
		{
			array2[j]=array[i];
		}
		System.out.println("Reverse Array");
		for (int k=0;k<array2.length ;k++ )
		{
			System.out.println(array2[k]);
		}
		int count=0;
		for (int l=0;l<=array.length-1 ;l++ )
		{
			if (array[l]==array2[l])
			{
				count++;
			}
			else break;
		}
		if (array.length==count)
			System.out.println("Palindrome");
		else
			System.out.println("Not Palindrome");
    }
}