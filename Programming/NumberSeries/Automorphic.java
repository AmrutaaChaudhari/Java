class Automorphic 
{
	public static void main(String[] args) 
	{
		int num=25;//25/2/0
		int sq=num*num;
		while(num!=0)
		{
			int r1=num%10;//5/2
			int r2=sq%10;//5/2
			
			if(r1==r2)
			{
				num=num/10;
				sq=sq/10;
			}
			else break;
		}
		if(num==0)
		{
		System.out.println("Automorphic number");
		}
		
		else
			{
		     System.out.println("Not Automorphic number");
			}
	}
}
