import java.util.Scanner;
class APal2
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
		
		int count=0;
		int start=0;
		int end=array.length-1;
		while (start<end)
		{
			if (array[start]==array[end])
			{
				count++;
			}
			else break;
			start++;
			end--;
		}
		
		if (count==array.length/2)
			System.out.println("Palindrome");
		else
			System.out.println("Not Palindrome");
    }
}