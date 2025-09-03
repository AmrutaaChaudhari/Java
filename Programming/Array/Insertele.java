import java.util.Scanner;
class Insertele 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size=s.nextInt();
		int[] array=new int[size+1];
		
		System.out.println("Enter the "+size+"Elements in an array");
		for (int i=0;i<size ;i++ )
		{
			array[i]=s.nextInt();
		}
		
		System.out.println("Enter the position in which you want to insert the element");
		int pos=s.nextInt();
		System.out.println("Enter the element to be insert");
		int ele=s.nextInt();
		
		if (pos<0 || pos>size)
		{
			System.out.println("Invalid Position");
		}
		else
		{
		for (int i=array.length-1;i>pos ;i-- )
		{
			array[i]=array[i-1];
		}
	    array[pos]=ele;
		
		System.out.println("Array Element");
		for (int i=0;i<array.length ;i++ )
		{
			System.out.println(array[i]);
		}
		}
		}
}
