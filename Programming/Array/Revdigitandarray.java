import java.util.Scanner;
import java.util.Arrays;
class Revdigitandarray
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
		
		int[] array2=new int[size];
		int j=array.length-1;
		for (int i=0;i<array2.length ;i++ )
		{
			int rev=0;
		    int num =array[i];
			while(num!=0)
			{
				int rem=num%10;
				rev=rev*10+rem;
			    num=num/10;
			}
			array2[j]=rev;
			j--;
		}
		System.out.println(Arrays.toString(array));
		/*int start=0;
		int end=array2.length-1;
			while (start<end)
			{
			int temp=array2[start];
			array2[start]=array2[end];
			array2[end]=temp;
			start++;
			end--;
			}*/
		
		System.out.println(Arrays.toString(array2));
		}
	}